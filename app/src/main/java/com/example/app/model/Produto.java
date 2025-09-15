package com.example.app.model;

import java.math.BigDecimal;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok,EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import.lombok.AllArgsContructor;
import lombok.ToString;

@Table
@Entity
@NoArgsContructor
@AllArgsContructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(of  "id")
public class Produto{

    @Id
    @GeneratedValue(strategy = GenerationType.Identity)
    private long id;

    @NotBlank
    private String nome;

    @Negative
    private int quantidade;

    @Negative
    private BigDecimal preco;

}
