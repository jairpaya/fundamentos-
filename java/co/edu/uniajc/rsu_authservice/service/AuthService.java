package co.edu.uniajc.rsu_authservice.service;

import co.edu.uniajc.rsu_authservice.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password))
                .map(user -> "Bienvenido " + user.getName() + " - Rol: " + user.getRole())
                .orElse("Usuario o contraseña incorrectos");
    }
}