
package uaagms.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "reviewer_assignments", uniqueConstraints = {
    @UniqueConstraint(name = "uk_appeal_reviewer", columnNames = { "appeal_id", "reviewer_id" })
})
public class ReviewerAssignment {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "appeal_id", nullable = false)
  private Appeal appeal;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "reviewer_id", nullable = false)
  private User reviewer;

  @Column(nullable = false, updatable = false)
  private LocalDateTime assignedAt;

  public ReviewerAssignment() {
  }

  @PrePersist
  protected void onCreate() {
    assignedAt = LocalDateTime.now();
  }

  public Long getId() {
    return id;
  }

  public Appeal getAppeal() {
    return appeal;
  }

  public void setAppeal(Appeal appeal) {
    this.appeal = appeal;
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
