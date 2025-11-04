package ru.netologie.NoSQL.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.netologie.NoSQL.model.User;

import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepositiry extends MongoRepository<User, String> {


    List<User> findByName(String name);;

    List<User> findByAge(Integer age);

    Optional<User> findById(String id);


}
