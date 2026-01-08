package movie_review.movie_review.dto;

import lombok.Data;
import java.util.List;

@Data
public class TmdbMovieResponse {
    private List<TmdbMovieDto> results; // TMDB는 'results'라는 리스트 안에 영화를 담아줍니다.

    @Data
    public static class TmdbMovieDto {
        private Long id;            // TMDB의 고유 ID
        private String title;       // 영화 제목
        private String overview;    // 줄거리
        private Double vote_average; // 평점 (TMDB 필드명 그대로 작성)
    }
}