
package com.jayendra.jobportal.repository;
import java.util.List;

import com.jayendra.jobportal.model.User;
public interface UserRepository {

          public User addUser(User user);
          public List<User> getAllTheUsers();
          public User getUserById(Long id);
          public User updateUserById(Long id, User user);
          public void deleteUser(Long id);
  
}
