package ma.enset.bankappcqrsaxom.query.repository;

import ma.enset.bankappcqrsaxom.query.entities.AccountOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OperationRepository extends JpaRepository<AccountOperation, String> {
    List<AccountOperation> findByAccountId(String accountId);
}
