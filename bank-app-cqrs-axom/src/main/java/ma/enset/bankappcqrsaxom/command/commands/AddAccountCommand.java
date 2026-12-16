package ma.enset.bankappcqrsaxom.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ma.enset.bankappcqrsaxom.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class AddAccountCommand {
    @TargetAggregateIdentifier
    private String id;
    private double initialBalance;
    private String currency;
    private AccountStatus accountStatus;
}
