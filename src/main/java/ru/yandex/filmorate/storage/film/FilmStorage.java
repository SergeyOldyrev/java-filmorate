package ru.yandex.filmorate.storage.film;

import ru.yandex.practicum.filmorate.model.Film;

import java.util.List;

public interface FilmStorage {
    Film save(Film film);
    Film getById(int id);
    boolean delete(int id);
    List<Film> findFilms();
}