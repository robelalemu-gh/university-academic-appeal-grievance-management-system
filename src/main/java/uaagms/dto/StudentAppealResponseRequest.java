
package uaagms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentAppealResponseRequest {

  @NotBlank(message = "Your response cannot be empty")
  @Size(min = 10, max = 5000, message = "Your response must contain 10 to 5000 characters")
  private String message;

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }
}
