package ma.enset.bankappcqrsaxom.command.aggregates;

import lombok.extern.slf4j.Slf4j;
import ma.enset.bankappcqrsaxom.command.commands.AddAccountCommand;
import ma.enset.bankappcqrsaxom.command.commands.ChangeAccountStatusCommand;
import ma.enset.bankappcqrsaxom.command.commands.CreditAccountCommand;
import ma.enset.bankappcqrsaxom.command.commands.DebitAccountCommand;
import ma.enset.bankappcqrsaxom.enums.AccountStatus;
import ma.enset.bankappcqrsaxom.events.AccountCreatedEvent;
import ma.enset.bankappcqrsaxom.events.AccountCreditedEvent;
import ma.enset.bankappcqrsaxom.events.AccountDebitedEvent;
import ma.enset.bankappcqrsaxom.events.ChangeAccountStatusEvent;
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

    @CommandHandler
    public void handle(CreditAccountCommand command){
        log.info("------CreditAccountCommand Received -------------");
        if(command.getAmount()<=0)
            throw new IllegalArgumentException("Amount to be credited should be positive");
        if(!this.accountStatus.equals(AccountStatus.ACTIVATED))
            throw new RuntimeException("Account is not activated");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @CommandHandler
    public void handle(DebitAccountCommand command){
        log.info("------DebitAccountCommand Received -------------");
        if(command.getAmount()<=0)
            throw new IllegalArgumentException("Amount to be credited should be positive");
        if(!this.accountStatus.equals(AccountStatus.ACTIVATED))
            throw new RuntimeException("Account is not activated");
        if(this.balance < command.getAmount())
            throw new RuntimeException("Insufficient balance");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @CommandHandler void handle(ChangeAccountStatusCommand command){
        log.info("----------ChangeAccountStatusCommand Received--------");
        if(this.accountStatus.equals(command.getAccountStatus()))
            throw new RuntimeException(String.format("Account is already in the state: %s", command.getAccountStatus()));
        AggregateLifecycle.apply(new ChangeAccountStatusEvent(
                command.getId(),
                command.getAccountStatus()
        ));
    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("------AddAccountCreate Event occured---------");
        this.accountID = event.getAccountId();
        this.balance = event.getInitialBalance();
        this.accountStatus = event.getAccountStatus();
        this.currency = event.getCurrency();
    }

    @EventSourcingHandler
    public void on(AccountCreditedEvent event){
        log.info("-----AccountCreditedEvent occured------");
        this.accountID = event.getId();
        this.balance = this.balance + event.getAmount();
    }

    @EventSourcingHandler
    public void on(AccountDebitedEvent event){
        log.info("-----AccountDebitedEvent occured------");
        this.accountID = event.getId();
        this.balance = this.balance - event.getAmount();
    }

    @EventSourcingHandler
    public void on(ChangeAccountStatusEvent event){
        log.info("----ChangeAccountStatusEven occured---------------");
        this.accountID = event.getId();
        this.accountStatus = event.getAccountStatus();
    }
}
