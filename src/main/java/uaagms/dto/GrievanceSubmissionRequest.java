
package uaagms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import uaagms.enums.GrievanceType;

public class GrievanceSubmissionRequest {

  @NotNull(message = "Grievance type is required")
  private GrievanceType grievanceType;

  @NotBlank(message = "Subject is required")
  @Size(min = 5, max = 150, message = "Subject must contain between 5 and 150 characters")
  private String subject;

  @NotBlank(message = "Description is required")
  @Size(min = 20, max = 5000, message = "Description must contain between 20 and 5000 characters")
  private String description;

  @Size(max = 150, message = "Related person's name cannot exceed 150 characters")
  private String relatedPerson;

  @Size(max = 150, message = "Department cannot exceed 150 characters")
  private String department;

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
}
