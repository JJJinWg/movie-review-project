package movie_review.movie_review.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;      // 영화 제목

    @Column(length = 1000)    // 줄거리가 길 수 있으므로 길이 제한 확장
    private String overview;   // 영화 줄거리

    private Double rating;     // 평점

    // 영화(1) : 리뷰(N) 관계 설정
    // mappedBy = "movie": Review 엔티티에 있는 'movie' 필드에 의해 매핑됨을 의미
    // cascade = CascadeType.ALL: 영화가 삭제되면 해당 영화의 리뷰들도 함께 삭제됨
    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    @JsonIgnore // 순환 참조(영화->리뷰->영화...) 방지를 위해 리뷰 목록은 JSON 결과에서 제외
    @Builder.Default // Builder 사용 시 초기화된 필드를 유지하기 위해 필요
    private List<Review> reviews = new ArrayList<>();
}