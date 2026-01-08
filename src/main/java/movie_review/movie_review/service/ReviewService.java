package movie_review.movie_review.service;

import lombok.RequiredArgsConstructor;
import movie_review.movie_review.entity.Movie;
import movie_review.movie_review.entity.Review;
import movie_review.movie_review.entity.User;
import movie_review.movie_review.repository.MovieRepository;
import movie_review.movie_review.repository.ReviewRepository;
import movie_review.movie_review.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;

    @Transactional
    public Review addReview(String email, Long movieId, String content, Double score) {
        // 1. 작성자 찾기
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));

        // 2. 대상 영화 찾기
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("영화 정보를 찾을 수 없습니다."));

        // 3. 리뷰 생성 및 저장
        Review review = Review.builder()
                .content(content)
                .score(score)
                .user(user)   // 연관관계 매핑 (FK 설정)
                .movie(movie) // 연관관계 매핑 (FK 설정)
                .build();

        return reviewRepository.save(review);
    }
}