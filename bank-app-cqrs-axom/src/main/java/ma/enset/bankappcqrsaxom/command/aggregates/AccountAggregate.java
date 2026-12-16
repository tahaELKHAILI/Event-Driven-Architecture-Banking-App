package ma.enset.bankappcqrsaxom.command.aggregates;

import lombok.extern.slf4j.Slf4j;
import ma.enset.bankappcqrsaxom.command.commands.AddAccountCommand;
import ma.enset.bankappcqrsaxom.enums.AccountStatus;
import ma.enset.bankappcqrsaxom.events.AccountCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountID;
    private double balance;
    private AccountStatus accountStatus;
    private String currency;

    //Axon need it
    public AccountAggregate(){}

    @CommandHandler
    public AccountAggregate(AddAccountCommand command){
        log.info("------AddAccountCommand Received---------");
        if(command.getInitialBalance()<=0) throw new IllegalArgumentException("Balance should be positive");
        AggregateLifecycle.apply(new AccountCreatedEvent(command.getId(),
                command.getInitialBalance(),
                AccountStatus.CREATED,
                command.getCurrency()));
    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("------AddAccountCreate Event occured---------");
        this.accountID = event.getAccountId();
        this.balance = event.getInitialBalance();
        this.accountStatus = event.getAccountStatus();
        this.currency = event.getCurrency();
    }
}
