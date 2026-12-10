package ng.owonikokobyhorizons.accounts.integrations.fineract.dtos.responses;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class CreateFineractAccountResponse {
    private Long clientId;
    private Long savingsId;
}
