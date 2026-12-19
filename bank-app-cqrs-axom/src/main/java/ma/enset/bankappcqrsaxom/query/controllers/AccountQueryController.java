package ma.enset.bankappcqrsaxom.query.controllers;

import ma.enset.bankappcqrsaxom.query.dtos.AccountStatementResponseDto;
import ma.enset.bankappcqrsaxom.query.entities.BankAccount;
import ma.enset.bankappcqrsaxom.query.queries.GetAccountStatement;
import ma.enset.bankappcqrsaxom.query.queries.GetAllAccountsQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/accounts")
public class AccountQueryController {

    @Autowired
    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<BankAccount>> getAllAccounts(){
        CompletableFuture<List<BankAccount>> response =  queryGateway.query(
                new GetAllAccountsQuery(),
                ResponseTypes.multipleInstancesOf(BankAccount.class));

        return response;
    }

    @GetMapping("/statement/{accountId}")
    public CompletableFuture<AccountStatementResponseDto> getStatement(@PathVariable String accountId){
        CompletableFuture<AccountStatementResponseDto> response = queryGateway.query(
                new GetAccountStatement(accountId),
                ResponseTypes.instanceOf(AccountStatementResponseDto.class)
        );
        return response;
    }
}
