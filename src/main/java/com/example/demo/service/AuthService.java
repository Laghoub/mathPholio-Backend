package com.example.demo.service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.entite.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public LoginResponse login(LoginRequest request) {
        // Cette ligne doit appeler le manager de Spring, pas une méthode locale
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getMatricule(), request.getPassword())
        );

        User user = userRepository.findByMatricule(request.getMatricule())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));


        String token = jwtService.generateToken(user);

        LoginResponse res = new LoginResponse();
        res.setToken(token);
        res.setNom(user.getNom());
        res.setPrenom(user.getPrenom());
        res.setMatricule(user.getMatricule());
        res.setRole(user.getRole().name());
        return res;
    }
}