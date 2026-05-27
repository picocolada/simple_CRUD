package web.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import web.model.User;
import web.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String showUsers(Model model){
        model.addAttribute("users", userService.listUsers());
        return "users";
    }

    @PostMapping
    public String saveUser(@ModelAttribute User user){
        userService.add(user);
        return "redirect:/users";
    }

    //лучше было использовать DeleteMapping, но я хотела добавить удаление на странице, в html можно использовать только get/post
    @PostMapping("/delete")
    public String deleteUser(@RequestParam Long id) {
        userService.delete(id);
        return "redirect:/users";
    }

    //редактирование выделила в отдельную страницу, чтобы не засорять основную
    @GetMapping("/edit")
    public String showEditForm(@RequestParam Long id, Model model) {
        User user = userService.findById(id);
        model.addAttribute("user", user);
        return "edit-page";
    }

    //аналогично с удалением - использую post для редактирования на странице
    @PostMapping("/edit/{id}")
    public String updateUser(@PathVariable Long id,
                             @RequestParam String firstName,
                             @RequestParam String lastName,
                             @RequestParam String email) {
        userService.update(id, firstName, lastName, email);
        return "redirect:/users";
    }

}
