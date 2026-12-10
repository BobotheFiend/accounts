package ng.owonikokobyhorizons.accounts.dtos.requests;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAccountRequest {
    private String phoneNumber;
    private String password;
    private String firstName;
    private String lastName;
}
