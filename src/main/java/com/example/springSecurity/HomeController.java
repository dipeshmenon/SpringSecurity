package com.example.springSecurity;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model, Authentication auth) {
        model.addAttribute("username", auth != null ? auth.getName() : null);
        return "home";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/access-denied")
    public String denied() {
        return "access-denied";
    }
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/profile")
    public String profile(Model model, Authentication auth) {
        if (auth != null) {
            model.addAttribute("username", auth.getName());
            model.addAttribute("roles", auth.getAuthorities().toString());
        }
        return "profile";
    }

    @GetMapping("/books/view")
    public String books(Model model) {
        List<Book> books = List.of(
                new Book(1L, "1984", "George Orwell", "12345", true),
                new Book(2L, "Brave New World", "Aldous Huxley", "54321", false)
        );
        model.addAttribute("books", books);
        return "books";
    }
}
