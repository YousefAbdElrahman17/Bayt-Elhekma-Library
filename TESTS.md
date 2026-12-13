# Test Report – Bayt Al Hekma Library Management System

## 1. Input and Storage Checks

The program uses arrays as its main storage mechanism.

The following conditions should be handled with clear error messages:

- Invalid input: entering text instead of a number should not crash the program.
- Unknown ID: attempting to use a non-existing member or item ID should be rejected.
- Invalid menu choice: entering a choice outside the available options should be rejected.
- Blank required text: empty names, titles, or other required text should not be accepted.
- Negative late days: negative values should be rejected.
- Duplicate IDs: duplicate catalogue IDs or membership IDs should not be stored.
- Full arrays: adding a new record when the array is full should be rejected without changing existing records.

## 2. Example Walkthrough

The following scenario demonstrates the relationship between library items and members.

1. Register Student Sara (ID 101, Grade 9).
2. Register Teacher Omar (ID 102, Department: Science).
3. Add Book 201, Magazine 202, and DVD 203.
4. Sara borrows Book 201.
   - The book should show borrower ID 101.
   - Sara's borrowed items count should become 1/3.
5. Omar attempts to return Book 201.
   - The operation should be rejected because Omar is not the borrower.
   - The book and both members' records should remain unchanged.
6. Sara returns Book 201 six days late.
   - The book should become available.
   - Sara's borrowed items count should return to 0/3.
   - The program should display a late fee of EGP 3.00.

The same borrowing and returning logic should work for Books, Magazines, and DVDs.

## 3. Test Cases

The following test cases cover the required borrowing, returning, validation, and storage scenarios.

| # | Test Case | Expected Result | Actual Result |
|---|---|---|---|
| 1 | Successfully borrow and return an item, including the correct late fee. | Borrowing and returning succeed, both records update correctly, and the correct fee is displayed. | 🟡 Pending |
| 2 | Return an item on time (0 late days). | The item becomes available, the member's borrowed count decreases, and the fee is EGP 0.00. | 🟡 Pending |
| 3 | Attempt to borrow an item that is already borrowed by another member. | The operation is rejected, and neither record changes. | 🟡 Pending |
| 4 | Attempt to return an item using the wrong member ID. | The return is rejected, and the item and member records remain unchanged. | 🟡 Pending |
| 5 | A student attempts to borrow a fourth item. | The operation is rejected because the student's borrowing limit is 3. | 🟡 Pending |
| 6 | A teacher attempts to borrow a sixth item. | The operation is rejected because the teacher's borrowing limit is 5. | 🟡 Pending |
| 7 | Return a Magazine late. | The Magazine becomes available, the member's borrowed count decreases, and the correct late fee is displayed. | 🟡 Pending |
| 8 | Return a DVD late. | The DVD becomes available, the member's borrowed count decreases, and the correct late fee is displayed. | 🟡 Pending |
| 9 | Enter letters where a number is expected. | The program displays an error message and continues running without crashing. | 🟡 Pending |
| 10 | Attempt to add a duplicate ID or add a record when the array is full. | The new record is rejected and is not stored; existing records remain unchanged. | 🟡 Pending |

## 4. Additional Tests

Additional tests may be performed to verify other validation cases:
| # | Test Case | Expected Result | Actual Result |
|---|---|---|---|
| 11 | Register a member with a blank name. | Registration is rejected, and no member is stored. | 🟡 Pending |
| 12 | Add an item with a blank title. | The item is rejected, and no item is stored. | 🟡 Pending |
| 13 | Enter a negative number of late days when returning an item. | The input is rejected, and the return operation is not completed. | 🟡 Pending |
| 14 | Enter an invalid menu choice. | The program displays an error message and asks for a valid choice. | 🟡 Pending |
| 15 | Search for a non-existing item ID. | The program displays a clear message indicating that the item was not found. | 🟡 Pending |
| 16 | Search for a non-existing member ID. | The program displays a clear message indicating that the member was not found. | 🟡 Pending |
| 17 | Attempt to borrow an item when the member has already reached the borrowing limit. | The operation is rejected, and the item remains available. | 🟡 Pending |
| 18 | Attempt to return an item that is not currently borrowed. | The operation is rejected, and the records remain unchanged. | 🟡 Pending |
| 19 | Attempt to return an item using a valid member ID but an invalid item ID. | The operation is rejected, and no records are changed. | 🟡 Pending |
| 20 | Attempt to register members until the members array reaches its capacity, then register one more. | The additional member is rejected, and existing records remain unchanged. | 🟡 Pending |
| 21 | Attempt to add items until the items array reaches its capacity, then add one more. | The additional item is rejected, and existing records remain unchanged. | 🟡 Pending |

## 5. Test Results

Actual results should be updated after running each test case.

- **Passed:** The actual result matches the expected result.
- **Failed:** The actual result does not match the expected result.
- **Pending:** The test has not been performed yet.
