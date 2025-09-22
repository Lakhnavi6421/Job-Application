package com.pankaj.firstjobapp.review;

import java.util.List;

public interface ReviewService {

    List<Review> getAllReviews(Long companyId);

    boolean createReview(Long companyId, Review review);

    boolean updateReview(Long companyId, Long reviewId, Review updateReview);

    boolean deleteReview(Long companyId, Long reviewId);

    Review getReviewById(Long companyId, Long reviewId);
}
