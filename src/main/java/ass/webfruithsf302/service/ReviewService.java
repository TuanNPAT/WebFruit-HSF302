package ass.webfruithsf302.service;

import ass.webfruithsf302.entity.ReviewEntity;
import org.springframework.stereotype.Service;

@Service
public interface ReviewService {
    public void addReview(ReviewEntity reviewEntity);
}
