
package uaagms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import uaagms.enums.AppealType;

public class AppealSubmissionRequest {

  @NotNull(message = "Appeal type is required")
  private AppealType appealType;

  @NotBlank(message = "Course name is required")
  @Size(max = 150)
  private String courseName;

  @NotBlank(message = "Course code is required")
  @Size(max = 30)
  private String courseCode;

  @NotBlank(message = "Explanation is required")
  @Size(min = 20, max = 5000, message = "Explanation must be between 20 and 5000 characters")
  private String explanation;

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
}
