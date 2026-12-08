USE academic_erp;

ALTER TABLE departments ADD CONSTRAINT uk_department_name UNIQUE (name);

ALTER TABLE employees
    ADD CONSTRAINT uk_employee_email UNIQUE (email),
    ADD CONSTRAINT fk_employee_department FOREIGN KEY (department) REFERENCES departments (department_id);

ALTER TABLE courses
    ADD CONSTRAINT uk_course_code UNIQUE (course_code),
    ADD CONSTRAINT ck_course_credits  CHECK (credits BETWEEN 1 AND 6),
    ADD CONSTRAINT ck_course_capacity CHECK (capacity BETWEEN 1 AND 500);

ALTER TABLE specialisation ADD CONSTRAINT uk_specialisation_code UNIQUE (code);

ALTER TABLE specialisation_course
    ADD CONSTRAINT uk_specialisation_course UNIQUE (specialisation_id, course_id),
    ADD CONSTRAINT fk_sc_specialisation FOREIGN KEY (specialisation_id) REFERENCES specialisation (specialisation_id),
    ADD CONSTRAINT fk_sc_course FOREIGN KEY (course_id) REFERENCES courses (course_id);

ALTER TABLE course_prerequisite
    ADD CONSTRAINT uk_course_prerequisite UNIQUE (course_id, prerequisite),
    ADD CONSTRAINT ck_not_own_prerequisite CHECK (course_id <> prerequisite),
    ADD CONSTRAINT fk_cp_course FOREIGN KEY (course_id) REFERENCES courses (course_id),
    ADD CONSTRAINT fk_cp_prerequisite FOREIGN KEY (prerequisite) REFERENCES courses (course_id);

-- One room can hold only one class in one time slot.
ALTER TABLE course_schedule
    ADD CONSTRAINT uk_room_slot UNIQUE (day, time, room, building),
    ADD CONSTRAINT fk_cs_course FOREIGN KEY (course_id) REFERENCES courses (course_id);
