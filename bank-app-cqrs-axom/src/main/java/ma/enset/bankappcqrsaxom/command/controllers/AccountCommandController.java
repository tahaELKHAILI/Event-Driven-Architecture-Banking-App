package ma.enset.bankappcqrsaxom.command.controllers;

import ma.enset.bankappcqrsaxom.command.commands.AddAccountCommand;
import ma.enset.bankappcqrsaxom.command.commands.ChangeAccountStatusCommand;
import ma.enset.bankappcqrsaxom.command.commands.CreditAccountCommand;
import ma.enset.bankappcqrsaxom.command.commands.DebitAccountCommand;
import ma.enset.bankappcqrsaxom.command.dtos.AddNewAccountRequestDto;
import ma.enset.bankappcqrsaxom.command.dtos.ChangeAccountStatusRequestDto;
import ma.enset.bankappcqrsaxom.command.dtos.CreditAccountRequestDto;
import ma.enset.bankappcqrsaxom.command.dtos.DebitAccountRequestDto;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {

    @Autowired
    private CommandGateway commandGateway;
    @Autowired
    private EventStore eventStore;

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDto request){
        CompletableFuture<String> response = commandGateway.send(new AddAccountCommand(
                UUID.randomUUID().toString(),
                request.initialBalance(),
                request.currency()
        ));
        return response;
    }

    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDto request){
        CompletableFuture<String> response = commandGateway.send(new CreditAccountCommand(
                request.id(),
                request.amount(),
                request.currency()
        ));
        return response;
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDto request){
        CompletableFuture<String> response = commandGateway.send(new DebitAccountCommand(
                request.id(),
                request.amount(),
                request.currency()
        ));
        return response;
    }

    @PostMapping("/status")
    public CompletableFuture<String > changeAccountStatus(@RequestBody ChangeAccountStatusRequestDto request){
        CompletableFuture<String> response = commandGateway.send(new ChangeAccountStatusCommand(
                request.id(),
                request.accountStatus()
        ));
        return response;
    }

    @GetMapping("/events/{accountId}")
    public Stream eventStore(@PathVariable String accountId){
        return eventStore.readEvents(accountId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception ex){
        return ex.getMessage();
    }
}
