package com.example.demojava.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // Ajouté pour @PreAuthorize dans les services
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        // Créer l'utilisateur ADMIN
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("ADMIN")
                .build();

        // Créer l'utilisateur EMPLOYE
        UserDetails employe = User.builder()
                .username("employe")
                .password(passwordEncoder.encode("employe123"))
                .roles("EMPLOYE")
                .build();

        return new InMemoryUserDetailsManager(admin, employe);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Autoriser l'accès aux ressources statiques et à la page de login
                .requestMatchers("/login", "/h2-console/**", "/css/**", "/js/**", "/images/**").permitAll()
                
                // ========== EMPLOYES ==========
                // Consultation : EMPLOYE + ADMIN
                .requestMatchers("/employes", "/employes/", "/employes/list", "/employes/view/**").hasAnyRole("EMPLOYE", "ADMIN")
                // Modification : ADMIN uniquement
                .requestMatchers("/employes/new", "/employes/add", "/employes/edit/**", 
                               "/employes/update/**", "/employes/delete/**").hasRole("ADMIN")
                
                // ========== DEPARTEMENTS ==========
                // Consultation : EMPLOYE + ADMIN
                .requestMatchers("/departements", "/departements/", "/departements/list", "/departements/view/**").hasAnyRole("EMPLOYE", "ADMIN")
                // Modification : ADMIN uniquement
                .requestMatchers("/departements/new", "/departements/add", "/departements/edit/**", 
                               "/departements/update/**", "/departements/delete/**").hasRole("ADMIN")
                
                // ========== ENTREPRISES ==========
                // Consultation : EMPLOYE + ADMIN
                .requestMatchers("/entreprises", "/entreprises/", "/entreprises/list", "/entreprises/view/**").hasAnyRole("EMPLOYE", "ADMIN")
                // Modification : ADMIN uniquement
                .requestMatchers("/entreprises/new", "/entreprises/add", "/entreprises/edit/**", 
                               "/entreprises/update/**", "/entreprises/delete/**").hasRole("ADMIN")
                
                // Toutes les autres requêtes nécessitent une authentification
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .permitAll()
                .defaultSuccessUrl("/employes/list", true) // Redirection après login
            )
            .logout(logout -> logout
                .permitAll()
                .logoutSuccessUrl("/login?logout")
            )
            // Désactiver CSRF pour H2 console
            .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
            // Permettre les frames pour H2 console
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }
}