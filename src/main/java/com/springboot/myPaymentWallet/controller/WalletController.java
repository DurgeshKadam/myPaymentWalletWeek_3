package com.springboot.myPaymentWallet.controller;

import com.springboot.myPaymentWallet.dto.AddBalanceRequest;
import com.springboot.myPaymentWallet.dto.TransferRequest;
import com.springboot.myPaymentWallet.service.WalletService;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

//Controller 
@RestController
@RequestMapping("/v1/users/wallet")
@Tag(name = "Wallet Operations", description = "Balance management and fund transfers between wallets")
public class WalletController {

    @Autowired
    private WalletService walletService;

    @Operation(
            summary = "Add balance to wallet",
            description = "Adds specified amount to user's wallet balance. Validates wallet existence and amount before processing."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Balance added successfully",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Balance Addition Success",
                                    summary = "Successful balance addition",
                                    value = "{\n  \"content\": \"Balance added successfully\"\n}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid wallet ID or amount",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Invalid Request Error",
                                    value = "{\n  \"content\": \"Invalid wallet ID or amount\"\n}"
                            )
                    )
            )
    })
    @PatchMapping(produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> addBalance(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Request to add balance to a specific wallet",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Add Balance Request",
                                    summary = "Sample balance addition request",
                                    value = "{\n  \"walletId\": 12334,\n  \"amount\": 500.0\n}"
                            )
                    )
            )
            @RequestBody AddBalanceRequest request) {
        try {
            walletService.addBalance(request);
            return ResponseEntity.ok(Map.of("content", "Balance added successfully"));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(Map.of("content", e.getMessage()));
        }
    }

    @Operation(
            summary = "Transfer funds between wallets",
            description = "Transfers specified amount from source wallet to destination wallet. Validates sufficient balance and wallet existence before processing transfer."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Transfer completed successfully",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Successful Transfer",
                                    summary = "Transfer completed with transaction ID",
                                    value = "{\n  \"content\": \"Transfer done successfully. Use transfer id 767788 for further reference.\"\n}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Insufficient balance or wallet not found",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Insufficient Balance Error",
                                    summary = "Error when wallet has insufficient balance",
                                    value = "{\n  \"content\": \"Insufficient balance. Kindly review your balance.\"\n}"
                            )
                    )
            )
    })
    @PostMapping(value = "/transfer", produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> transferFunds(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Fund transfer request with source, destination, and amount",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(
                                            name = "Valid Transfer Request",
                                            summary = "Transfer within available balance",
                                            value = "{\n  \"walletId\": 12334,\n  \"toWalletId\": 7888,\n  \"balance\": 100\n}"
                                    ),
                                    @ExampleObject(
                                            name = "Large Amount Transfer",
                                            summary = "Transfer that may exceed balance",
                                            value = "{\n  \"walletId\": 12334,\n  \"toWalletId\": 7888,\n  \"balance\": 10000\n}"
                                    )
                            }
                    )
            )
            @RequestBody TransferRequest request) {
        try {
            Integer transactionId = walletService.transfer(request);
            return ResponseEntity.ok(Map.of(
                    "content", "Transfer done successfully. Use transfer id " + transactionId + " for further reference."
            ));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(Map.of("content", e.getMessage()));
        }
    }
}
