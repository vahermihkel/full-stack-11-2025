package ee.mihkel.filmirent.repository;

import ee.mihkel.filmirent.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FilmRepository extends JpaRepository<Film,Long> {
//    List<Film> findAllByDaysEquals(int days);

    // SELECT * FROM films WHERE days = 0
    List<Film> findByDays(int days);

//    @Query("SELECT p from Film as")
//    List<Film> leiaFilmidPaevadeJargi(int days);
}
