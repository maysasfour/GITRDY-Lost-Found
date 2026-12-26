# GITRDY Lost & Found

Team Gray's development skeleton starts Spring Boot on port 8080 and displays the project title in React. All six features are planned for the next sprint.

## Local setup

Install Git Bash, JDK 21, Node.js 22.12+ with npm, and Docker with Compose v2. Start Docker. Run each block from the repository root.

In Git Bash terminal 1, create the local settings once and start PostgreSQL.

```bash
cp -n .env.example .env
docker compose up -d postgres
```

Compose reads the root `.env` automatically. In the same terminal, export the file's assignments so Maven and Spring Boot inherit them. Keep values compatible with Bash. Spring reads all four variables in `application.yml` and connects through localhost.

```bash
set -a
source ./.env
set +a
(cd backend && ./mvnw spring-boot:run)
```

In Git Bash terminal 2, start Vite and open the local URL it prints.

```bash
(cd frontend && npm ci && npm run dev)
```

Press Ctrl+C in both terminals, then stop PostgreSQL. The named volume retains its data.

```bash
docker compose down
```

## Database and domain model

The Java domain types and service interfaces describe the planned features. React components are placeholders. The backend does not yet read or write reports.

To create the tables once in an empty database, run this from the root after PostgreSQL starts and the variables above are exported.

```bash
docker compose exec -T postgres psql -v ON_ERROR_STOP=1 -U "$POSTGRES_USER" -d "$POSTGRES_DB" < Database/database.sql
```

Insert the shared report and its matching lost or found row in one transaction using the same report ID. The schema allows at most one approved claim per found item.

## Feature map

Folders are relative to `frontend/src/features/` and `backend/src/main/java/com/gitrdy/lostfound/`. Backend tests mirror the Java packages under `src/test/java/`.

| Requirement | Frontend | Backend | Planned behavior |
| --- | --- | --- | --- |
| R01 Report lost | `report-lost` | `items` | Require item name and last seen location. Allow description, category and date lost. Date lost cannot be in the future. |
| R02 Report found | `report-found` | `items` | Require description and found location. Allow item name, category and date found. Date found cannot be in the future. |
| R03 Search and filter | `search-items` | `search` | Return only items matching all supplied criteria across item name, category and location. |
| R04 Claim an item | `submit-claim` | `claims` | A user may submit at most one claim per specific found item. |
| R05 Manage claims | `admin-claims` | `claims` | Admins can view, approve and reject claims. Only admins can change claim status. |
| R06 Manage item status | `admin-claims`, `search-items` | `claims`, `items`, `search` | Approving a claim sets its item to Claimed. Exclude claimed items from public search. |
