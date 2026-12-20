package com.myorganisation.linkora.dto.request;

import com.myorganisation.linkora.enums.Gender;
import com.myorganisation.linkora.enums.Role;
import lombok.Data;

@Data
public class UserRequestDto {
    private String firstName;
    private String lastName;
    private String username;
    private Gender gender;
    private Role role;
    private String email;
    private String password;
}
