package com.vito.akunkeuangan.model.users;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ChangePassword {
    Long identUser;
    String newPassword;
}
