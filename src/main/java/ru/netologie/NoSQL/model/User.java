package ru.netologie.NoSQL.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "users")
public class User {
    @Id
    private String id;

    @JsonProperty("name")
    @NotBlank(message = "Поле не может быть пустым")
    @Size(min = 2, max = 30, message = "Не корректная длина имени")
    private String name;

    @JsonProperty("email")
    @Email(message = "Не корректно введен адрес")
    private String email;


    @JsonProperty("age")
    @NotNull
    @Min(value = 10, message = "Возраст слишком мал для сотрудника")
    @Max(value = 90, message = "Не корректный возраст")
    private Integer age;


    public User() {
    }

    public User(String name, String email, Integer age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

