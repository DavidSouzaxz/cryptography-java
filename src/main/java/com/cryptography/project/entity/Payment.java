package com.cryptography.project.entity;


import com.cryptography.project.crypto.CryptoConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_document", nullable = false)
    @Convert(converter = CryptoConverter.class)
    private String userDocument;

    @Column(name = "credit_card_token", nullable = false)
    @Convert(converter = CryptoConverter.class)

    private String creditCardToken;

    @Column(name = "value_amount", nullable = false)
    private Long value;
}
