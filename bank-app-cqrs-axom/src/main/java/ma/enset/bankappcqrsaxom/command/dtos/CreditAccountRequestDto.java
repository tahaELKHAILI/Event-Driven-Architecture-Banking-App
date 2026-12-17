package ma.enset.bankappcqrsaxom.command.dtos;

public record CreditAccountRequestDto(String id, double amount, String currency) {
}
