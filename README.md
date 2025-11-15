**Zeta SDET Take-Home Assignment**

This repository contains my complete solution for the SDET Take-Home Assignment, covering:

**Part A — Test Design & Risk Analysis**
**Part B — API Test Strategy & Example Payloads**
**Part C — Performance Testing Approach**
**Part D — Coding Exercises (Java)**
**Part E — Quality Mindset & Collaboration**

The project is structured to showcase:
✔ Test design skills
✔ API thinking
✔ Clean code fundamentals
✔ Performance strategy
✔ QA mindset
✔ Proper documentation
✔ Project organization using Maven

📂 Project Structure
Zeta_Sdet_Assignment/
│
├── docs/
│   ├── PartA_TestDesign.md
│   ├── PartB_API_Data.md
│   ├── PartC_Performance.md
│   ├── PartD_CodingExplanation.md
│   └── PartE_QualityMindset.md
│
├── src/
│   └── test/
│       └── java/
│               ├── ReverseWords.java
│               ├── SecondLargest.java
│               └── Fibonacci.java
│
├── resources/
│   └── testcases/
│       └── zeta_testcases.xlsx  (Excel test cases for Part A)
│
└── pom.xml

🧩 Part A — Test Design (Functional + Risk-Based)

This part covers the Saved Views feature testing.

Deliverables:

A1 – Assumptions
Clearly documented functional assumptions based on incomplete requirements.

A1 – Questions for Product/Dev
Clarifications required before starting detailed test planning.

A2 – Risk-Based Test Strategy
Covers data integrity, validation, concurrency, and negative scenarios.

A3 – Test Scenarios & Test Cases
Functional test cases covering Create, Read, Update, Delete, and Apply Saved Views.

📌 Detailed content available in:
docs/PartA_TestDesign.md

📌 Excel containing structured test cases:
resources/testcases/zeta_testcases.xlsx

🚀 Part B — API Testing (Data + Scenarios)

Includes:

API endpoints (assumed)
Request/response structures
Positive & negative test coverage
Edge cases (duplicate names, >20 views, invalid tokens)
Sample payloads for create, rename, delete, apply

📌 Detailed content available in:
docs/PartB_API_Data.md

⚡ Part C — Performance Testing Approach
Performance strategy designed for:

Load testing
Stress & spike testing
Concurrency scenarios
Data validation under load
Tooling recommendations (k6 / JMeter)
API SLAs and KPIs

📌 Detailed content in:
docs/PartC_Performance.md

🧮 Part D — Coding Exercises (Java)

Pure Java implementations without using built-in shortcuts.
Implemented Programs:
Reverse Words in a Sentence
Second Largest Distinct Number
Fibonacci Sequence (first 10 numbers)
Each solution includes:
Problem explanation
Approach
Step-by-step dry run
Final Java implementation

📌 Explanations in:
docs/PartD_CodingExplanation.md

📌 Java code in:
src/test/java/com/zeta/sdet/assignment/

🤝 Part E — Quality Mindset & Collaboration

Demonstrates how I handle:
Developer pushback (why negative tests matter)
High-risk bugs found before release
Long-term QA ownership strategy
Communication mindset and risk explanation

📌 Detailed responses in:
docs/PartE_QualityMindset.md

🧰 Tech Stack

Java 11
Maven
Markdown for documentation
IntelliJ Idea
Excel for test cases
📦 How to Run the Java Programs
Each Java file contains a main() method.
To run:
Right-click → Run ReverseWords
Right-click → Run SecondLargest
Right-click → Run Fibonacci
All logic is under:
src/test/java

📝 Notes

This assignment was structured professionally to simulate:

Product understanding
Test planning depth
API thinking
Concurrency/edge-case awareness
Clean folder structure
Practical automation mindset

Thank You

If you need any clarifications, additional automation samples, or want to run API scripts, feel free to contact me.