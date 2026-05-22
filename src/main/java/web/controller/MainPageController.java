package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
public class MainPageController {

    @GetMapping(value = "/")
    public String printWelcome(ModelMap model) {
        System.out.println("=== КОНТРОЛЛЕР ВЫЗВАН ===");  // ← добавить
        List<String> messages = new ArrayList<>();
        messages.add("Congratulations!");
        messages.add("You just launched a Spring MVC application :)");
        model.addAttribute("messages", messages);
        return "index";
    }
}
