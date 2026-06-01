package com.example.practica.Controller;

import com.example.practica.Model.Post;
import com.example.practica.Service.PostService;
import com.example.practica.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/post")
public class PostController {

    private final PostService postService;
    private final UserService userService;

    public PostController(PostService postService, UserService userService) {
        this.postService = postService;
        this.userService = userService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("posts", postService.readAll());
        model.addAttribute("users", userService.readAll());
        model.addAttribute("post", new Post());

        return "post/postHome";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Post post,
                       BindingResult result,
                       Model model) {

        if (result.hasErrors()) {
            model.addAttribute("posts", postService.readAll());
            model.addAttribute("users", userService.readAll());
            return "post/postHome";
        }

        postService.create(post);
        return "redirect:/post";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Post post = postService.read(id).orElseThrow();

        model.addAttribute("post", post);
        model.addAttribute("posts", postService.readAll());
        model.addAttribute("users", userService.readAll());

        return "post/postHome";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        postService.delete(id);
        return "redirect:/post";
    }
}
