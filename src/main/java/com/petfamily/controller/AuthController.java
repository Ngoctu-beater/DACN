package com.petfamily.controller;

import com.petfamily.models.Role;
import com.petfamily.models.User;
import com.petfamily.repository.RoleRepository;
import com.petfamily.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@Controller
@RequestMapping(value = "pets")
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private RoleRepository roleRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/auth")
    public String loginPage(Model model) {
        model.addAttribute("newUser", new User());
        return "pets/auth";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("newUser") User user) {
        if (userRepo.existsByUsername(user.getUsername())) {
            return "redirect:/pets/auth?registerError=username&form=register";
        }
        if (userRepo.existsByEmail(user.getEmail())) {
            return "redirect:/pets/auth?registerError=email&form=register";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Set<Role> roles = new HashSet<>();
        roles.add(roleRepo.findByName("ROLE_USER").orElseThrow());
        user.setRoles(roles);
        userRepo.save(user);

        return "redirect:/pets/auth?registerSuccess=true";
    }
}
