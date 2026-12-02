package com.maintenance.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.maintenance.dao.UtilisateurDAO;

/**
 * Authentification (Sirine Jaraya) : Spring Security appelle loadUserByUsername() au moment du login
 * (l'identifiant est l'email), puis compare le mot de passe avec le hash BCrypt.
 */
@Service
public class AuthService implements UserDetailsService {

    private final UtilisateurDAO utilisateurDAO;

    public AuthService(UtilisateurDAO utilisateurDAO) {
        this.utilisateurDAO = utilisateurDAO;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return utilisateurDAO.findByEmail(email.trim().toLowerCase())
                .orElseThrow(() -> new UsernameNotFoundException("Email ou mot de passe incorrect."));
    }
}
