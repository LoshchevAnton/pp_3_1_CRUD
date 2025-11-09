package academy.kata.sb_crud.service;

import academy.kata.sb_crud.model.User;

import java.util.List;

public interface UserService {
    User add(User user);
    void update(User user);
    void delete(User user);
    List<User> getAll();
    User getUserById(Integer id);
}
