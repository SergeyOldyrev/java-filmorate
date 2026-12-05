package ru.yandex.filmorate.storage.user;

import javassist.NotFoundException;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.model.User;

@Component
public class InMemoryUserStorage {

    @Override
    public void addFriend(Long userId, Long friendId) throws NotFoundException {
        User user = getById(userId);
        User friend = getById(friendId);
        if (user == null || friend == null) {
            throw new NotFoundException("Пользователь или друг не найден");
        }
        if (!user.getFriends().contains(friendId)) {
            user.getFriends().add(friendId);
        }
    }
}
