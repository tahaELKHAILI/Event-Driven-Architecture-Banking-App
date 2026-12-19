package ma.enset.bankappcqrsaxom.query.queries;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter @AllArgsConstructor @NoArgsConstructor
public class GetAccountStatement {
    private String accountId;
}
