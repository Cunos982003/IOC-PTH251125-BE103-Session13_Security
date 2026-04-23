package re.edu.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.dto.LoginRequest;
import re.edu.dto.RegisterRequest;
import re.edu.model.User;
import re.edu.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @GetMapping("/test")
    public String test() {
        return "Public API - OK";
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegisterRequest dto) {
        User saved = authService.register(dto);
        return ResponseEntity.ok(saved);
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest dto, HttpSession session) {
        try {
            User user = authService.login(dto);
            session.setAttribute("loggedInUser", user.getUsername());

            return ResponseEntity.ok(user);

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("username or password incorrect");
        }
    }
}
