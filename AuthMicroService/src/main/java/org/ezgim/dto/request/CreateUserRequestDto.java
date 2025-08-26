package org.ezgim.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateUserRequestDto {
    Long authId;
    String username;
    String email;
    String fullName;
    String address;
    String phoneNumber;
    String avatar;
    String insta;
    String facebook;
    String twitter;
}
