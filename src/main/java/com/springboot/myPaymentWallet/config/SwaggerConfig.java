package com.springboot.myPaymentWallet.config;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI paymentWalletOpenAPI() {
        Server server = new Server();
        server.setUrl("http://localhost:8080");
        server.setDescription("MyPayment Wallet Application Development Server");

        Contact contact = new Contact();
        contact.setName("Payment Wallet Team");
        contact.setEmail("support@walletapp.com");

        Info info = new Info()
                .title("MyPayment Wallet Application REST API")
                .version("1.0.0")
                .description("Complete REST API documentation for Payment Wallet Application with user management, wallet operations, and fund transfers as shown in your requirements")
                .contact(contact);

        List<Tag> tags = List.of(
                new Tag().name("User Management").description("Create users and retrieve wallet information"),
                new Tag().name("Wallet Operations").description("Balance management and fund transfers"),
                new Tag().name("Transaction Management").description("Transaction history and management")
        );

        return new OpenAPI()
                .info(info)
                .servers(List.of(server))
                .tags(tags);
    }
}

