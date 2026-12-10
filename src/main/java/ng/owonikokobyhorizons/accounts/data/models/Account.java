package ng.owonikokobyhorizons.accounts.data.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String accountNumber;
    private String accountName;
    private String phoneNumber;
    private String password;
    private String email;
    private Long fineractClientId;
    private Long fineractSavingsId;
}
