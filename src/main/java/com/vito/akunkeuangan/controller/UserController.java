package com.vito.akunkeuangan.controller;

import com.sun.istack.NotNull;
import com.vito.akunkeuangan.convert.users.PermissionProfileConverter;
import com.vito.akunkeuangan.convert.users.UsersConverter;
import com.vito.akunkeuangan.jpa.AbstractEntityJPAPersister;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import com.vito.akunkeuangan.model.resolvers.BeanAssemblerFactory;
import com.vito.akunkeuangan.model.security.*;
import com.vito.akunkeuangan.model.users.ChangePassword;
import com.vito.akunkeuangan.model.users.Users;
import com.vito.akunkeuangan.model.util.assembler.IBeanAssembler;
import com.vito.akunkeuangan.service.security.PermissionProfileService;
import com.vito.akunkeuangan.service.user.IUserService;
import com.vito.akunkeuangan.service.user.UserService;
import com.vito.akunkeuangan.token.SecurityUtil;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.security.Key;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v2/user")
public class UserController {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;
    @Autowired
    private UsersConverter usersConverter;
    @Autowired
    private UserPersister userPersister;
    @Autowired
    private BeanAssemblerFactory beanAssemblerFactory;
    @Autowired
    private PermissionProfileService permissionProfileService;
    @Autowired
    private PermissionProfileConverter converter;
    @GetMapping
    public Users[] getAll() {
        UserPO[] userPO = userService.fetchAllUsers();
        Users[] res = new Users[userPO.length];
        IBeanAssembler assembler = this.beanAssemblerFactory.newInstance(4);
        for(int i = 0; i < userPO.length; ++i) {
            UserPO userAccount = userPO[i];
            res[i] = (Users)assembler.assemble(userAccount, 0);
        }
        return res;
    }
    @GetMapping(value = "/{id}")
    public Users getById(@PathVariable Long id) {
        UserPO userPO = userPersister.findById(id);
        return (Users)this.beanAssemblerFactory.newInstance(4).assemble(userPO, 0);
    }
    @PostMapping
    public  Users saveUser(@RequestBody Users user) {
        UserPO userPO = this.userService.createUser(this.usersConverter.convert(user));
        return (Users)this.beanAssemblerFactory.newInstance(4).assemble(userPO, 0);
    }
    @PutMapping
    public Users update(@RequestBody Users request) {
        UserPO userPO = usersConverter.convert(request);
        userPO = userService.updateUser(userPO);;
        return (Users)this.beanAssemblerFactory.newInstance(4).assemble(userPO, 0);
    }
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id) {
        boolean hasil =userPersister.deleteUsers(id);
        if (hasil){
            return ResponseEntity.ok(hasil);
        }else{
            return ResponseEntity.internalServerError().build();
        }
    }
    @PostMapping("/create-permission-profile")
    public PermissionProfile createPermissionProfile(PermissionProfile permissionProfile)  {
        return this.permissionProfileService.createPermissionProfile(this.converter.convert(permissionProfile));
    }
    @PutMapping("/update-permission-profile")
    public PermissionProfile updatePermissionProfile(PermissionProfile permissionProfile)  {
        return this.permissionProfileService.updatePermissionProfile(this.converter.convert(permissionProfile));
    }
    @PostMapping("/deactivate-permission-profile")
    public PermissionProfile deactivatePermissionProfile(PermissionProfile permissionProfile) {
        return this.permissionProfileService.deactivatePermissionProfile(this.converter.convert(permissionProfile));
    }
    @GetMapping("/getUserRoles/{shortName}")
    public UserRole[] fetchUserRoles(@PathVariable String shortName)  {
        return this.userService.fetchUserRoles(shortName);
    }

    @GetMapping("/getAllPermissionFunctions")
    public UserRoleFunction[] getAllPermissionFunctions() {
        return this.userService.getAllPermissionFunctions();
    }
    @GetMapping("/fetchPoAUserRoles")
    public UserRole[] fetchPoAUserRoles() {
        return this.userService.fetchPoAUserRoles();
    }

    @GetMapping("/fetchUserRoles")
    public UserRole[] fetchUserRoles() {
        return this.userService.fetchUserRoles();
    }
    @PostMapping("/create-user-role")
    public UserRole createUserRole(UserRole userRole)  {
        return this.userService.createUserRole(userRole);
    }
    @PutMapping("/update-user-role")
    public UserRole updateUserRole(UserRole userRole) {
        return this.userService.updateUserRole(userRole);
    }
    @DeleteMapping("/delete-user-role")
    public void deleteUserRole(UserRole userRole)  {
        this.userService.deleteUserRole(userRole);
    }

    @GetMapping("/getAuthLevels")
    public AuthLevel[] getAuthLevels() {
        return this.userService.getAuthLevels();
    }
    @GetMapping("/getAccessLevels")
    public AccessLevel[] getAccessLevels()  {
        return this.userService.getAccessLevels();
    }
    @GetMapping("/fetchAuthorizedPermissionProfiles")
    public PermissionProfile[] fetchAuthorizedPermissionProfiles() {
        return this.userService.fetchPermissionProfilesFromAuthorizedUser();
    }
}
