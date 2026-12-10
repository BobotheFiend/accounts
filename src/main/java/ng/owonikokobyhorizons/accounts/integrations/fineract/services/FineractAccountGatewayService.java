package ng.owonikokobyhorizons.accounts.integrations.fineract.services;

import ng.owonikokobyhorizons.accounts.integrations.fineract.dtos.requests.CreateFineractAccountRequest;
import ng.owonikokobyhorizons.accounts.integrations.fineract.dtos.responses.CreateFineractAccountResponse;

public interface FineractAccountGatewayService {
    CreateFineractAccountResponse createAccount(CreateFineractAccountRequest request);
}
