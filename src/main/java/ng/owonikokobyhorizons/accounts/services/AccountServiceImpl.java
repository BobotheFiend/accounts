package ng.owonikokobyhorizons.accounts.services;

import lombok.extern.slf4j.Slf4j;
import ng.owonikokobyhorizons.accounts.data.models.Account;
import ng.owonikokobyhorizons.accounts.data.repositories.AccountRepository;
import ng.owonikokobyhorizons.accounts.dtos.requests.CreateAccountRequest;
import ng.owonikokobyhorizons.accounts.dtos.responses.CreateAccountResponse;
import ng.owonikokobyhorizons.accounts.integrations.fineract.dtos.requests.CreateFineractAccountRequest;
import ng.owonikokobyhorizons.accounts.integrations.fineract.dtos.responses.CreateFineractAccountResponse;
import ng.owonikokobyhorizons.accounts.integrations.fineract.services.FineractAccountGatewayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AccountServiceImpl implements AccountService {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private FineractAccountGatewayService fineractAccountGatewayService;
    @Value("${fineract.tenant.id}")
    private String fineractTenantId;

    @Override
    public CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest) {
        String firstName = createAccountRequest.getFirstName();
        String lastName = createAccountRequest.getLastName();
        if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("First name and last name are required");
        }
        Account account = new Account();
        account.setPhoneNumber(createAccountRequest.getPhoneNumber());
        account.setPassword(createAccountRequest.getPassword());
        account.setAccountName(firstName.strip() + " " + lastName.strip());
        account = accountRepository.save(account);
        var request = new CreateFineractAccountRequest(firstName.strip(), lastName.strip(),
                account.getId().toString(), account.getPhoneNumber(), account.getPhoneNumber());
        CreateFineractAccountResponse fineractAccountResponse = fineractAccountGatewayService.createAccount(request);
        log.info("Created account::: {}, {}", fineractAccountResponse, fineractTenantId);
        account.setAccountNumber(request.accountNumber());
        account.setFineractClientId(fineractAccountResponse.getClientId());
        account.setFineractSavingsId(fineractAccountResponse.getSavingsId());
        accountRepository.save(account);

        CreateAccountResponse createAccountResponse = new CreateAccountResponse();
        createAccountResponse.setAccountNumber(account.getAccountNumber());
        createAccountResponse.setMessage("Account created successfully!");
        return createAccountResponse;
    }
}
