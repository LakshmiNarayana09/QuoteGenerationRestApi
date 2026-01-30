package nari.in.dto;

import lombok.Data;

@Data
public class UserDto {

    private Integer id;
    private String username;
    private String password;
    private String pwdUpdated;
    private String email;
    private String phone;
    private Integer cityId;
    private Integer stateId;
    private Integer countryId;
}
