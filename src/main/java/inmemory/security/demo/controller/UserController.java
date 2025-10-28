package inmemory.security.demo.controller;

import inmemory.security.demo.dto.LoginDto;
import inmemory.security.demo.model.User;
import inmemory.security.demo.service.UserService;
import inmemory.security.demo.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserServiceImpl userService;
    @PostMapping("/register")
    public void register(@RequestBody User user){
        userService.register(user);
    }
    @PostMapping("/login")
    public User login(@RequestBody LoginDto loginDto){
        return userService.login(loginDto);
    }
}
