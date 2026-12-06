
package uaagms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class AssignmentRequest {

  @NotBlank(message = "Appeal reference number is required")
  private String referenceNumber;

  @NotBlank(message = "Reviewer email is required")
  @Email(message = "Enter a valid reviewer email")
  private String reviewerEmail;

  public String getReferenceNumber() {
    return referenceNumber;
  }

  public void setReferenceNumber(String referenceNumber) {
    this.referenceNumber = referenceNumber;
  }

  public String getReviewerEmail() {
    return reviewerEmail;
  }

  public void setReviewerEmail(String reviewerEmail) {
    this.reviewerEmail = reviewerEmail;
  }
}
