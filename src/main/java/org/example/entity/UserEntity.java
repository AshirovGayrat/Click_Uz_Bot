package org.example.entity;

import lombok.*;
import org.example.enums.RoleEnum;
import org.example.enums.RegisterStep;

@Setter
@Getter
public class UserEntity {

    private String id;
    private String phoneNumber;
    private String firstName;
    private String lastName;
    private boolean isActive; // user aktiv/block holati
    private RoleEnum role;  // USER, ADMIN
    private String pinCode; // 4 xonali pin-kod
    private RegisterStep step;


}
