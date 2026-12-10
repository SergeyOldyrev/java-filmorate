package ru.yandex.filmorate.storage.user;

import javassist.NotFoundException;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.model.User;

import java.util.List;

@Component
public class InMemoryUserStorage implements UserStorage {


    @Override
    public void addFriend(Long userId, Long friendId) {
        User user = getById(userId);
        User friend = getById(friendId);
        if (user == null || friend == null) {
            try {
                throw new NotFoundException("Пользователь или друг не найден");
            } catch (NotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        if (!user.getFriends().contains(friendId)) {
            user.getFriends().add(friendId);
        }
    }

    @Override
    public void removeFriend(Long userId, Long friendId) {

    }

    @Override
    public List<Long> getFriends(Long userId) {
        return null;
    }

    @Override
    public boolean isFriend(Long userId, Long friendId) {
        return false;
    }

    @Override
    public User create(User user) {
        return null;
    }

    @Override
    public User update(User user) {
        return null;
    }

    public User getById(Long id) {
        return null;
    }

    @Override
    public List<User> getAll() {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
