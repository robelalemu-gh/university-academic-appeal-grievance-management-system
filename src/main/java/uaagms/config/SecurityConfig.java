
package uaagms.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            RoleBasedLoginSuccessHandler successHandler)
            throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        // ==============================
                        // PUBLIC PAGES AND RESOURCES
                        // ==============================
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/api/auth/register")
                        .permitAll()

                        // ==============================
                        // STUDENT PAGES
                        // ==============================
                        .requestMatchers(
                                "/dashboard.html",
                                "/submit-appeal.html",
                                "/student/**")
                        .hasRole("STUDENT")

                        // ==============================
                        // REVIEWER PAGES
                        // ==============================
                        .requestMatchers(
                                "/reviewer/**")
                        .hasRole("REVIEWER")

                        // ==============================
                        // ADMIN PAGES
                        // ==============================
                        .requestMatchers(
                                "/admin/**")
                        .hasRole("ADMIN")

                        // ==============================
                        // STUDENT PROFILE API
                        // ==============================
                        .requestMatchers(
                                "/api/student/**")
                        .hasRole("STUDENT")

                        // ==============================
                        // STUDENT APPEAL SUBMISSION
                        // ==============================
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/appeals")
                        .hasRole("STUDENT")

                        // ==============================
                        // STUDENT APPEAL LIST
                        // ==============================
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/appeals/mine")
                        .hasRole("STUDENT")

                        // ==============================
                        // ALL OTHER STUDENT APPEAL APIs
                        // ==============================
                        .requestMatchers(
                                "/api/appeals/**")
                        .hasRole("STUDENT")

                        // ==============================
                        // STUDENT GRIEVANCE APIs
                        // ==============================
                        .requestMatchers(
                                "/api/grievances/**")
                        .hasRole("STUDENT")

                        // ==============================
                        // REVIEWER APIs
                        // ==============================
                        .requestMatchers(
                                "/api/reviewer/**")
                        .hasRole("REVIEWER")

                        // ==============================
                        // ADMIN APIs
                        // ==============================
                        .requestMatchers(
                                "/api/admin/**")
                        .hasRole("ADMIN")

                        // ==============================
                        // ALL OTHER REQUESTS
                        // ==============================
                        .anyRequest().authenticated())

                // CSRF PROTECTION
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers(
                                "/api/auth/register"))

                // LOGIN CONFIGURATION
                .formLogin(form -> form
                        .usernameParameter("email")
                        .successHandler(successHandler)
                        .permitAll())

                // LOGOUT CONFIGURATION
                .logout(logout -> logout
                        .logoutSuccessUrl("/"));

        return http.build();
    }
}
