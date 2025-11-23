Author: Andrei Sorin Ștefan
Lead Routing Demo — EnergieJungle Prototype


Project Intent & Scope

This prototype was intentionally kept minimal the objective was not UI design, branding, or production deployment.
The goal was to explore and demonstrate:
dynamic, configuration-driven questionnaire logic
scoring and recommendation engine
partner eligibility and lead routing
clean Spring Boot + Kotlin backend structure
a lightweight Vue 3 interface consuming the API
The UI is intentionally simple, functional and purpose-driven.
Visual styling can be extended later — the focus here is backend architecture, flexibility and scalability.
The focus is clarity, extensibility, and a foundation that can evolve into the real EnergieJungle backend.
Demo Videos
🎥 Full Flow Walkthrough
https://youtu.be/XXXXX

🎥 How dynamic questions work (edit JSON → instant UI change)
https://youtu.be/YYYYY

🎥 Code + architecture explanation (2 min)
https://youtu.be/ZZZZZ

 
Tech Stack

Backend
Java 17
Kotlin 1.9
Spring Boot 3.5.7
Jackson JSON
Gradle Kotlin DSL
RESTful API
UUID lead identification
Local JSON persistence (demo mode)

Frontend
Vue 3 + Composition API
TailwindCSS
Fetch API
Vue Router
Data Storage
keuzehulp.json — dynamic questions & partner config
leads-history.json — submission log for QA/testing

 Running the Project
Backend
cd backend
./gradlew bootRun


Runs at:
http://localhost:9090

Frontend
cd frontend
npm install
npm run dev


Runs at:
http://localhost:9091

 Key Features

 Dynamic questionnaire — editable without code
 Config-driven scoring model
 Partner routing based on eligibility rules
 Clean REST interface between UI & backend
 Dutch postal code validation
 Lead history for debugging, QA & analytics
 Zero-deployment updates — modify JSON, restart server

 Project Structure
Backend
backend/
└── src/
    └── main/
        ├── kotlin/com/energiejungle/leadrouting/
        │   ├── LeadRoutingDemoApplication.kt     # App entrypoint
        │   ├── LeadRequest.kt                    # Lead data model
        │   │
        │   ├── api/                              # REST endpoints
        │   │   ├── KeuzehulpController.kt        # Questions, scoring, routing
        │   │   └── LeadController.kt             # Example extra endpoint
        │   │
        │   └── config/                           # Framework-level config
        │       ├── CorsConfig.kt
        │       └── WebConfig.kt
        │
        └── resources/
            ├── application.properties
            ├── keuzehulp.json                    # Questions + partners
            ├── leads-history.json                # Submission log

Frontend
frontend/
└── src/
    ├── pages/
    │   ├── Home.vue
    │   ├── Keuzehulp.vue        # Questionnaire flow
    │   └── LeadFlow.vue         # Lead history table
    │
    ├── router/
    └── services/                # API layer

 Dynamic Questionnaire

The UI does not contain hard-coded questions.
Instead, it loads configuration from:
GET /api/keuzehulp/questions

Updating:
number of questions
labels
scoring
options
ordering
…requires no UI changes — just edit the JSON.

 Partner Routing Example Output
{
  "id": "4c109b5c-f069-4b01-972c-20fcf50946e7",
  "timestamp": "2025-11-23T03:28:54.830802400",
  "score": 174,
  "recommendation": "Full Electric Heat Pump",
  "partnerName": "EcoHeat Solutions",
  "partnerUrl": "https://ecoheat.nl/api/leads"
}

 Scope of Prototype

Intentionally not included yet — by design:
no database
no authentication
no real partner dispatching (webhooks/emails)
no retry queue / failover logic
no analytics dashboard
no admin config editor
Reason: real business rules & workflows must first be defined with the technical team.

 Suggested Next Steps (If Project Continues)

move config & leads into PostgreSQL
build partner delivery service (webhooks / API / email)
admin dashboard for editing questions & scoring
test coverage & CI pipeline
rate limiting & distribution balancing
integration with Google Sheets or CRM


Purpose of Submission

This demo exists to show:
how I think about backend architecture
how I design scalable, flexible systems
ability to adapt quickly to a new tech stack (Kotlin)
readiness to collaborate and build EnergieJungle further

 Contact
If you'd like a guided walkthrough or have technical questions, I’m happy to explain any part of the system.

 Final note
The value of this demo is not complexity  it’s clean structure, clarity, predictability, and future scalability.





                      ┌─────────────────────────┐
                      │        User (UI)        │
                      └─────────────┬───────────┘
                                    │
                       answers via browser
                                    │
                                    ▼
                     ┌──────────────────────────┐
                     │  Vue 3 Frontend (SPA)    │
                     │  - Dynamic questionnaire │
                     │  - Input validation      │
                     └─────────────┬────────────┘
                                   │  REST call
                     GET /questions│  POST /submit
                                   ▼
           ┌──────────────────────────────────────────┐
           │     Spring Boot + Kotlin Backend         │
           │                                          │
           │  KeuzehulpController                     │
           │  - loads JSON config                     │
           │  - calculates score                      │
           │  - determines recommendation             │
           │  - selects eligible partner              │
           └──────────────┬──────────────────────────┘
                          │
                          │ reads configuration
                          ▼
          ┌──────────────────────────────────────────┐
          │           keuzehulp.json                 │
          │ - questions                              │
          │ - scoring rules                          │
          │ - partner eligibility & endpoints        │
          └──────────────────────────────────────────┘
                          │
                          │ generates lead entry
                          ▼
        ┌────────────────────────────────────────────┐
        │            leads-history.json              │
        │  - timestamped stored submissions          │
        │  - recommendation & selected partner       │
        └────────────────────────────────────────────┘
                          │
                          │ used for testing, QA
                          ▼
             ┌─────────────────────────────┐
             │ LeadFlow.vue (History Page) │
             └─────────────────────────────┘


Why JSON Configuration?

For this demo, all routing rules, scoring values, and partner eligibility logic are stored in a structured JSON file.
This approach was intentionally chosen because:
It keeps the system fully editable without code changes
Enables rapid prototyping, iteration, and A/B testing
Allows product or business teams to adjust questions, scoring, or partner settings independently
Mirrors how a future CMS or admin dashboard may function
Can be migrated to a relational database (PostgreSQL/MySQL) at any time with minimal refactoring
If the project evolves toward higher traffic, complex analytics, dashboards, or multi-tenant partner management, the existing JSON schema can be directly mapped into SQL tables — meaning no architectural redesign is needed.

