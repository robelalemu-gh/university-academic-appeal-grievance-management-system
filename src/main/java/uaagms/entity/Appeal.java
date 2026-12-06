
package uaagms.entity;

import uaagms.enums.AppealStatus;
import uaagms.enums.AppealType;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "appeals")
public class Appeal {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, updatable = false)
  private String referenceNumber;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "student_id", nullable = false)
  private User student;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private AppealType appealType;

  @Column(nullable = false, length = 150)
  private String courseName;

  @Column(nullable = false, length = 30)
  private String courseCode;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String explanation;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private AppealStatus status;

  @Column(nullable = false, updatable = false)
  private LocalDateTime submittedAt;

  private LocalDateTime updatedAt;

  public Appeal() {
  }

  @PrePersist
  protected void onCreate() {
    referenceNumber = "UAAGMS-" +
        UUID.randomUUID().toString()
            .substring(0, 8).toUpperCase();

    submittedAt = LocalDateTime.now();
    updatedAt = submittedAt;
    status = AppealStatus.SUBMITTED;
  }

  @PreUpdate
  protected void onUpdate() {
    updatedAt = LocalDateTime.now();
  }

  public Long getId() {
    return id;
  }

  public String getReferenceNumber() {
    return referenceNumber;
  }

  public User getStudent() {
    return student;
  }

  public void setStudent(User student) {
    this.student = student;
  }

  public AppealType getAppealType() {
    return appealType;
  }

  public void setAppealType(AppealType appealType) {
    this.appealType = appealType;
  }

  public String getCourseName() {
    return courseName;
  }

  public void setCourseName(String courseName) {
    this.courseName = courseName;
  }

  public String getCourseCode() {
    return courseCode;
  }

  public void setCourseCode(String courseCode) {
    this.courseCode = courseCode;
  }

  public String getExplanation() {
    return explanation;
  }

  public void setExplanation(String explanation) {
    this.explanation = explanation;
  }

  public AppealStatus getStatus() {
    return status;
  }

  public void setStatus(AppealStatus status) {
    this.status = status;
  }

  public LocalDateTime getSubmittedAt() {
    return submittedAt;
  }

  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }
}
