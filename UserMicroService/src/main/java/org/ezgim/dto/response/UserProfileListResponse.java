package org.ezgim.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserProfileListResponse implements Serializable {
    String id;
    Long authId;
    String username;
    String email;
    String role;
}
