# AICTE Complaint & SLA Monitoring Dashboard (SIH26264)

A full-stack grievance redressal and SLA monitoring dashboard built to track institutional complaints, enforce 7-day Service Level Agreement (SLA) deadlines, detect repeat issues, and streamline bureau assignments.

## Tech Stack
- **Backend:** Java, Spring Boot (Layered Architecture: Entity, Repository, Service, Controller), REST APIs
- **Database:** MySQL (`users`, `bureaus`, `complaints`, `status_logs`)
- **Frontend:** HTML5, CSS3 (Dark Glassmorphism UI with pastel KPI cards), Vanilla JavaScript

## Key Features
- **Live KPI Summary Cards:** Real-time counts for Total, Open, In Progress/Assigned, Escalated, Resolved, Repeat Issues, and Resolution Rate.
- **Automated 7-Day SLA Tracking:** Automatically calculates SLA deadlines on submission and flags overdue complaints with one-click escalation.
- **Repeat-Issue Detection:** Identifies and tags recurring complaints from the same institution and category.
- **Bureau Assignment & Status Workflows:** Assign complaints to specific bureaus (`Grievance Redressal Cell`, `Regulation Bureau`, `Approval Bureau`, `Scholarship Cell`) and track status updates.
- **Audit Logging:** Maintains a complete history of status transitions inside the `status_logs` table.
- **Status Filtering:** Quickly filter complaints by their current workflow status.

## Project Structure
```text
src/main/java/com/aicte/complaint_dashboard/
├── controller/   # REST API endpoints (ComplaintController, BureauController)
├── entity/       # JPA Entities (User, Bureau, Complaint, StatusLog)
├── repository/   # Spring Data JPA Repositories
└── service/      # Business logic & SLA calculations (ComplaintService)
src/main/resources/
├── static/index.html       # Single-page responsive dashboard UI
└── application.properties  # Database configuration
