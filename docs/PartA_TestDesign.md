PART A - Test Design
A1.Assumptions

1.Saved Views are user-specific — no sharing between users.
2.The maximum number of saved views per user is 20 (as per spec).
3.View names must be unique per user and limited to 3–50 characters.
4.When a view is applied, only the UI grid configuration (filters, sort order, visible columns) changes; underlying data remains unchanged.
5.“Last updated time” updates when a view is created, renamed, or applied.
6.REST API requires a valid authentication token; unauthorized access returns 401.
7.Database automatically maintains created_at and updated_at timestamps.
8.Saved Views are stored in a single relational table with a foreign key to the user table.

A1.Questions to Ask the Product Manager / Developer

1.When a user applies a Saved View, does it persist automatically for future sessions or only apply temporarily?
2.Can multiple browser tabs for the same user maintain different active views, or is the applied view global per user?
3.Should the system allow saving a view if no filters/sorts/columns are configured (i.e., an “empty” view)?
4.What happens if the backend or network fails during Save/Rename/Delete — is there retry or rollback logic?
5.Does deleting a Saved View require confirmation through API or only via UI prompt?
6.What is the expected response structure and status codes for each API call (e.g., 201 on create, 204 on delete)?
7.Is there any API rate limit (e.g., throttling if user rapidly creates/deletes views)?
8.Are there any audit logs or activity tracking requirements for Saved View operations?

A2.Risk-Based Test Strategy

| **Risk Area**                    | **Why It’s Risky**                                                                                     | **Test Approach**                                                                                                            | **Tools / Techniques**                  |
| -------------------------------- | ------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------- | --------------------------------------- |
| **Data Consistency & Integrity** | Incorrect mapping between Saved Views and users can expose or mix other users’ data.                   | Validate data isolation at **API & DB levels** — ensure user A never sees user B’s Saved Views. Include auth-negative tests. | Postman / REST Assured + SQL validation |
| **Validation & Edge Cases**      | Name uniqueness, character limits, and max 20 views can easily break under poor validation.            | Negative testing via **API & UI**. Attempt duplicates, overly long names, and >20 views.                                     | Postman, Selenium / Playwright          |
| **Concurrency & State Sync**     | Users may open multiple tabs, rename/delete simultaneously. Could cause race conditions or stale data. | Perform **parallel API calls** (rename/delete/apply) and verify final state via GET.                                         | JMeter or k6 for parallel simulation    |
