package ctu.beki.repository;

import ctu.beki.domain.USER_ROLE;
import ctu.beki.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
    List<User> findByRole(USER_ROLE role);
}
