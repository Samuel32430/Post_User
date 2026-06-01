package com.example.practica.Controller;

import com.example.practica.Model.User;
import com.example.practica.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class UserController {
    final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("users", userService.readAll());
        model.addAttribute("user", new User());
        return "user/userHome";
    }

    @PostMapping("/save")
    public  String save(@Valid @ModelAttribute User user, BindingResult result, Model model){
        if (result.hasErrors()){
            model.addAttribute("users", userService.readAll());
            return "user/userHome";
        }
        userService.create(user);
        return "redirect:/user";
    }

    @GetMapping("/edit/{id}")
    public String update(@PathVariable Long id, Model model){
        User user = userService.read(id).orElseThrow();
        model.addAttribute("user", user);
        model.addAttribute("users", userService.readAll());
        return "user/userHome";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        userService.delete(id);
        return "redirect:/user";
    }
}
