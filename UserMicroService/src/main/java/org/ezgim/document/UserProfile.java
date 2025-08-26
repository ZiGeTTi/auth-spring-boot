package org.ezgim.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor
@lombok.Data
@Document(collection = "user_profiles")
public class UserProfile {
    @Id
    private String id;
    private Long authId;
    private String username;
    private String email;
    private String fullName;
    private String address;
    private String phoneNumber;
    private String avatar;
    private String insta;
    private String facebook;
    private String twitter;
    Boolean isActive;
    Long CreatedAt;
}
