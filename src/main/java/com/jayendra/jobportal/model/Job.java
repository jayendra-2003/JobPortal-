package com.jayendra.jobportal.model;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="jobs")
public class Job {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String title;
  private String company;
  private String location;
  private Double salary;
  @Enumerated(EnumType.STRING)
  private EmploymentType employmentType;
  private String description;
  private String skills;
  private Integer experience;
  private LocalDateTime postedDate;

  @ManyToOne
@JoinColumn(name = "recruiter_id")
private User recruiter;

@OneToMany(mappedBy = "job")
private List<Application> applications;

  
}
