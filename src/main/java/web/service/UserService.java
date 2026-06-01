package web.service;

import web.model.User;

import java.util.List;

public interface UserService {
    void add(User user);
    boolean existsByEmail(String email);
    void delete(Long id);
    User findByEmail(String email);
    List<User> listUsers();
    User findById(Long id);
    void update(Long id, User user);
}
