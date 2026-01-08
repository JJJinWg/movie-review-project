package movie_review.movie_review.config;

import lombok.RequiredArgsConstructor;
import movie_review.movie_review.service.CustomOAuth2UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor // CustomOAuth2UserService 주입을 위해 필요합니다.
public class SecurityConfig {

    private final CustomOAuth2UserService customOAuth2UserService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. CSRF 보안 해제 (테스트 및 API 서버 개발 단계에서는 보통 꺼둡니다)
                .csrf(csrf -> csrf.disable())

                // 2. 경로별 권한 설정
                .authorizeHttpRequests(auth -> auth
                        // "/" (메인), "/api/movies/**" (영화 목록 및 TMDB 호출) 등은 로그인 없이 허용
                        .requestMatchers("/", "/api/movies/**", "/login/**", "/oauth2/**").permitAll()
                        // 그 외 모든 요청(예: 리뷰 작성 등)은 반드시 로그인을 해야 함
                        .anyRequest().authenticated()
                )

                // 3. OAuth2 로그인 설정
                .oauth2Login(oauth2 -> oauth2
                        .userInfoEndpoint(userInfo -> userInfo
                                .userService(customOAuth2UserService) // 우리가 만든 소셜 로그인 처리 서비스 연결
                        )
                        .defaultSuccessUrl("/") // 로그인 성공 시 이동할 기본 주소
                )

                // 4. 로그아웃 설정
                .logout(logout -> logout
                        .logoutSuccessUrl("/") // 로그아웃 성공 시 메인 페이지로 이동
                );

        return http.build();
    }
}