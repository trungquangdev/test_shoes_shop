package com.example.demo.Entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@Entity
@Getter
@Setter
@Table(name = "product_sizes")
public class ProductSize {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "procduct_id", nullable=false)
    Product product;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="size_id", nullable = false)
    Size size;

    @Column(nullable = false)
    @ColumnDefault("0")
    Integer stock = 0;
}
