package com.vito.akunkeuangan.service.security;

import com.vito.akunkeuangan.convert.users.PermissionProfileConverter;
import com.vito.akunkeuangan.jpa.security.PermissionProfilePO;
import com.vito.akunkeuangan.jpa.security.PermissionProfilePersister;
import com.vito.akunkeuangan.model.resolvers.BeanAssemblerFactory;
import com.vito.akunkeuangan.model.security.PermissionProfile;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class PermissionProfileService {
    @Autowired
    private BeanAssemblerFactory beanAssemblerFactory;
    @Autowired
    private PermissionProfileConverter converter;
    @Autowired
    private PermissionProfilePersister permissionProfilePersister;
    @Generated
    private static final Logger log = LoggerFactory.getLogger(PermissionProfileService.class);
    public PermissionProfile createPermissionProfile(PermissionProfilePO permissionProfile) {
        this.converter.resolveAll(permissionProfile);
        log.info("PermissionProfile:{} persisted, Ident: {}", permissionProfile.getName(), permissionProfile.getIdentPermissionProfile());
        PermissionProfilePO profile = this.permissionProfilePersister.createPermissionProfile(permissionProfile);
        return (PermissionProfile)this.beanAssemblerFactory.newInstance(3).assemble(profile, 0);
    }

    public PermissionProfile updatePermissionProfile( PermissionProfilePO permissionProfile) {
        this.converter.resolveAll(permissionProfile);
        log.info("PermissionProfile:{} updated, Ident: {}", permissionProfile.getName(), permissionProfile.getIdentPermissionProfile());
        PermissionProfilePO profile = this.permissionProfilePersister.updatePermissionProfile(permissionProfile);
        return (PermissionProfile)this.beanAssemblerFactory.newInstance(3).assemble(profile, 0);
    }

    public PermissionProfile deactivatePermissionProfile(PermissionProfilePO permissionProfile) {
        this.converter.resolveAll(permissionProfile);
        permissionProfile.setDeactivationDate(LocalDate.now());
        log.info("PermissionProfile:{} deactivated, Ident: {}, deactivation date:{}",
                new Object[]{permissionProfile.getName(), permissionProfile.getIdentPermissionProfile(), LocalDate.now()});
        return (PermissionProfile)this.beanAssemblerFactory.newInstance(3).assemble(this.permissionProfilePersister.updatePermissionProfile(permissionProfile), 0);
    }
}
