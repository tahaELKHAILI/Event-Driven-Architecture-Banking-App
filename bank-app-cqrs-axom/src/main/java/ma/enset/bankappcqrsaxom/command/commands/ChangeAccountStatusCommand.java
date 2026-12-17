package ma.enset.bankappcqrsaxom.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ma.enset.bankappcqrsaxom.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor @Getter
public class ChangeAccountStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private AccountStatus accountStatus;
}
