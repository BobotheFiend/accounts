package ng.owonikokobyhorizons.accounts.integrations.fineract.dtos.requests;

public record CreateFineractAccountRequest(String firstName, String lastName, String externalId, String accountNumber, String mobileNo) {
}
