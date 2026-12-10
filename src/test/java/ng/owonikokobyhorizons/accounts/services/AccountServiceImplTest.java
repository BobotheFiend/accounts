package ng.owonikokobyhorizons.accounts.services;

import ng.owonikokobyhorizons.accounts.dtos.requests.CreateAccountRequest;
import ng.owonikokobyhorizons.accounts.dtos.responses.CreateAccountResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
public class AccountServiceImplTest {

    @Autowired
    private AccountService accountService;

    @Test
    void canCreateAccountSuccessfully() {
        //build account creation request
        CreateAccountRequest createAccountRequest  = new CreateAccountRequest();
        createAccountRequest.setPhoneNumber("08041900022");
        createAccountRequest.setPassword("password");
        CreateAccountResponse response = accountService.createAccount(createAccountRequest);
        assertThat(response).isNotNull();
        assertThat(response.getAccountNumber()).isEqualTo("8041900022");
        assertThat(response.getMessage()).isEqualTo("Account Created Successfully!");

    }

}