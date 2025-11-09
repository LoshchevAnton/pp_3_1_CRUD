package academy.kata.sb_crud.controller;

import academy.kata.sb_crud.model.Role;
import academy.kata.sb_crud.model.User;
import academy.kata.sb_crud.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String getAllUsers(@RequestParam(value = "id", required = false) Integer id, Model model) {
        model.addAttribute("roles", Role.values());
        if (id == null) {
            List<User> users = userService.getAll();
            model.addAttribute("users", users);
            return "users";
        } else {
            User user = userService.getUserById(id);
            model.addAttribute("user", user);
            model.addAttribute("isNew", false);
            return "user";
        }
    }
    @GetMapping("/create")
    public String getUserById(Model model) {
        model.addAttribute("roles", Role.values());
        model.addAttribute("isNew", true);
        return "user";
    }

    @PostMapping("/create")
    public String add(@ModelAttribute User user) {
        userService.add(user);
        return "redirect:/users?id=" + user.getId();
    }
    @PostMapping("/update")
    public String update(@RequestParam Integer id, @ModelAttribute User user) {
        userService.update(user);
        return "redirect:/users?id=" + user.getId();
    }
    @PostMapping("/delete")
    public String delete(@RequestParam Integer id, @ModelAttribute User user) {
        userService.delete(user);
        return "redirect:/users";
    }
}
