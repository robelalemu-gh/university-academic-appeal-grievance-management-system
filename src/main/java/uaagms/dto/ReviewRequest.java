
package uaagms.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import uaagms.enums.AppealStatus;

public class ReviewRequest {

  @NotNull(message = "A decision is required")
  private AppealStatus decision;

  @Size(max = 3000, message = "Comments cannot exceed 3000 characters")
  private String comments;

  public AppealStatus getDecision() {
    return decision;
  }

  public void setDecision(AppealStatus decision) {
    this.decision = decision;
  }

  public String getComments() {
    return comments;
  }

  public void setComments(String comments) {
    this.comments = comments;
  }
}
