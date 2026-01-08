package movie_review.movie_review.repository;

import movie_review.movie_review.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// <엔티티 클래스, PK의 타입>을 상속받으면 기본적인 SQL 기능이 완성됩니다.
public interface MovieRepository extends JpaRepository<Movie, Long> {
    Optional<Movie> findByTitle(String title); // 제목으로 영화 찾기 추가
}
