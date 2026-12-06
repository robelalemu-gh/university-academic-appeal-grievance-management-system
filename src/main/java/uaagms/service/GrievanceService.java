
package uaagms.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import uaagms.dto.GrievanceListResponse;
import uaagms.dto.GrievanceSubmissionRequest;
import uaagms.entity.Grievance;
import uaagms.entity.User;
import uaagms.enums.GrievanceStatus;
import uaagms.enums.Role;
import uaagms.repository.GrievanceRepository;
import uaagms.repository.UserRepository;

@Service
public class GrievanceService {

  private final GrievanceRepository grievanceRepository;
  private final UserRepository userRepository;

  public GrievanceService(
      GrievanceRepository grievanceRepository,
      UserRepository userRepository) {

    this.grievanceRepository = grievanceRepository;
    this.userRepository = userRepository;
  }

  // Submit a new grievance
  @Transactional
  public Grievance submitGrievance(
      GrievanceSubmissionRequest request,
      String studentEmail) {

    User student = getStudent(studentEmail);

    Grievance grievance = new Grievance();

    grievance.setStudent(student);
    grievance.setGrievanceType(request.getGrievanceType());
    grievance.setSubject(request.getSubject().trim());
    grievance.setDescription(request.getDescription().trim());

    grievance.setRelatedPerson(
        request.getRelatedPerson() == null
            || request.getRelatedPerson().isBlank()
                ? null
                : request.getRelatedPerson().trim());

    grievance.setDepartment(
        request.getDepartment() == null
            || request.getDepartment().isBlank()
                ? null
                : request.getDepartment().trim());

    grievance.setStatus(GrievanceStatus.SUBMITTED);

    return grievanceRepository.save(grievance);
  }

  // Get all grievances belonging to the logged-in student
  @Transactional(readOnly = true)
  public List<GrievanceListResponse> getMyGrievances(
      String studentEmail) {

    User student = getStudent(studentEmail);

    return grievanceRepository
        .findByStudent_IdOrderBySubmittedAtDesc(student.getId())
        .stream()
        .map(GrievanceListResponse::from)
        .toList();
  }

  // Find and validate the current student
  private User getStudent(String email) {

    User student = userRepository.findByEmail(
        email.trim().toLowerCase()).orElseThrow(
            () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Student account not found"));

    if (student.getRole() != Role.STUDENT
        || !student.isEnabled()) {

      throw new ResponseStatusException(
          HttpStatus.FORBIDDEN,
          "An active student account is required");
    }

    return student;
  }
}
