
package uaagms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import uaagms.enums.GrievanceStatus;

public class GrievanceReviewRequest {

  @NotNull(message = "A decision is required")
  private GrievanceStatus decision;

  @NotBlank(message = "Reviewer comments are required")
  @Size(min = 10, max = 3000, message = "Comments must be between 10 and 3000 characters")
  private String comments;

  public GrievanceStatus getDecision() {
    return decision;
  }

  public void setDecision(GrievanceStatus decision) {
    this.decision = decision;
  }

  public String getComments() {
    return comments;
  }

  public void setComments(String comments) {
    this.comments = comments;
  }
}
