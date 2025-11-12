package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.ReviewEntity;
import ass.webfruithsf302.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepo;

    @Override
    public List<ReviewEntity> getReviewsByProductId(Long productId) {
        return reviewRepo.findByProductIdOrderByCreatedAtDesc(productId);
    }

    @Override
    public void saveReview(ReviewEntity review) {
        reviewRepo.save(review);
    }

    @Override
    public Long countReviews(Long productId) {
        return reviewRepo.countByProductId(productId);
    }

    @Override
    public Double calculateAvgRating(Long productId) {
        List<ReviewEntity> reviews = reviewRepo.findByProductIdOrderByCreatedAtDesc(productId);
        if (reviews.isEmpty()) {
            return 0.0;
        }

        double total = 0;
        for (ReviewEntity r : reviews) {
            total += r.getRating();
        }
        return total / reviews.size();
    }
}