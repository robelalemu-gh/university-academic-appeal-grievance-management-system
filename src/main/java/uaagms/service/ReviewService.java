
package uaagms.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import uaagms.dto.ReviewRequest;
import uaagms.dto.ReviewerAppealResponse;
import uaagms.entity.Appeal;
import uaagms.entity.Review;
import uaagms.entity.User;
import uaagms.enums.AppealStatus;
import uaagms.enums.Role;
import uaagms.repository.AppealRepository;
import uaagms.repository.ReviewRepository;
import uaagms.repository.ReviewerAssignmentRepository;
import uaagms.repository.UserRepository;

@Service
public class ReviewService {

  private final UserRepository userRepository;
  private final AppealRepository appealRepository;
  private final ReviewerAssignmentRepository assignmentRepository;
  private final ReviewRepository reviewRepository;

  public ReviewService(
      UserRepository userRepository,
      AppealRepository appealRepository,
      ReviewerAssignmentRepository assignmentRepository,
      ReviewRepository reviewRepository) {

    this.userRepository = userRepository;
    this.appealRepository = appealRepository;
    this.assignmentRepository = assignmentRepository;
    this.reviewRepository = reviewRepository;
  }

  // Retrieve appeals assigned to the logged-in reviewer
  @Transactional(readOnly = true)
  public List<ReviewerAppealResponse> getAssignedAppeals(
      String reviewerEmail) {

    User reviewer = getReviewer(reviewerEmail);

    return assignmentRepository
        .findByReviewer_IdOrderByAssignedAtDesc(reviewer.getId())
        .stream()
        .map(assignment -> ReviewerAppealResponse.from(
            assignment.getAppeal()))
        .toList();
  }

  // Submit a review decision for an assigned appeal
  @Transactional
  public void submitDecision(
      Long appealId,
      ReviewRequest request,
      String reviewerEmail) {

    User reviewer = getReviewer(reviewerEmail);

    // Verify that the reviewer is assigned to this appeal
    if (!assignmentRepository.existsByAppeal_IdAndReviewer_Id(
        appealId, reviewer.getId())) {

      throw new ResponseStatusException(
          HttpStatus.FORBIDDEN,
          "You are not assigned to this appeal");
    }

    // Find the appeal
    Appeal appeal = appealRepository.findById(appealId)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Appeal not found"));

    // Only appeals under review can receive a decision
    if (appeal.getStatus() != AppealStatus.UNDER_REVIEW) {

      throw new ResponseStatusException(
          HttpStatus.CONFLICT,
          "This appeal is not currently under review");
    }

    // Accept only permitted reviewer decisions
    AppealStatus decision = request.getDecision();

    if (decision != AppealStatus.NEEDS_INFORMATION
        && decision != AppealStatus.APPROVED
        && decision != AppealStatus.REJECTED) {

      throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST,
          "Invalid review decision");
    }

    // Require an explanation for every decision
    if (request.getComments() == null
        || request.getComments().isBlank()) {

      throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST,
          "Review comments are required for every decision");
    }

    // Record the review action
    Review review = new Review();

    review.setAppeal(appeal);
    review.setReviewer(reviewer);
    review.setAction(decision.name());
    review.setComments(request.getComments().trim());

    reviewRepository.save(review);

    // Update the appeal status
    appeal.setStatus(decision);

    appealRepository.save(appeal);
  }

  // Verify reviewer identity, role, and account status
  private User getReviewer(String email) {

    User reviewer = userRepository.findByEmail(
        email.trim().toLowerCase())
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Reviewer account not found"));

    if (reviewer.getRole() != Role.REVIEWER
        || !reviewer.isEnabled()) {

      throw new ResponseStatusException(
          HttpStatus.FORBIDDEN,
          "An active reviewer account is required");
    }

    return reviewer;
  }
}
