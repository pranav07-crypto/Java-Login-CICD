
package com.pranav.loginapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Controller
public class AuthController {

    private final Map<String, String> users = new ConcurrentHashMap<>();

    @GetMapping("/")
    public String home() {
        return "login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/forgot-password")
    public String forgotPassword() {
        return "forgot-password";
    }
    @GetMapping("/sample")
    public String sample() {
        return "sample";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        if (users.containsKey(username)) {
            model.addAttribute("message",
                    "Username already exists!");

            return "register";
        }

        users.put(username, password);

        model.addAttribute("message",
                "Registration successful! Please login.");

        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        if (password.equals(users.get(username))) {
            model.addAttribute("username", username);

            return "success";
        }

        model.addAttribute("message",
                "Invalid username or password!");

        return "login";
    }
}
