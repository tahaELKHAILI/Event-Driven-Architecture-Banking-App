package ma.enset.bankappcqrsaxom.query.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.bankappcqrsaxom.enums.OperationType;

import java.time.Instant;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class AccountOperation {
    @Id
    private String id;
    private Instant timestamp;
    private double amount;
    @Enumerated(EnumType.STRING)
    private OperationType type;
    @ManyToOne
    private BankAccount account;
}
