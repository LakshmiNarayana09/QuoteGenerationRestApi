package nari.in.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class ResetPwdDto {

    private String email;
    private String oldPwd;
    private String newPwd;
    private String confirmPwd;
}
