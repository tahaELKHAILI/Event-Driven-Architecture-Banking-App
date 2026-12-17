package ma.enset.bankappcqrsaxom.query.repository;

import ma.enset.bankappcqrsaxom.query.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<BankAccount, String> {
}
