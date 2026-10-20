package com.vito.akunkeuangan.jpa.security;

import com.vito.akunkeuangan.common.util.execption.AkunValidationException;
import com.vito.akunkeuangan.model.security.UserRole;
import com.vito.akunkeuangan.server.util.i18n.ErrorMessages;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

@Component
public class UserRoleValidator {
    public static final String USER_ROLE = "userRole";
    public static final String USER_ROLE_SHORT_NAME = "Short name";
    public static final String USER_ROLE_NAME = "Name";
    public static final String USER_ROLE_ACTIVATION_STATUS = "Activation status";
    public static final int SHORTNAME_MAX_LENGTH = 35;
    public static final int NAME_MAX_LENGTH = 50;
    @Autowired
    private UserRolePersister userRolePersister;

    public UserRoleValidator() {
    }

    public void validateUserRole(UserRole userRole) {
//        AssertsValidator.throwingValidatingError().nullValidate("userRole", userRole);
//        AssertsValidator.throwingValidatingError().nullValidate("Short name", userRole.getShortname());
//        AssertsValidator.throwingValidatingError().nullValidate("Activation status", userRole.getActivationStatus());
//        XcsdExceptionThrowingAssertionsInternal.validateStringMinMax(AssertsValidator.throwingValidatingError(), userRole.getShortname(), "Short name", 0, 35);
//        XcsdExceptionThrowingAssertionsInternal.validateStringMinMax(AssertsValidator.throwingValidatingError(), userRole.getName(), "Name", 0, 50);
        this.validateRoleShortNameUnique(userRole);
    }

    private void validateRoleShortNameUnique(UserRole userRole) {
        List<UserRolePO> userRoles = this.userRolePersister.fetchUserRoles(userRole.getShortname());
        Iterator var3 = userRoles.iterator();

        UserRolePO existingUserRole;
        do {
            if (!var3.hasNext()) {
                return;
            }

            existingUserRole = (UserRolePO)var3.next();
        } while(existingUserRole.getIdentUserRole() == userRole.getIdentUserRole() || !existingUserRole.getShortname().equalsIgnoreCase(userRole.getShortname()));

        throw new AkunValidationException(ErrorMessages.msg("useraccountkernel.user.role.short.name.not.unique",
                new Object[]{userRole.getShortname()}));
    }

    public void validateUserRoleNotInternal(UserRole userRole) {
        UserRolePO dbUserRole = (UserRolePO)this.userRolePersister.findById(userRole.getIdentUserRole());
        if (dbUserRole != null && dbUserRole.isInternal()) {
            throw new AkunValidationException(ErrorMessages.msg("useraccountkernel.user.role.cannot.delete.modified.since.it.is.internal", new Object[]{userRole.getShortname()}));
        }
    }
}

