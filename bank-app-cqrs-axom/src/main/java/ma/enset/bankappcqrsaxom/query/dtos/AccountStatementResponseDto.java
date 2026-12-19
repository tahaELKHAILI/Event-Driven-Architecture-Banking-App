package ma.enset.bankappcqrsaxom.query.dtos;

import ma.enset.bankappcqrsaxom.query.entities.AccountOperation;
import ma.enset.bankappcqrsaxom.query.entities.BankAccount;

import java.util.List;

public record AccountStatementResponseDto(
        BankAccount bankAccount,
        List<AccountOperation> operations
) {
}
