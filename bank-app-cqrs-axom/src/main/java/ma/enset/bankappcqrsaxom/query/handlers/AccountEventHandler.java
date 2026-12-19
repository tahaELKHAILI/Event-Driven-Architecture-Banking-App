package ma.enset.bankappcqrsaxom.query.handlers;

import lombok.extern.slf4j.Slf4j;
import ma.enset.bankappcqrsaxom.enums.OperationType;
import ma.enset.bankappcqrsaxom.events.AccountCreatedEvent;
import ma.enset.bankappcqrsaxom.events.AccountCreditedEvent;
import ma.enset.bankappcqrsaxom.events.AccountDebitedEvent;
import ma.enset.bankappcqrsaxom.events.ChangeAccountStatusEvent;
import ma.enset.bankappcqrsaxom.query.entities.AccountOperation;
import ma.enset.bankappcqrsaxom.query.entities.BankAccount;
import ma.enset.bankappcqrsaxom.query.repository.AccountRepository;
import ma.enset.bankappcqrsaxom.query.repository.OperationRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@Transactional
public class AccountEventHandler {
    private AccountRepository accountRepository;
    private OperationRepository operationRepository;
    private QueryUpdateEmitter queryUpdateEmitter;

    public AccountEventHandler(AccountRepository accountRepository, OperationRepository operationRepository, QueryUpdateEmitter queryUpdateEmitter){
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(AccountCreatedEvent event, EventMessage eventMessage){
        log.info("=========AccountCreatedEven Received =============");
        BankAccount bankAccount = BankAccount.builder()
                .id(event.getAccountId())
                .accountStatus(event.getAccountStatus())
                .currency(event.getCurrency())
                .initialBalance(event.getInitialBalance())
                .timeStamp(eventMessage.getTimestamp())
                .build();

        accountRepository.save(bankAccount);
    }

    @EventHandler
    public void on(ChangeAccountStatusEvent event){
        log.info("=====ChangeAccountStatusEven Received============");
        BankAccount bankAccount = accountRepository.findById(event.getId()).get();
        bankAccount.setAccountStatus(event.getAccountStatus());
    }

    @EventHandler
    public void on(AccountCreditedEvent event, EventMessage eventMessage){
        log.info("============AccountCreditedEvent Received ================");
        BankAccount bankAccount = accountRepository.findById(event.getId()).get();
        bankAccount.setInitialBalance(bankAccount.getInitialBalance()+event.getAmount());
        AccountOperation accountOperation = AccountOperation.builder()
                .account(bankAccount)
                .type(OperationType.CREDIT)
                .amount(event.getAmount())
                .timestamp(eventMessage.getTimestamp())
                .id(eventMessage.getIdentifier())
                .build();

        accountRepository.save(bankAccount);
        operationRepository.save(accountOperation);
        queryUpdateEmitter.emit(e -> true, accountOperation);
    }

    @EventHandler
    public void on(AccountDebitedEvent event, EventMessage eventMessage){
        log.info("============AccountDebitedEvent Received ================");
        BankAccount bankAccount = accountRepository.findById(event.getId()).get();
        bankAccount.setInitialBalance(bankAccount.getInitialBalance()-event.getAmount());
        AccountOperation accountOperation = AccountOperation.builder()
                .account(bankAccount)
                .type(OperationType.DEBIT)
                .amount(event.getAmount())
                .timestamp(eventMessage.getTimestamp())
                .id(eventMessage.getIdentifier())
                .build();

        accountRepository.save(bankAccount);
        operationRepository.save(accountOperation);
        queryUpdateEmitter.emit(e -> true, accountOperation);
    }
}
