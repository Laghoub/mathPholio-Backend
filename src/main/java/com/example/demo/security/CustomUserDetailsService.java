package com.example.demo.security;
import com.example.demo.entite.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String matricule) throws UsernameNotFoundException {
        // On cherche l'utilisateur dans TA base PostgreSQL par son matricule
        User user = userRepository.findByMatricule(matricule)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur avec le matricule " + matricule + " non trouvé"));

        // On retourne un objet UserDetails que Spring Security comprend
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getMatricule())
                .password(user.getPassword()) // Le mot de passe haché (BCrypt)
                .roles(user.getRole().name()) // Son rôle (ADMIN, PROF, etc.)
                .build();
    }
}