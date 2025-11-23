package com.example.hospede.config;

import com.example.hospede.service.AdminDetailsService;
import com.example.hospede.service.JpaUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final AdminDetailsService adminDetailsService;
    private final JpaUserDetailsService jpaUserDetailsService;

    public SecurityConfig(AdminDetailsService adminDetailsService, JpaUserDetailsService jpaUserDetailsService) {
        this.adminDetailsService = adminDetailsService;
        this.jpaUserDetailsService = jpaUserDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    @Order(1)
    public SecurityFilterChain adminSecurityFilterChain(HttpSecurity http ) throws Exception {
        http
                .securityMatcher("/admin/**", "/admin-login" )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login?type=admin")
                        .loginProcessingUrl("/admin-login")
                        .defaultSuccessUrl("/admin/dashboard", true)
                        .failureUrl("/login?type=admin&error=true")
                )
                .userDetailsService(adminDetailsService)
                .csrf(csrf -> csrf.disable())
                .logout(logout -> logout
                        .logoutUrl("/admin/logout")
                        .logoutSuccessUrl("/login")
                );

        return http.build( );
    }

    @Bean
    @Order(2)
    public SecurityFilterChain userSecurityFilterChain(HttpSecurity http ) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                new AntPathRequestMatcher("/css/**" ),
                                new AntPathRequestMatcher("/js/**"),
                                new AntPathRequestMatcher("/register"),
                                new AntPathRequestMatcher("/login")
                        ).permitAll()
                        // AQUI ESTÁ A CORREÇÃO: AGRUPANDO TODAS AS ROTAS DE USUÁRIO
                        .requestMatchers(
                                new AntPathRequestMatcher("/dashboard"),
                                new AntPathRequestMatcher("/minhas-reservas"),
                                new AntPathRequestMatcher("/hospede/**"),
                                new AntPathRequestMatcher("/hotel/**"),
                                new AntPathRequestMatcher("/reserva/**")
                        ).hasRole("USER")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/user-login")
                        .defaultSuccessUrl("/dashboard", true)
                        .failureUrl("/login?error=true")
                )
                .userDetailsService(jpaUserDetailsService)
                .csrf(csrf -> csrf.disable())
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build( );
    }
}
