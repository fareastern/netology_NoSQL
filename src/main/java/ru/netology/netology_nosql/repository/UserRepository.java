package ru.netology.netology_nosql.repository;

import ru.netology.netology_nosql.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<User, String> {

    List<User> findByName(String name);

    List<User> findByAgeGreaterThan(Integer age);

    List<User> findByAgeBetween(Integer min, Integer max);
}