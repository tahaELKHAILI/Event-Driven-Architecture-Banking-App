package ma.enset.bankappcqrsaxom.query.handlers;

import ma.enset.bankappcqrsaxom.query.entities.BankAccount;
import ma.enset.bankappcqrsaxom.query.queries.GetAllAccountsQuery;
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
    public List<BankAccount> on(GetAllAccountsQuery querry){
        return accountRepository.findAll();
    }
}
