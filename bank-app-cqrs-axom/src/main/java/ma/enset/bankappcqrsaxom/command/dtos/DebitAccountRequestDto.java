package ma.enset.bankappcqrsaxom.command.dtos;

public record DebitAccountRequestDto(String id, double amount, String currency) {
}
