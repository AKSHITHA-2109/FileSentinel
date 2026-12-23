
package com.filesentinel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String showLoginPage(
            Model model,
            @org.springframework.web.bind.annotation.RequestParam(
                value = "error", required = false) String error) {

        if (error != null) {
            model.addAttribute("error", "Invalid email or password!");
        }

        return "login";
    }
}
