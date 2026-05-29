package web.dao;

import web.model.User;

import java.util.List;

public interface UserDao {
    void add(User user);
    void delete(Long id);
    List<User> listUsers();
    User findById(Long id);
    void update(Long id, User user);
    boolean existsByEmail(String email);
    User findByEmail(String email);

}
