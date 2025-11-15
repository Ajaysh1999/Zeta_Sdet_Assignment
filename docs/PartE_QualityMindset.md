**Part E – Quality Mindset & Collaboration**
1. Response to Developer Saying “Saved Views is a simple feature, we don’t need negative tests.”

Even simple features can fail in real-world scenarios due to invalid inputs or unexpected user behavior.
Negative tests catch issues like duplicate names, incorrect name lengths, invalid payloads, or missing authentication.
Skipping negative tests can lead to data inconsistencies or broken user experiences in production.
These tests prevent regressions when backend validations or logic change in future releases.
Fixing issues early is far cheaper and faster than fixing customer-facing production bugs.
The goal is not to slow development but to ensure the release is stable and reliable.

2. High-Risk Bug Found Before Release, Product Wants to Ship Without Delay

I would first clearly communicate the impact, frequency, and business risk of the bug using reproducible steps, logs, and evidence. Then I would propose a balanced plan:

Define a safe workaround if one exists
Identify whether a targeted fix can be done quickly
Suggest feature-flagging the impacted functionality if possible
Increase monitoring for the specific scenario after release
If the risk is significant (e.g., data corruption or security exposure), I will push back respectfully and explain that shipping could impact customer trust. The goal is not to delay release, but to ship safely.

3. As Long-Term QA Owner, 3 Things to Ensure Ongoing Quality

Automated Regression Suite (API + UI)
Build and maintain automation for Saved View creation, apply, rename, delete, and validation rules to prevent future regressions.

**Monitoring & Alerts**

Set up dashboards and alerts for API error rates, slow queries, and failed Saved View operations. This helps detect issues early in production.
Data Quality & Periodic Audits
Regularly verify no user exceeds the 20-view limit, no duplicate names exist, and no orphaned data persists after deletes.
Review logs for unexpected failures or anomalies.