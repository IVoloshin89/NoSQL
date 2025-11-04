package ru.netologie.NoSQL.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.netologie.NoSQL.model.User;
import ru.netologie.NoSQL.repository.UserRepositiry;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepositiry userRepositiry;

    //сохрание нового пользователя
    public User save(User user){
        return userRepositiry.save(user);
    }

    //вывод всех пользователей
    public List<User> getAll (){
        return userRepositiry.findAll();
    }

    public List<User> getByName(String name){
        return userRepositiry.findByName(name);
    }

    public List<User> getByAge(Integer age){
        return userRepositiry.findByAge(age);
    }

    public User findById(String id){
        User userResult = userRepositiry.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return userResult;
    }

    public User updateUser(String id, User userNew){
        User userFind = this.findById(id);

        userFind.setName(userNew.getName());
        userFind.setEmail(userNew.getEmail());
        userFind.setAge(userNew.getAge());
        return userRepositiry.save(userFind);
    }

    public void deleteUser (String id){
        User userDelete = this.findById(id);

        userRepositiry.deleteById(id);

    }

}
