package com.example.authenservice.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "users")
public class UserAuth {
    @Id
    private String userId;// SAME as customerId
    private String username;//customerId
    private String passwordHash;// bcrypt hash
    private List<String> roles;// ["USER"]
    private boolean enabled;// true after KYC approval
    private boolean firstLogin;// force password change
    private LocalDateTime createdAt;
}

