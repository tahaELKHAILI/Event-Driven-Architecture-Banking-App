package ma.enset.bankappcqrsaxom.query.entities;

import jakarta.persistence.*;
import lombok.*;
import ma.enset.bankappcqrsaxom.enums.AccountStatus;

import java.time.Instant;

@Entity
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class BankAccount {
    @Id
    private String id;
    private Instant timeStamp;
    private double initialBalance;
    private String currency;
    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;
}
