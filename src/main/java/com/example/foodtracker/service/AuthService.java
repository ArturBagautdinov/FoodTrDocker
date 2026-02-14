package com.example.foodtracker.service;
import com.example.foodtracker.dao.UserDao;
import com.example.foodtracker.dao.jdbc.UserDaoJdbc;
import com.example.foodtracker.model.User;
import org.mindrot.jbcrypt.BCrypt;
import java.util.Optional;
public class AuthService {
  private final UserDao userDao = new UserDaoJdbc();
  public Optional<User> authenticate(String email, String password){
    return userDao.findByEmail(email).filter(u -> BCrypt.checkpw(password, u.getPasswordHash()));
  }
  public int register(User u, String rawPassword){
    u.setRole("USER");
    u.setPasswordHash(BCrypt.hashpw(rawPassword, BCrypt.gensalt()));
    return userDao.create(u);
  }
  public Optional<User> findByEmail(String email) {
    return userDao.findByEmail(email);
  }
}
