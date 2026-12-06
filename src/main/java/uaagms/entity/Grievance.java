
package uaagms.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;

import uaagms.enums.GrievanceStatus;
import uaagms.enums.GrievanceType;

@Entity
@Table(name = "grievances", uniqueConstraints = {
    @UniqueConstraint(name = "uk_grievance_reference", columnNames = "reference_number")
})
public class Grievance {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "reference_number", nullable = false, unique = true, length = 30)
  private String referenceNumber;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "student_id", nullable = false)
  private User student;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 50)
  private GrievanceType grievanceType;

  @Column(nullable = false, length = 150)
  private String subject;

  @Column(nullable = false, length = 5000)
  private String description;

  @Column(length = 150)
  private String relatedPerson;

  @Column(length = 150)
  private String department;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 30)
  private GrievanceStatus status;

  @Column(nullable = false, updatable = false)
  private LocalDateTime submittedAt;

  private LocalDateTime updatedAt;

  @PrePersist
  protected void onCreate() {
    this.referenceNumber = "GRV-" + UUID.randomUUID()
        .toString()
        .substring(0, 12)
        .toUpperCase();

    this.status = GrievanceStatus.SUBMITTED;
    this.submittedAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
  }

  @PreUpdate
  protected void onUpdate() {
    this.updatedAt = LocalDateTime.now();
  }

  // Getters and Setters

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getReferenceNumber() {
    return referenceNumber;
  }

  public void setReferenceNumber(String referenceNumber) {
    this.referenceNumber = referenceNumber;
  }

  public User getStudent() {
    return student;
  }

  public void setStudent(User student) {
    this.student = student;
  }

  public GrievanceType getGrievanceType() {
    return grievanceType;
  }

  public void setGrievanceType(GrievanceType grievanceType) {
    this.grievanceType = grievanceType;
  }

  public String getSubject() {
    return subject;
  }

  public void setSubject(String subject) {
    this.subject = subject;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getRelatedPerson() {
    return relatedPerson;
  }

  public void setRelatedPerson(String relatedPerson) {
    this.relatedPerson = relatedPerson;
  }

  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }

  public GrievanceStatus getStatus() {
    return status;
  }

  public void setStatus(GrievanceStatus status) {
    this.status = status;
  }

  public LocalDateTime getSubmittedAt() {
    return submittedAt;
  }

  public void setSubmittedAt(LocalDateTime submittedAt) {
    this.submittedAt = submittedAt;
  }

  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }
}
