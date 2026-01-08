package movie_review.movie_review.service;

import lombok.RequiredArgsConstructor;
import movie_review.movie_review.entity.Movie;
import movie_review.movie_review.repository.MovieRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor // Repository를 자동으로 주입(DI)받기 위해 사용합니다.
@Transactional
public class MovieService {

    private final MovieRepository movieRepository;

    // 모든 영화 목록을 가져오는 로직
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // 영화 데이터를 저장하는 로직
    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }
    // 상세 조회: ID로 영화 찾기
    public Movie getMovieById(Long id) {
        // findById는 Optional을 반환하므로, 데이터가 없을 경우 에러를 던지도록 설정합니다.
        return movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("해당 영화를 찾을 수 없습니다. id: " + id));
    }

    // 삭제: ID로 영화 지우기
    public void deleteMovie(Long id) {
        // 먼저 해당 영화가 있는지 확인 후 삭제합니다.
        Movie movie = getMovieById(id);
        movieRepository.delete(movie);
    }

    public Movie updateMovie(Long id, Movie movieDetails) {
        // 1. 수정할 영화가 있는지 확인
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("해당 영화를 찾을 수 없습니다. id: " + id));

        // 2. 전달받은 새로운 데이터로 정보 업데이트
        movie.setTitle(movieDetails.getTitle());
        movie.setOverview(movieDetails.getOverview());
        movie.setRating(movieDetails.getRating());

        // @Transactional 덕분에 따로 save()를 호출하지 않아도
        // 메서드가 끝날 때 DB에 자동으로 반영됩니다 (이것이 더티 체킹!).
        return movie;
    }
}