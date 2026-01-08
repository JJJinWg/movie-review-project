package movie_review.movie_review.controller;

import lombok.RequiredArgsConstructor;
import movie_review.movie_review.entity.Movie;
import movie_review.movie_review.service.MovieService;
import movie_review.movie_review.service.TmdbService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;
    private final TmdbService tmdbService;

    // 1. 메인 페이지 (로그인 성공 후 리다이렉트 되는 곳)
    // 주소: http://localhost:8080/
    @GetMapping("/")
    public String home() {
        return "로그인에 성공했습니다! 영화 목록은 /api/movies 에서 확인할 수 있습니다.";
    }

    // 2. 영화 전체 목록 조회
    // 주소: http://localhost:8080/api/movies
    @GetMapping("/api/movies")
    public List<Movie> getMovies() {
        return movieService.getAllMovies();
    }

    // 3. 영화 상세 조회
    @GetMapping("/api/movies/{id}")
    public Movie getMovie(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    // 4. 영화 데이터 등록
    @PostMapping("/api/movies")
    public Movie createMovie(@RequestBody Movie movie) {
        return movieService.saveMovie(movie);
    }

    // 5. 영화 정보 수정
    @PutMapping("/api/movies/{id}")
    public Movie updateMovie(@PathVariable Long id, @RequestBody Movie movieDetails) {
        return movieService.updateMovie(id, movieDetails);
    }

    // 6. 영화 삭제
    @DeleteMapping("/api/movies/{id}")
    public String deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return "영화가 성공적으로 삭제되었습니다. id: " + id;
    }

    // 7. TMDB 데이터 가져오기
    // 주소: http://localhost:8080/api/movies/fetch
    @GetMapping("/api/movies/fetch")
    public String fetchMovies() {
        tmdbService.fetchAndSaveMovies();
        return "성공적으로 영화 데이터를 가져와 저장했습니다!";
    }
}