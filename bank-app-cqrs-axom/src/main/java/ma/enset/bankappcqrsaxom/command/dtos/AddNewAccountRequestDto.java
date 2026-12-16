package ma.enset.bankappcqrsaxom.command.dtos;

import ma.enset.bankappcqrsaxom.enums.AccountStatus;

public record AddNewAccountRequestDto(double initialBalance, String currency, AccountStatus accountStatus) {
}
