package ma.enset.bankappcqrsaxom.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter @AllArgsConstructor @NoArgsConstructor
public class AccountCreditedEvent {
    private String id;
    private double amount;
    private String currency;
}
