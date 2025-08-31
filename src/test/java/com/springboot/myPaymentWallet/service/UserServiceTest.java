package com.springboot.myPaymentWallet.service;

import com.springboot.myPaymentWallet.dto.CreateUserRequest;
import com.springboot.myPaymentWallet.model.User;
import com.springboot.myPaymentWallet.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateUserSuccess() {
        // Given
        CreateUserRequest request = new CreateUserRequest();
        request.setUsername("John");
        request.setPassword("password123");
        request.setEmailId("john@gmail.com");

        User savedUser = new User();
        savedUser.setId(1);
        savedUser.setUsername("John");
        savedUser.setPassword("password123");
        savedUser.setEmailId("john@gmail.com");

        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        // When
        User result = userService.createUser(request);

        // Then
        assertNotNull(result);
        assertEquals("John", result.getUsername());
        assertEquals("john@gmail.com", result.getEmailId());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testGetUserSuccess() {
        // Given
        Integer userId = 1;
        User user = new User();
        user.setId(userId);
        user.setUsername("John");

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // When
        Optional<User> result = userService.getUser(userId);

        // Then
        assertTrue(result.isPresent());
        assertEquals("John", result.get().getUsername());
        verify(userRepository, times(1)).findById(userId);
    }

    @Test
    void testGetUserNotFound() {
        // Given
        Integer userId = 999;
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // When
        Optional<User> result = userService.getUser(userId);

        // Then
        assertFalse(result.isPresent());
        verify(userRepository, times(1)).findById(userId);
    }
}

