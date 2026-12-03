package com.example.demo.Entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "sizes")
public class Size {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

    @Column(nullable=false, unique=true)
    Integer size;
}
