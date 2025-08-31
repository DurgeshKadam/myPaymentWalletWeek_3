package com.springboot.myPaymentWallet.controller;
import com.springboot.myPaymentWallet.dto.CreateUserRequest;
import com.springboot.myPaymentWallet.model.User;
import com.springboot.myPaymentWallet.model.Wallet;
import com.springboot.myPaymentWallet.service.UserService;
import com.springboot.myPaymentWallet.service.WalletService;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/v1/users")
@Tag(name = "User Management", description = "Operations for creating and retrieving user accounts")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private WalletService walletService;

    @Operation(
            summary = "Create new user and wallet account",
            description = "Creates a new user with username, password, and email. Automatically creates an associated wallet account with HATEOAS links."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Wallet account created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Successful User Creation",
                                    summary = "User created with HATEOAS link",
                                    value = "{\n  \"content\": \"Wallet account created successfully\",\n  \"_links\": {\n    \"self\": {\n      \"href\": \"http://localhost:8080/users/1223\"\n    }\n  }\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Invalid user data provided")
    })
    @PostMapping(produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> createUser(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "User creation request containing all required fields",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = CreateUserRequest.class),
                            examples = @ExampleObject(
                                    name = "User Creation Request",
                                    summary = "Complete user data",
                                    value = "{\n  \"username\": \"John\",\n  \"password\": \"password123\",\n  \"emailId\": \"JohnRobert@gmail.com\"\n}"
                            )
                    )
            )
            @RequestBody CreateUserRequest request) {
        try {
            User savedUser = userService.createUser(request);
            Map<String, Object> response = new HashMap<>();
            response.put("content", "Wallet account created successfully");

            Map<String, Object> links = new HashMap<>();
            Map<String, String> self = new HashMap<>();
            self.put("href", "http://localhost:8080/users/" + savedUser.getId());
            links.put("self", self);
            response.put("_links", links);

            return ResponseEntity.status(201).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(Map.of("content", e.getMessage()));
        }
    }

    @Operation(
            summary = "Get user wallet balance and details",
            description = "Retrieves wallet balance, currency information for a specific user ID (supports both numeric and alphanumeric IDs)"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User wallet information retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(
                                            name = "Numeric User ID Response",
                                            summary = "Response for user ID 1223",
                                            value = "{\n  \"userId\": 1223,\n  \"balance\": 1000,\n  \"currency\": \"Rs\"\n}"
                                    ),
                                    @ExampleObject(
                                            name = "Alphanumeric User ID Response",
                                            summary = "Response for user ID abc123",
                                            value = "{\n  \"userId\": \"abc123\",\n  \"balance\": 750,\n  \"currency\": \"Rs\"\n}"
                                    )
                            }
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "User not found",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "User Not Found Error",
                                    value = "{\n  \"content\": \"User not found\"\n}"
                            )
                    )
            )
    })
    @GetMapping(value = "/{userId}", produces = "application/json")
    public ResponseEntity<?> getUser(
            @Parameter(
                    description = "User ID (can be numeric like 1223 or alphanumeric like abc123)",
                    required = true,
                    examples = {
                            @ExampleObject(name = "Numeric ID", value = "1223", description = "Numeric user identifier"),
                            @ExampleObject(name = "Alphanumeric ID", value = "abc123", description = "Alphanumeric user identifier")
                    }
            )
            @PathVariable String userId) {
        try {
            Wallet wallet = walletService.getWalletByUserId(Integer.valueOf(userId));
            Map<String, Object> response = new HashMap<>();
            response.put("userId", userId);
            response.put("balance", wallet.getBalance());
            response.put("currency", wallet.getCurrency().getAbbreviation());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(Map.of("content", e.getMessage()));
        }
    }
}
