package org.ezgim.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ReqisterRequestDto {
    String username;
    String password;
    String email;
    String repeatPassword;
    String phoneNumber;

}
