package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.ReviewEntity;
import ass.webfruithsf302.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewServiceImpl implements ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;


    @Override
    public void addReview(ReviewEntity reviewEntity) {
        reviewRepository.save(reviewEntity);
    }
}
