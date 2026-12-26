-- GITRDY Lost & Found. Run once against an empty PostgreSQL database.
BEGIN;

CREATE TABLE users (
    user_id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username varchar(50) NOT NULL UNIQUE,
    email varchar(100) NOT NULL UNIQUE,
    password_hash text NOT NULL,
    role text NOT NULL DEFAULT 'user' CHECK (role IN ('user', 'admin')),
    created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE item_reports (
    report_id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id bigint NOT NULL REFERENCES users,
    report_type text NOT NULL CHECK (report_type IN ('lost', 'found')),
    item_name varchar(100),
    description text,
    category varchar(50),
    created_at timestamptz NOT NULL DEFAULT now(),
    UNIQUE (report_id, report_type),
    CHECK (report_type <> 'lost' OR nullif(trim(item_name), '') IS NOT NULL),
    CHECK (report_type <> 'found' OR nullif(trim(description), '') IS NOT NULL)
);

CREATE TABLE lost_items_reports (
    report_id bigint PRIMARY KEY,
    report_type text GENERATED ALWAYS AS ('lost'::text) STORED,
    location_lost varchar(255) NOT NULL CHECK (trim(location_lost) <> ''),
    date_lost date CHECK (date_lost <= CURRENT_DATE),
    FOREIGN KEY (report_id, report_type) REFERENCES item_reports (report_id, report_type)
);

CREATE TABLE found_items_reports (
    report_id bigint PRIMARY KEY,
    report_type text GENERATED ALWAYS AS ('found'::text) STORED,
    location_found varchar(255) NOT NULL CHECK (trim(location_found) <> ''),
    date_found date CHECK (date_found <= CURRENT_DATE),
    status text NOT NULL DEFAULT 'unclaimed' CHECK (status IN ('unclaimed', 'claimed')),
    FOREIGN KEY (report_id, report_type) REFERENCES item_reports (report_id, report_type)
);

CREATE TABLE claims (
    claim_id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    report_id bigint NOT NULL REFERENCES found_items_reports,
    user_id bigint NOT NULL REFERENCES users,
    claim_status text NOT NULL DEFAULT 'pending'
        CHECK (claim_status IN ('pending', 'approved', 'rejected')),
    created_at timestamptz NOT NULL DEFAULT now(),
    UNIQUE (user_id, report_id)
);

CREATE UNIQUE INDEX one_approval_per_item ON claims (report_id)
    WHERE claim_status = 'approved';

COMMIT;
