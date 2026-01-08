package movie_review.movie_review.controller;

import lombok.RequiredArgsConstructor;
import movie_review.movie_review.entity.Review;
import movie_review.movie_review.service.ReviewService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // 리뷰 작성: POST http://localhost:8080/api/reviews
    @PostMapping
    public Review createReview(
            @AuthenticationPrincipal OAuth2User principal, // 로그인한 사용자 정보 가져오기
            @RequestBody Map<String, Object> requestData) {

        String email = principal.getAttribute("email"); // 로그인된 이메일 추출
        Long movieId = Long.parseLong(requestData.get("movieId").toString());
        String content = requestData.get("content").toString();
        Double score = Double.parseDouble(requestData.get("score").toString());

        return reviewService.addReview(email, movieId, content, score);
    }
}