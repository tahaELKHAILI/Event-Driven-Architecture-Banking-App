package ma.enset.bankappcqrsaxom.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import ma.enset.bankappcqrsaxom.enums.AccountStatus;

@Getter @AllArgsConstructor @NoArgsConstructor
public class ChangeAccountStatusEvent {
    private String id;
    private AccountStatus accountStatus;
}
