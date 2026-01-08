package movie_review.movie_review.repository;

import movie_review.movie_review.entity.Review; // 대상이 Review입니다!
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// <Review, Long>으로 설정해야 'review' 테이블을 관리하게 됩니다.
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // 특정 영화(movieId)에 달린 리뷰들만 쏙쏙 뽑아오기 위한 쿼리 메서드
    List<Review> findByMovieId(Long movieId);
}