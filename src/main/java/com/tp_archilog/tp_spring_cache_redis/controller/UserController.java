package com.tp_archilog.tp_spring_cache_redis.controller;



import com.tp_archilog.tp_spring_cache_redis.model.UserModel;
import com.tp_archilog.tp_spring_cache_redis.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("newUser", new UserModel());
        return "user";
    }


    @GetMapping("/ajouter")
    public String showAddForm(Model model) {
        model.addAttribute("newUser", new UserModel());
        return "user2";
    }


    @PostMapping("/ajouter")
    public String addUser(@ModelAttribute UserModel newUser, Model model) {
        try {
            userService.createUser(newUser);
            return "redirect:/user";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("users", userService.getAllUsers());
            return "user";
        }
    }


    @GetMapping("/supprimer/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/user";
    }
}
