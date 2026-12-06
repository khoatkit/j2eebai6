package hutech.j2ee.bai6.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig)
            throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
                // Tai nguyen tinh va trang loi / dang nhap
                .requestMatchers("/css/**", "/js/**", "/images/**", "/403").permitAll()
                // Xem danh sach san pham: ca USER va ADMIN deu xem duoc
                .requestMatchers(HttpMethod.GET, "/products").hasAnyRole("USER", "ADMIN")
                // Them, sua, xoa san pham: chi ADMIN duoc phep (kiem soat chat o Server)
                .requestMatchers("/products/add", "/products/edit/**", "/products/delete/**").hasRole("ADMIN")
                .requestMatchers("/products/**").hasRole("ADMIN")
                // Dat hang: danh cho USER
                .requestMatchers("/order/**").hasRole("USER")
                // Cac request con lai bat buoc dang nhap
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .defaultSuccessUrl("/products", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            // Xu ly loi 403 Forbidden than thien
            .exceptionHandling(ex -> ex
                .accessDeniedPage("/403")
            );
        // Luu y: Khong tat CSRF (mac dinh bat) de bao ve cac form POST dung Session
        return http.build();
    }
}
