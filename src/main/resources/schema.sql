CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_Name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    
    role ENUM('JOB_SEEKER','RECRUITER','ADMIN') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS jobs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    company VARCHAR(255) NOT NULL,
    location VARCHAR(255),
    salary DECIMAL(10,2),
    employment_type ENUM('FULL_TIME','PART_TIME','INTERNSHIP','CONTRACT'),
    description TEXT,
    skills TEXT,
    experience INT,
    posted_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    recruiter_id BIGINT NOT NULL,
    CONSTRAINT fk_job_recruiter
        FOREIGN KEY (recruiter_id)
        REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS applications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    applied_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('APPLIED','SHORTLISTED','INTERVIEW','SELECTED','REJECTED')
           DEFAULT 'APPLIED',
    user_id BIGINT NOT NULL,
    job_id BIGINT NOT NULL,
    CONSTRAINT fk_application_user
        FOREIGN KEY (user_id)
        REFERENCES users(id),
    CONSTRAINT fk_application_job
        FOREIGN KEY (job_id)
        REFERENCES jobs(id)
);