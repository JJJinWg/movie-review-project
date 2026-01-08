package movie_review.movie_review.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email; // 사용자의 이메일 (계정 식별자)

    private String name;  // 사용자 이름

    private String provider;   // 소셜 제공자 (google, kakao, naver 등)
    private String providerId; // 소셜 서비스에서 주는 고유 번호

    @Enumerated(EnumType.STRING)
    private Role role; // 권한 (USER, ADMIN)

    public enum Role {
        USER, ADMIN
    }
}