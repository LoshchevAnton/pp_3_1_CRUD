package academy.kata.sb_crud.dao;

import academy.kata.sb_crud.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserDao extends JpaRepository<User, Integer> {
    //
}
