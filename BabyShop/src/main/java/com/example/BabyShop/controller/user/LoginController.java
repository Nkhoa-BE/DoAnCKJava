package com.example.BabyShop.controller.user;

import com.example.BabyShop.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class LoginController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginController(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // Endpoint test tạm thời — xóa sau khi debug xong
    @GetMapping("/test-login")
    @ResponseBody
    public String testLogin(@RequestParam String email,
                            @RequestParam String pw) {
        var user = userRepository.findByEmail(email).orElse(null);
        if (user == null) return "KHÔNG TÌM THẤY USER: " + email;
        boolean match = passwordEncoder.matches(pw, user.getPassword());
        return "Email: " + email
                + " | Match: " + match
                + " | Enabled: " + user.getEnabled()
                + " | Role: " + user.getRole()
                + " | Hash: " + user.getPassword();
    }
    @GetMapping("/gen-password")
    @ResponseBody
    public String genPassword(@RequestParam String pw) {
        return passwordEncoder.encode(pw);
    }
}