package ma.enset.bankappcqrsaxom.command.dtos;

import ma.enset.bankappcqrsaxom.enums.AccountStatus;

public record ChangeAccountStatusRequestDto(String id, AccountStatus accountStatus) {
}
