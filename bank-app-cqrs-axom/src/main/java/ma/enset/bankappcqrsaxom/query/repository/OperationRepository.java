package ma.enset.bankappcqrsaxom.query.repository;

import ma.enset.bankappcqrsaxom.query.entities.AccountOperation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationRepository extends JpaRepository<AccountOperation, String> {
}
