package ng.owonikokobyhorizons.accounts.services;

import ng.owonikokobyhorizons.accounts.dtos.requests.CreateAccountRequest;
import ng.owonikokobyhorizons.accounts.dtos.responses.CreateAccountResponse;

public interface AccountService {

    public CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest);
}
