-- ============================================================
--  Student Registration Portal  -  Neon Cloud PostgreSQL
--  Run this ONCE in Neon SQL Editor before launching the app
--  Go to: https://console.neon.tech → your project → SQL Editor
-- ============================================================

-- Just create the table (Neon already gives you the "neondb" database)
CREATE TABLE students (
    id       SERIAL PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    email    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    branch   VARCHAR(50)  NOT NULL,
    semester INT          NOT NULL
);

-- Step 4 (optional): Insert a sample student for testing
INSERT INTO students (name, email, password, branch, semester)
VALUES ('Test Student', 'test@college.com', 'test123', 'CSE', 3);

-- Verify
SELECT * FROM students;
