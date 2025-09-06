package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AccountEntity {
    private String userID;
    private String userName;
    private String userEmail;
    private String userPassword;
    private String userRole;
}
