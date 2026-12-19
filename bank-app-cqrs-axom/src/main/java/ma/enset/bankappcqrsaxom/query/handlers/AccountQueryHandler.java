package ma.enset.bankappcqrsaxom.query.handlers;

import ma.enset.bankappcqrsaxom.query.dtos.AccountStatementResponseDto;
import ma.enset.bankappcqrsaxom.query.entities.AccountOperation;
import ma.enset.bankappcqrsaxom.query.entities.BankAccount;
import ma.enset.bankappcqrsaxom.query.queries.GetAccountStatement;
import ma.enset.bankappcqrsaxom.query.queries.GetAllAccountsQuery;
import ma.enset.bankappcqrsaxom.query.queries.WatchEventQuery;
import ma.enset.bankappcqrsaxom.query.repository.AccountRepository;
import ma.enset.bankappcqrsaxom.query.repository.OperationRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AccountQueryHandler {
    private AccountRepository accountRepository;
    private OperationRepository operationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }

    @QueryHandler
    public List<BankAccount> on(GetAllAccountsQuery query){
        return accountRepository.findAll();
    }

    @QueryHandler
    public AccountStatementResponseDto on(GetAccountStatement query){
        BankAccount account = accountRepository.findById(query.getAccountId()).get();
        List<AccountOperation> operations = operationRepository.findByAccountId(query.getAccountId());
        return new AccountStatementResponseDto(account, operations);
    }

    @QueryHandler
    public AccountOperation on(WatchEventQuery query){
        return AccountOperation.builder().build();
    }
}
