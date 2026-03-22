[2026-03-22 15:07] - Updated by Junie
{
    "TYPE": "correction",
    "CATEGORY": "state inconsistency",
    "EXPECTATION": "After a successful return, the book should no longer appear on the borrowed list and messages should reflect the actual outcome.",
    "NEW INSTRUCTION": "WHEN return is successful THEN remove book from borrowed list and update availability"
}

[2026-03-22 15:10] - Updated by Junie
{
    "TYPE": "correction",
    "CATEGORY": "list filtering",
    "EXPECTATION": "Only books actually borrowed by the user should appear on their borrowed list, reflecting the real borrower-state.",
    "NEW INSTRUCTION": "WHEN listing a user's borrowed books THEN include only books borrowed by that user"
}

