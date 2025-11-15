**Part B – API & Data Thinking**

**B1. API Test Cases**

| **ID** | **Area**            | **Scenario**                            | **Steps**                                          | **Expected Result**                                                     | **Priority** |
| ------ | ------------------- | --------------------------------------- | -------------------------------------------------- | ----------------------------------------------------------------------- | ------------ |
| API01  | Auth                | Access Saved Views without auth token   | Send GET `/api/saved-views` without token          | Response `401 Unauthorized`                                             | P0           |
| API02  | Create              | Create a Saved View with valid payload  | POST `/api/saved-views` with valid name + config   | Response `201 Created` with correct data returned                       | P0           |
| API03  | Validation          | Create a Saved View with duplicate name | Create one view → POST again with same name        | Response `400 Bad Request`: “View name must be unique”                  | P0           |
| API04  | Validation          | Create a view with invalid name length  | POST with name <3 or >50 characters                | Response `400 Bad Request`                                              | P1           |
| API05  | Limit               | Enforce max 20 Saved Views per user     | Create 20 views → try creating 21st                | Response `400` with message “Max limit reached”                         | P0           |
| API06  | Data Integrity      | GET returns all user’s created views    | Create multiple views → GET `/api/saved-views`     | Response returns correct list with accurate timestamps                  | P0           |
| API07  | Update              | Rename Saved View successfully          | PATCH `/api/saved-views/{id}` with new name        | Response `200 OK`; updated_at timestamp changes                         | P1           |
| API08  | Negative Update     | Rename view with duplicate name         | Create two views → rename view B to name of view A | Response `400 Bad Request`                                              | P1           |
| API09  | Apply               | Apply existing Saved View               | POST `/api/saved-views/{id}/apply`                 | Response `200 OK`; backend confirms applied config                      | P1           |
| API10  | Delete              | Delete a Saved View                     | DELETE `/api/saved-views/{id}`                     | Response `204 No Content`; view disappears from GET results             | P0           |
| API11  | Idempotency         | Delete already deleted/nonexistent view | DELETE same ID twice                               | Second delete returns `404 Not Found` or safe idempotent `204` (ask PM) | P2           |
| API12  | Unauthorized Modify | Try updating another user's Saved View  | User A creates view → User B PATCH on that ID      | Response `403 Forbidden`                                                | P0           |

**B2. Response Validation – Code (Pseudocode)**
The following pseudocode validates the response of
GET /api/saved-views:
response = http.get("/api/saved-views")

# 1. Validate status code
assert response.status_code == 200

# 2. Validate response is a JSON array
data = response.json()
assert isinstance(data, list)

# 3. Validate required fields for each element
required_fields = ["id", "name", "created_at", "updated_at"]

for view in data:
for field in required_fields:
assert field in view
assert view[field] is not None

# 4. Validate sorting by updated_at (descending)
for i in range(len(data) - 1):
assert data[i]["updated_at"] >= data[i + 1]["updated_at"]

**B3. Database Validation – PostgreSQL (Reasoning Only)**

1.To ensure data correctness and integrity, I would validate the following:
2.Saved Views are stored correctly in the database with accurate fields (id, user_id, name, filters, sort_order, columns, timestamps).
3.User isolation is maintained: only views with the correct user_id appear for each user.
4.Unique constraint is enforced on (user_id, name).
5.Check max-limit rule: ensure no user row exceeds 20 saved views.
6.Timestamps (created_at, updated_at) correctly update on create and rename, but not overwritten incorrectly.
7.When a view is deleted, verify the row is removed completely without orphaned references.
8.Confirm that apply operation does NOT modify persistent view data unintentionally.
9.Validate that no partial/incomplete rows exist after failed or interrupted operations.
10.Check schema indexes exist for faster reads (e.g., index on user_id for GET listing).
