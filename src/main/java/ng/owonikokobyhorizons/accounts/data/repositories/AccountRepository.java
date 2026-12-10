package ng.owonikokobyhorizons.accounts.data.repositories;


import ng.owonikokobyhorizons.accounts.data.models.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}