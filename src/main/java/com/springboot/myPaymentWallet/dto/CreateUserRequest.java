package com.springboot.myPaymentWallet.dto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request object for creating a new user account with wallet")
public class CreateUserRequest {

    @Schema(description = "Unique username for the account", example = "John", required = true)
    private String username;

    @Schema(description = "User password (minimum 6 characters)", example = "password123", required = true)
    private String password;

    @Schema(description = "Valid email address", example = "JohnRobert@gmail.com", required = true)
    private String emailId;

    // Constructors
    public CreateUserRequest() {}

    public CreateUserRequest(String username, String password, String emailId) {
        this.username = username;
        this.password = password;
        this.emailId = emailId;
    }

    // Getters and setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmailId() { return emailId; }
    public void setEmailId(String emailId) { this.emailId = emailId; }
}

