package inmemory.security.demo.service;

import inmemory.security.demo.dto.LoginDto;
import inmemory.security.demo.model.User;
import inmemory.security.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserRepository userRepository;
    public void register(User user){
        userRepository.save(user);
    }

    public User login(LoginDto loginDto) {
       User user=userRepository.getByEmail(loginDto.getEmail());

       if(user==null)
            throw new RuntimeException("User with this email id not found");
       if(!loginDto.getPassword().equals(user.getPassword()))
          throw new RuntimeException("Invalid password");
        return user;
    }


}
