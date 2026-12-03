package com.example.demo.Entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "customer_orders")
public class CustomerOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Column(nullable = false)
    String receiverName;

    @Column(nullable = false,length = 30)
    String phone;

    @Column(nullable = false, length = 500)
    String address;

    @Column(length = 500)
    String note;

    @Column(nullable = false,precision = 18, scale = 2)
    BigDecimal total;

    @Column(nullable = false ,length = 40)
    @ColumnDefault("N'Đang xử lý'")
    String status="Đang xử lý";

    @CreationTimestamp
//    @Column(nullable = false, columnDefinition = "datetime")
    @Column(nullable = false, updatable = false)
    LocalDateTime createdAt;

}
