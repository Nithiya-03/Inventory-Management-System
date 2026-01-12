package inventra.IMS.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import inventra.IMS.entity.User;

// JpaRepository which gives the methods like save, findAll , findById to persist the data into a database
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

