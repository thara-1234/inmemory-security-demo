package inmemory.security.demo.repository;

import inmemory.security.demo.dto.LoginDto;
import inmemory.security.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User getByEmail(String email);
}
