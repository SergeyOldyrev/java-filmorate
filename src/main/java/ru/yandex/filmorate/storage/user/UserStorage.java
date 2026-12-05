package ru.yandex.filmorate.storage.user;

import ru.yandex.practicum.filmorate.model.User;

import java.util.List;

public interface UserStorage {
    User create(User user);
    User update(User user);
    User getById(Long id);
    List<User> getAll();
    void delete(Long id);

    // Методы для работы с друзьями
    void addFriend(Long userId, Long friendId);
    void removeFriend(Long userId, Long friendId);
    List<Long> getFriends(Long userId);
    boolean isFriend(Long userId, Long friendId);
}