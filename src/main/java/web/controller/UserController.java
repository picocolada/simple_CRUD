package web.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import web.model.User;
import web.service.UserService;

import javax.validation.Valid;

@Controller
@RequestMapping("/users")
public class UserController {
    // добавить @Valid
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String showUsers(Model model){
        model.addAttribute("users", userService.listUsers());
        return "users";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("user", new User());
        return "addition-page";
    }

    @PostMapping("/add")
    public String saveUser(@Valid @ModelAttribute User user,
                           BindingResult bindingResult){
        if (bindingResult.hasErrors()) {
            return "addition-page";
        }
        userService.add(user);
        return "redirect:/users";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam Long id) {
        userService.delete(id);
        return "redirect:/users";
    }

    @GetMapping("/edit")
    public String showEditForm(@RequestParam Long id, Model model) {
        User existingUser = userService.findById(id);
        if (existingUser == null){
            return "redirect:/users";
        }
        model.addAttribute("user", existingUser);
        return "edit-page";
    }

    @PostMapping("/edit/{id}")
    public String updateUser(@PathVariable Long id,
                             @Valid @ModelAttribute User user,
                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "edit-page";
        }
        userService.update(id, user);
        return "redirect:/users";
    }

}
