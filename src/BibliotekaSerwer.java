import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BibliotekaSerwer {

    private static Biblioteka biblioteka;
    private static List<Czytelnik> czytelnicy = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        biblioteka = new Biblioteka(100);

        biblioteka.dodajKsiazke(new Ksiazka("Wiedźmin: Ostatnie życzenie", "Andrzej Sapkowski", 332, true));
        biblioteka.dodajKsiazke(new Ksiazka("Władca Pierścieni", "J.R.R. Tolkien", 1178, true));
        biblioteka.dodajKsiazke(new Ksiazka("Harry Potter i Kamień Filozoficzny", "J.K. Rowling", 328, true));
        biblioteka.dodajKsiazke(new Ksiazka("Hobbit", "J.R.R. Tolkien", 310, true));
        biblioteka.dodajKsiazke(new Ksiazka("Lalka", "Bolesław Prus", 700, true));
        biblioteka.dodajKsiazke(new Ksiazka("Pan Tadeusz", "Adam Mickiewicz", 400, true));

        czytelnicy.add(new Czytelnik("Jan", "Kowalski", 12345, 0));
        czytelnicy.add(new Czytelnik("Anna", "Nowak", 12346, 0));
        czytelnicy.add(new Czytelnik("Piotr", "Wiśniewski", 12347, 0));

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/", new StaticFileHandler());
        server.createContext("/api/ksiazki", new KsiazkiHandler());
        server.createContext("/api/czytelnicy", new CzytelnicyHandler());
        server.createContext("/api/wypozycz", new WypozyczHandler());
        server.createContext("/api/zwroc", new ZwrocHandler());
        server.createContext("/api/dodajKsiazke", new DodajKsiazkeHandler());
        server.createContext("/api/dodajCzytelnika", new DodajCzytelnikaHandler());

        server.setExecutor(null);
        server.start();
        System.out.println("Serwer biblioteki uruchomiony na http://localhost:8080");
    }

    private static void sendJson(HttpExchange exchange, int code, String json) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(code, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }

    private static Map<String, String> parseQuery(String query) {
        Map<String, String> params = new HashMap<>();
        if (query == null || query.isEmpty()) return params;
        for (String param : query.split("&")) {
            String[] pair = param.split("=", 2);
            if (pair.length == 2) {
                params.put(URLDecoder.decode(pair[0], StandardCharsets.UTF_8),
                           URLDecoder.decode(pair[1], StandardCharsets.UTF_8));
            }
        }
        return params;
    }

    private static Map<String, String> parseBody(HttpExchange exchange) throws IOException {
        InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
        BufferedReader br = new BufferedReader(isr);
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line);
        }
        return parseQuery(sb.toString());
    }

    private static String ksiazkaToJson(Ksiazka k) {
        int wypozyczajacyNumerKarty = (k.getWypozyczajacy() != null) ? k.getWypozyczajacy().getNumerKarty() : -1;
        return "{\"tytul\":\"" + escapeJson(k.getTytul()) + "\","
             + "\"autor\":\"" + escapeJson(k.getAutor()) + "\","
             + "\"liczbaStron\":" + k.getLiczbaStron() + ","
             + "\"dostepna\":" + k.isDostepna() + ","
             + "\"wypozyczajacyNumerKarty\":" + wypozyczajacyNumerKarty + "}";
    }

    private static String czytelnikToJson(Czytelnik c) {
        return "{\"imie\":\"" + escapeJson(c.getImie()) + "\","
             + "\"nazwisko\":\"" + escapeJson(c.getNazwisko()) + "\","
             + "\"numerKarty\":" + c.getNumerKarty() + ","
             + "\"liczbaWypozyczen\":" + c.getLiczbaWypozyczen() + "}";
    }

    private static String escapeJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    static class StaticFileHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if (path.equals("/")) path = "/index.html";

            String basePath = System.getProperty("user.dir");
            File file = new File(basePath + "/frontend" + path);

            if (file.exists() && file.isFile()) {
                String contentType = "text/html; charset=UTF-8";
                if (path.endsWith(".css")) contentType = "text/css; charset=UTF-8";
                else if (path.endsWith(".js")) contentType = "application/javascript; charset=UTF-8";

                exchange.getResponseHeaders().set("Content-Type", contentType);
                byte[] bytes = Files.readAllBytes(file.toPath());
                exchange.sendResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            } else {
                String response = "404 Not Found";
                exchange.sendResponseHeaders(404, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        }
    }

    static class KsiazkiHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equals(exchange.getRequestMethod())) {
                sendJson(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < biblioteka.getLiczbaKsiazek(); i++) {
                if (i > 0) json.append(",");
                json.append(ksiazkaToJson(biblioteka.getKsiazki()[i]));
            }
            json.append("]");
            sendJson(exchange, 200, json.toString());
        }
    }

    static class CzytelnicyHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equals(exchange.getRequestMethod())) {
                sendJson(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < czytelnicy.size(); i++) {
                if (i > 0) json.append(",");
                json.append(czytelnikToJson(czytelnicy.get(i)));
            }
            json.append("]");
            sendJson(exchange, 200, json.toString());
        }
    }

    static class WypozyczHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendJson(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }
            Map<String, String> params = parseBody(exchange);
            String tytul = params.get("tytul");
            String numerKartyStr = params.get("numerKarty");

            if (tytul == null || numerKartyStr == null) {
                sendJson(exchange, 400, "{\"error\":\"Brak wymaganych parametrów\"}");
                return;
            }

            int numerKarty = Integer.parseInt(numerKartyStr);
            Czytelnik czytelnik = null;
            for (Czytelnik c : czytelnicy) {
                if (c.getNumerKarty() == numerKarty) {
                    czytelnik = c;
                    break;
                }
            }

            if (czytelnik == null) {
                sendJson(exchange, 404, "{\"error\":\"Nie znaleziono czytelnika\"}");
                return;
            }

            Ksiazka ksiazka = biblioteka.znajdzKsiazkePoTytule(tytul);
            if (ksiazka == null) {
                sendJson(exchange, 404, "{\"error\":\"Nie znaleziono książki\"}");
                return;
            }

            if (!ksiazka.isDostepna()) {
                sendJson(exchange, 400, "{\"error\":\"Książka jest już wypożyczona\"}");
                return;
            }

            biblioteka.wypozyczKsiazke(tytul, czytelnik);
            sendJson(exchange, 200, "{\"message\":\"Książka \\\"" + escapeJson(tytul) + "\\\" wypożyczona przez " + escapeJson(czytelnik.toString()) + "\"}");
        }
    }

    static class ZwrocHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendJson(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }
            Map<String, String> params = parseBody(exchange);
            String tytul = params.get("tytul");
            String numerKartyStr = params.get("numerKarty");

            if (tytul == null || numerKartyStr == null) {
                sendJson(exchange, 400, "{\"error\":\"Brak wymaganych parametrów\"}");
                return;
            }

            int numerKarty = Integer.parseInt(numerKartyStr);
            Czytelnik czytelnik = null;
            for (Czytelnik c : czytelnicy) {
                if (c.getNumerKarty() == numerKarty) {
                    czytelnik = c;
                    break;
                }
            }

            if (czytelnik == null) {
                sendJson(exchange, 404, "{\"error\":\"Nie znaleziono czytelnika\"}");
                return;
            }

            Ksiazka ksiazka = biblioteka.znajdzKsiazkePoTytule(tytul);
            if (ksiazka == null) {
                sendJson(exchange, 404, "{\"error\":\"Nie znaleziono książki\"}");
                return;
            }

            if (ksiazka.isDostepna()) {
                sendJson(exchange, 400, "{\"error\":\"Książka jest już w bibliotece\"}");
                return;
            }

            if (ksiazka.getWypozyczajacy() == null || ksiazka.getWypozyczajacy().getNumerKarty() != czytelnik.getNumerKarty()) {
                sendJson(exchange, 403, "{\"error\":\"Książka nie może być zwrócona przez tego czytelnika - nie jest jej wypożyczającym.\"}");
                return;
            }

            biblioteka.zwrocKsiazke(tytul, czytelnik);
            sendJson(exchange, 200, "{\"message\":\"Książka \\\"" + escapeJson(tytul) + "\\\" zwrócona przez " + escapeJson(czytelnik.toString()) + "\"}");
        }
    }

    static class DodajKsiazkeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendJson(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }
            Map<String, String> params = parseBody(exchange);
            String tytul = params.get("tytul");
            String autor = params.get("autor");
            String liczbaStronStr = params.get("liczbaStron");

            if (tytul == null || autor == null || liczbaStronStr == null) {
                sendJson(exchange, 400, "{\"error\":\"Brak wymaganych parametrów\"}");
                return;
            }

            int liczbaStron = Integer.parseInt(liczbaStronStr);
            Ksiazka nowaKsiazka = new Ksiazka(tytul, autor, liczbaStron, true);
            biblioteka.dodajKsiazke(nowaKsiazka);
            sendJson(exchange, 200, "{\"message\":\"Dodano książkę: " + escapeJson(tytul) + "\"}");
        }
    }

    static class DodajCzytelnikaHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendJson(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }
            Map<String, String> params = parseBody(exchange);
            String imie = params.get("imie");
            String nazwisko = params.get("nazwisko");
            String numerKartyStr = params.get("numerKarty");

            if (imie == null || nazwisko == null || numerKartyStr == null) {
                sendJson(exchange, 400, "{\"error\":\"Brak wymaganych parametrów\"}");
                return;
            }

            int numerKarty = Integer.parseInt(numerKartyStr);
            for (Czytelnik c : czytelnicy) {
                if (c.getNumerKarty() == numerKarty) {
                    sendJson(exchange, 400, "{\"error\":\"Czytelnik z tym numerem karty już istnieje\"}");
                    return;
                }
            }

            Czytelnik nowy = new Czytelnik(imie, nazwisko, numerKarty, 0);
            czytelnicy.add(nowy);
            sendJson(exchange, 200, "{\"message\":\"Dodano czytelnika: " + escapeJson(imie) + " " + escapeJson(nazwisko) + "\"}");
        }
    }
}
