package ng.owonikokobyhorizons.accounts.integrations.fineract.dtos.responses;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateFineractClientResponse {
    private Long officeId;
    private Long clientId;
    private Long resourceId;
    private Long savingsId;
}
