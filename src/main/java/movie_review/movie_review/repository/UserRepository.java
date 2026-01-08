package movie_review.movie_review.repository;

import movie_review.movie_review.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository를 상속받아 기본적인 CRUD를 자동 생성합니다.
public interface UserRepository extends JpaRepository<User, Long> {

    // 이메일로 기존 가입 여부를 확인하기 위해 추가하는 쿼리 메서드입니다.
    Optional<User> findByEmail(String email);
}