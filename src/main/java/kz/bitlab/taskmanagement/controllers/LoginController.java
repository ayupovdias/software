package kz.bitlab.taskmanagement.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController{

    @GetMapping("/login")
    @PreAuthorize("isAnonymous()")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/")
    @PreAuthorize("isAuthenticated()")
    public String homePage() {
        return "redirect:/web/tasks";
    }
}