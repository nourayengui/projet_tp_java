package com.maintenance.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

/**
 * Sécurité (Sirine Jaraya) : connexion par email + mot de passe, accès aux écrans et à l'API selon le rôle.
 *   - RESPONSABLE : tout
 *   - TECHNICIEN  : ses interventions
 *   - DEMANDEUR   : ses demandes
 * Un utilisateur qui ouvre un écran interdit reçoit une erreur 403 (scénario 1 : Rania).
 */
@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // pages réservées au responsable
                .requestMatchers("/planification.html", "/affectation.html", "/equipements.html",
                                 "/equipements.js", "/equipements.css").hasRole("RESPONSABLE")
                .requestMatchers("/api/planification/**").hasRole("RESPONSABLE")
                // lecture des équipements : tout le monde (formulaire de demande) ; écriture : responsable
                .requestMatchers(HttpMethod.GET, "/api/equipements/**").authenticated()
                .requestMatchers("/api/equipements/**").hasRole("RESPONSABLE")
                // gestion des comptes : responsable
                .requestMatchers(HttpMethod.GET, "/api/utilisateur/**").hasAnyRole("RESPONSABLE", "TECHNICIEN")
                .requestMatchers("/api/utilisateur/**").hasRole("RESPONSABLE")
                // tout le reste : il faut être connecté
                .anyRequest().authenticated())
            .formLogin(form -> form
                .defaultSuccessUrl("/index.html", true)
                .permitAll())
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll())
            // l'API renvoie 401 (et non une redirection vers /login) si on n'est pas connecté
            .exceptionHandling(ex -> ex.defaultAuthenticationEntryPointFor(
                new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED),
                PathPatternRequestMatcher.withDefaults().matcher("/api/**")))
            // les appels fetch() du front envoient du JSON sans jeton CSRF
            .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**", "/logout"));
        return http.build();
    }
}
