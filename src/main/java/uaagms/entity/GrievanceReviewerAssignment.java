
package uaagms.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "grievance_reviewer_assignments", uniqueConstraints = {
    @UniqueConstraint(name = "uk_grievance_reviewer_assignment", columnNames = { "grievance_id", "reviewer_id" })
})
public class GrievanceReviewerAssignment {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "grievance_id", nullable = false)
  private Grievance grievance;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "reviewer_id", nullable = false)
  private User reviewer;

  @Column(nullable = false, updatable = false)
  private LocalDateTime assignedAt;

  @PrePersist
  protected void onCreate() {
    assignedAt = LocalDateTime.now();
  }

  public Long getId() {
    return id;
  }

  public Grievance getGrievance() {
    return grievance;
  }

  public void setGrievance(Grievance grievance) {
    this.grievance = grievance;
  }

  public User getReviewer() {
    return reviewer;
  }

  public void setReviewer(User reviewer) {
    this.reviewer = reviewer;
  }

  public LocalDateTime getAssignedAt() {
    return assignedAt;
  }
}
