package ru.netologie.NoSQL.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.netologie.NoSQL.model.User;
import ru.netologie.NoSQL.service.UserService;
import org.springframework.validation.BindingResult;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Validated
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Object saveUser(@Valid @RequestBody User user, BindingResult bindingResult) {
        System.out.println("=== DEBUG VALIDATION ===");
        System.out.println("Received user: " + user.getName() + ", " + user.getEmail() + ", " + user.getAge());
        System.out.println("Has errors: " + bindingResult.hasErrors());

        if (bindingResult.hasErrors()) {

            String errorMessage = "Validation falled: " + bindingResult.getFieldError().getDefaultMessage();
            return errorMessage;
        }
        System.out.println("Validation passed, saving user...");
        return userService.save(user);
    }

    @GetMapping("/name/{name}")
    public List<User> getUserByName(@PathVariable String name) {
        return userService.getByName(name);
    }

    @GetMapping("/age/{age}")
    public List<User> getUserByAge(@PathVariable Integer age) {
        return userService.getByAge(age);
    }

    @GetMapping("/all")
    public List<User> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public User findById(@PathVariable String id) {
        return userService.findById(id);
    }

    @PutMapping("/put/{id}")
    public User putUserInfo(@PathVariable String id, @Valid @RequestBody User userNew) {
        return userService.updateUser(id, userNew);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
    }

}
