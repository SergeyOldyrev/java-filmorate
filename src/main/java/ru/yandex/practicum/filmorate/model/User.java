package ru.yandex.practicum.filmorate.model;

import jakarta.validation.constraints.Email;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * User.
 */
@Data
public class User {
    private Long id;
    @Email(message = "Некорректный email")
    private String email;
    private String login;
    private String name;
    private LocalDate birthday;

    private List<Long> friends = new ArrayList<>(); // список ID друзей

}