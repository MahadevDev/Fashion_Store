package com.fashion_store.dao;

import com.fashion_store.model.User;
import java.util.List;

public interface UserDAO {

    boolean insertUser(User user);

    User getUserById(int id);

    User getUserByEmail(String email);

    User login(String email, String password);

    List<User> getAllUsers();

    List<User> searchUsersByName(String name);

    boolean updateUser(User user);

    boolean deleteUser(int id);
   
    // 🔥 NEW METHODS (IMPORTANT ADDITIONS)

    boolean updatePassword(int userId, String newPassword);

    boolean isEmailExists(String email);

    String getUserPhoneById(int userId);
    boolean updateUserStatus(int userId, boolean active);
}