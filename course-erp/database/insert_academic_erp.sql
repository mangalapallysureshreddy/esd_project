-- Synthetic data. The application reads it. It does not edit these records.
USE academic_erp;

INSERT INTO departments (department_id, name, capacity) VALUES
    (1, 'Admin', 10), (2, 'Accounts', 10), (3, 'Outreach', 5);

-- IMPORTANT: replace the first two email values with your own two Google accounts.
INSERT INTO employees (first_name, last_name, email, title, photograph_path, department) VALUES
    ('Asha',  'Rao',   'suresh18074@gmail.com', 'Admin Officer', NULL, 1),
    ('Vikram','Shah',  'tnaninikhil01@gmail.com',  'Accountant',    NULL, 2),
    ('Meera', 'Nair',  'raghuiloveu01@gmail.com',       'Coordinator',   NULL, 3);

INSERT INTO specialisation (specialisation_id, code, name, description, year, credits_required) VALUES
    (1, 'TS',   'Theory & Systems',             'Algorithms and systems',  2026, 20),
    (2, 'DS',   'Data Science',                 'Statistics and data',     2026, 20),
    (3, 'AIML', 'Artificial Intelligence & ML', 'Learning methods',        2026, 20);

INSERT INTO courses (course_id, course_code, name, description, year, term, faculty, credits, capacity) VALUES
    (1, 'CSE101', 'Programming Fundamentals',    'Basic programming',    2026, 'Term 1', 'Dr. Iyer',  4, 120),
    (2, 'CSE201', 'Data Structures',             'Core data structures', 2026, 'Term 2', 'Dr. Menon', 4, 100),
    (3, 'CSE301', 'Operating Systems',           'Processes and memory', 2026, 'Term 1', 'Dr. Gupta', 4, 90),
    (4, 'DS201',  'Statistics for Data Science', 'Probability basics',   2026, 'Term 2', 'Dr. Das',   4, 80),
    (5, 'AI301',  'Machine Learning',            'Supervised learning',  2026, 'Term 1', 'Dr. Kumar', 4, 100);

INSERT INTO specialisation_course (specialisation_id, course_id) VALUES
    (1, 1), (1, 2), (1, 3), (2, 4), (3, 5);

INSERT INTO course_prerequisite (course_id, prerequisite, description) VALUES
    (2, 1, 'Needs programming'), (3, 2, 'Needs data structures'), (5, 4, 'Needs statistics');

INSERT INTO course_schedule (course_id, time, day, room, building) VALUES
    (1, '09:00-10:30', 'MONDAY',    'R101', 'ARYABHATTA'),
    (2, '11:00-12:30', 'TUESDAY',   'R102', 'ARYABHATTA'),
    (3, '14:00-15:30', 'WEDNESDAY', 'R201', 'RAMANUJAN'),
    (4, '09:00-10:30', 'THURSDAY',  'R202', 'RAMANUJAN'),
    (5, '11:00-12:30', 'FRIDAY',    'R101', 'ARYABHATTA');
