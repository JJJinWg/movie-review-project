package movie_review.movie_review.service;

import lombok.RequiredArgsConstructor;
import movie_review.movie_review.dto.TmdbMovieResponse;
import movie_review.movie_review.entity.Movie;
import movie_review.movie_review.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Value; // 추가됨
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class TmdbService {

    private final MovieRepository movieRepository;

    // 1. @Value를 사용하여 application-secret.properties의 키 값을 가져옵니다.
    // final을 붙이면 안 됩니다. (스프링이 실행 시점에 값을 넣어줘야 하기 때문)
    @Value("${tmdb.api.key}")
    private String apiKey;

    // WebClient는 그대로 유지합니다.
    private final WebClient webClient = WebClient.builder().baseUrl("https://api.themoviedb.org/3").build();

    public void fetchAndSaveMovies() {
        // 2. 외부 API 호출 (인기 영화 목록)
        TmdbMovieResponse response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/movie/popular")
                        .queryParam("api_key", apiKey) // 위에서 주입받은 apiKey 사용
                        .queryParam("language", "ko-KR")
                        .build())
                .retrieve()
                .bodyToMono(TmdbMovieResponse.class)
                .block();

        // 3. 받은 데이터를 우리 DB에 저장
        if (response != null && response.getResults() != null) {
            for (TmdbMovieResponse.TmdbMovieDto dto : response.getResults()) {
                if (movieRepository.findByTitle(dto.getTitle()).isEmpty()) {
                    Movie movie = Movie.builder()
                            .title(dto.getTitle())
                            .overview(dto.getOverview())
                            .rating(dto.getVote_average())
                            .build();
                    movieRepository.save(movie);
                }
            }
        }
    }
}