package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UserEntity {
    private String userID;
    private String userName;
    private String userEmail;
    private String userPhoneNo;
    private String userAddress;
    private String userNIC;
    private String userGender;
    private String userDob;
    private String userPost;
}
