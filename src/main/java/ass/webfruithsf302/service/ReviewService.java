package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.ReviewEntity;
import java.util.List;

public interface ReviewService {

    List<ReviewEntity> getReviewsByProductId(Long productId);

    void saveReview(ReviewEntity review);

    Long countReviews(Long productId);

    Double calculateAvgRating(Long productId);
}