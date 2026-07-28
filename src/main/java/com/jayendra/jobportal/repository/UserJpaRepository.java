package com.jayendra.jobportal.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jayendra.jobportal.model.User;
public interface UserJpaRepository extends  JpaRepository<User, Long> {
  
}
