package web.service;

import web.model.User;

import java.util.List;

public interface UserService {
    void add(User user);
    void delete(Long id);
    List<User> listUsers();
    User findById(Long id);
    void update(Long id, String firstName, String lastName, String email);
}
