package com.example.demo.Entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "accounts")
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

    @Column(nullable = false,length = 150)
    String fullName;

    @Column(nullable = false, length = 100)
    String userName;

    @Column(nullable = false, length = 200)
    String email;

    @Column(nullable = false, length = 200)
    String password;

    @Column(nullable = false, length = 20)
    @ColumnDefault("'USER'")
    String role = "USER";

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    LocalDateTime createdAT;
}
