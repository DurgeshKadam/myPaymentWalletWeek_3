package com.springboot.myPaymentWallet.repository;
import com.springboot.myPaymentWallet.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmailId(String emailId);
    boolean existsByUsername(String username);
    boolean existsByEmailId(String emailId);
}

