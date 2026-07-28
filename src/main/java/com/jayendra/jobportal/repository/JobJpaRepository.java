package com.jayendra.jobportal.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jayendra.jobportal.model.Job;
public interface JobJpaRepository extends JpaRepository<Job,Long> {
  
}
