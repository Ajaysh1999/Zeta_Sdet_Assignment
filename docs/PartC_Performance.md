**Part C – Performance & Load**

**C1. Performance Test Strategy**

Objective :Evaluate the performance, scalability, and stability of the Saved Views API under realistic user load, especially during peak usage (up to 2,000 concurrent users).
Endpoints to Test

**POST /api/saved-views (create)**
**GET /api/saved-views (list)**
**POST /api/saved-views/{id}/apply (apply)**

Scenarios to Simulate
**1. Create Saved Views Under Load (POST)**
Simulate multiple users creating views simultaneously.
Validate performance under peak spikes.
Ensure no duplicate names due to race conditions.
Observe DB write performance and transaction handling.

**2. Listing Saved Views (GET)**
Simulate frequent GET requests every few seconds.
Ensure sorted view list is returned correctly.
Measure latency under peak traffic.
Validate DB read efficiency (indexing on user_id and updated_at).

**3. Apply Saved View (POST /apply)**
High frequency apply operations across multiple tabs/sessions.
Assess backend ability to fetch and apply configuration quickly.
Validate no stale or conflicting state across concurrent sessions.

**Workload Patterns**
1. Ramp-Up
Users gradually increase from 100 → 500 → 1000 → 2000
Helps identify early degradation or bottlenecks.

**2. Steady Load**

Maintain 2000 concurrent virtual users for 10–30 minutes.
Measure system stability, memory usage, DB slow queries.

**3. Stress Test**

Push beyond limits (e.g., 3000–4000 users)
Identify breaking points, saturation levels, and error behavior.

**4. Spike Test**

Sudden jump from 0 → 2000 users in seconds
Useful for real-world scenarios like team-wide sync or planning week.

**Tools**

JMeter – UI-friendly, widely used for HTTP/REST load testing
k6 – Modern, fast, script-based, good for CI integration
Locust – Python-based load testing, ideal for custom flows
Data & Environment Setup
Pre-create test users (50–200 users).
Ensure test users have varying numbers of existing saved views (0–20).
Isolate environment from production.
Enable DB logs & APM monitoring (Datadog / NewRelic / Prometheus).

**C2. KPIs & Interpretation**

| **Metric**                | **Why It Matters**                              | **Example Target / Threshold** | **If It Fails, First Check…**                          |
| ------------------------- | ----------------------------------------------- | ------------------------------ | ------------------------------------------------------ |
| **p95 Latency**           | Measures worst-case latency for 95% of requests | GET < 300ms, POST < 500ms      | Slow DB queries, missing indexes, network latency      |
| **Error Rate (%)**        | Indicates failures under load                   | < 1% total errors              | API timeouts, rate limits, DB contention               |
| **Throughput (req/sec)**  | Measures system’s processing capacity           | 500–1000 req/sec               | Thread pool limits, CPU saturation                     |
| **DB Slow Queries**       | Indicates DB bottlenecks                        | < 1% queries > 200ms           | Missing index on `user_id`, connection pool exhaustion |
| **CPU/Memory Usage**      | Helps detect resource issues                    | CPU < 75%, Memory < 80%        | Memory leaks, poorly optimized queries                 |
| **Connection Pool Usage** | Ensures DB scalability                          | Pool not maxed out             | Idle connections, max pool size too low                |

**Interpretation of Results**

If latency or errors exceed thresholds:
Check server logs for timeouts, thread pool saturation, or rate limiting.
Analyze database slow query logs (indexes, locking, sequential scans).
Inspect API throughput vs. CPU/memory utilization to find bottlenecks.
Evaluate concurrency handling, especially during rename/delete/apply tests.
Re-run load tests after applying fixes to validate improvements.
Performance testing should be iterative—measure, optimize, re-test—until the system meets stability and latency goals under peak load.