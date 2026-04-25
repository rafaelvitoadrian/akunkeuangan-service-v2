package com.vito.akunkeuangan.service.user;

import com.vito.akunkeuangan.jpa.user.UserPO;

import java.util.List;

public interface IUserService {

//    public UserPO findUserByEmail(String email);

    public boolean authenticateUser(String email, String password);

    public UserPO registerUser(UserPO user);

//    public List countUserByEmail(String email);
}
