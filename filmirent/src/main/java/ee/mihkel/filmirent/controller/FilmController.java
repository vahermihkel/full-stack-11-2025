package ee.mihkel.filmirent.controller;

import ee.mihkel.filmirent.entity.Film;
import ee.mihkel.filmirent.entity.FilmType;
import ee.mihkel.filmirent.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class FilmController {

    @Autowired
    private FilmRepository filmRepository;

    @GetMapping("films")
    public List<Film> getFilms() {
        return filmRepository.findAll();
    }

    @PostMapping("films")
    public List<Film> saveFilm(@RequestBody Film film) {
        if (film.getId() != null) {
            throw new RuntimeException("Cannot add with Id!");
        }
        film.setDays(0);
        filmRepository.save(film);
        return filmRepository.findAll();
    }

    // localhost:/8080/films/1
    @DeleteMapping("films/{id}")
    public List<Film> deleteFilmById(@PathVariable Long id) {
        filmRepository.deleteById(id);
        return filmRepository.findAll();
    }

    // localhost:/8080/films?id=1
//    @DeleteMapping("films")
//    public List<Film> deleteFilm(@RequestParam Long id) {
//        filmRepository.deleteById(id);
//        return filmRepository.findAll();
//    }

    // @PutMapping - selles päringus saan muuta kõiki välju
    // @PatchMapping - selles päringus saan muuta ühte kindlat välja
    @PatchMapping("films")
    public List<Film> updateFilm(@RequestParam Long filmId, @RequestParam FilmType newType) {
        Film film = filmRepository.findById(filmId).orElse(null);
        if (film == null) {
            throw new RuntimeException("Cannot update: ID is not correct!");
        }
        film.setType(newType);
        filmRepository.save(film);
        return filmRepository.findAll();
    }

    @GetMapping("films/available")
    public List<Film> getAvailableFilms() {
        return filmRepository.findByDays(0);
    }
}
