package ma.enset.bankappcqrsaxom.query.controllers;

import ma.enset.bankappcqrsaxom.query.entities.BankAccount;
import ma.enset.bankappcqrsaxom.query.queries.GetAllAccountsQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/querry/accounts")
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
}
