package com.jayendra.jobportal.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jayendra.jobportal.model.Application;
public interface  ApplicationRepository extends JpaRepository<Application,Long> {
  
}
