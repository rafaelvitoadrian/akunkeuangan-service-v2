package com.vito.akunkeuangan.controller;

import com.sun.istack.NotNull;
import com.vito.akunkeuangan.convert.users.UsersConverter;
import com.vito.akunkeuangan.jpa.AbstractEntityJPAPersister;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import com.vito.akunkeuangan.model.users.ChangePassword;
import com.vito.akunkeuangan.model.users.Users;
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
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll() {
        Map<String, Object> response = new HashMap<>();
        response.put("data", userService.fetchAllUsers());

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/{id}")
    public UserPO getById(@PathVariable Long id) {
        return userPersister.findById(id);
    }

    @PostMapping
    public  ResponseEntity<Object> saveUser(@RequestBody Users user) {
        return ResponseEntity.ok(this.userService.createUser(this.usersConverter.convert(user)));
    }

    @PostMapping("/change-password")
    public  ResponseEntity<Object> changePassword(@RequestBody ChangePassword user) {
        return ResponseEntity.ok(this.userService.changePassword(user.getIdentUser(),user.getNewPassword()));
    }

    @PutMapping
    public ResponseEntity<Object> update(@RequestBody Users request) {
        UserPO hasil = usersConverter.convert(request);
        hasil = userService.updateUser(hasil);
        return ResponseEntity.ok(hasil);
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
}
