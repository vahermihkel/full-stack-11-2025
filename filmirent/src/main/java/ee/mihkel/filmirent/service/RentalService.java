package ee.mihkel.filmirent.service;

import ee.mihkel.filmirent.entity.Film;
import ee.mihkel.filmirent.entity.Rental;
import ee.mihkel.filmirent.model.RentalFilm;
import ee.mihkel.filmirent.repository.FilmRepository;
import ee.mihkel.filmirent.repository.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RentalService {

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private RentalRepository rentalRepository;

    private double PREMIUM_PRICE = 4;
    private double BASIC_PRICE = 3;


    public String getRentalInitialFee(List<RentalFilm> rentalFilms) {
        Rental rental = new Rental();
//        Rental dbRental = rentalRepository.save(rental);

        List<Film> filmsToBeRented = new ArrayList<>();

        double sum = 0;
        // rentalFilm ---> mis saadab päringu tegija
        for (RentalFilm rentalFilm : rentalFilms) {
            Film film = getFilm(rentalFilm);

            film.setDays(rentalFilm.getRentedDays());
            film.setRental(rental);

            sum += calculateFilmFee(rentalFilm, film);
            //filmRepository.save(film);
            filmsToBeRented.add(film);
        }

        saveRental(rental, filmsToBeRented, sum);
        return "Total initial fee: " + sum;
    }

    private void saveRental(Rental rental, List<Film> filmsToBeRented, double sum) {
        rental.setFilms(filmsToBeRented);
        rental.setLateFee(0);
        rental.setInitialFee(sum);
        rentalRepository.save(rental);
    }

    private Film getFilm(RentalFilm rentalFilm) {
        if (rentalFilm.getRentedDays() <= 0) {
            throw new RuntimeException("Cannot rent for 0 days or less");
        }
        // film ---> andmebaasis olev film
        Film film = filmRepository.findById(rentalFilm.getFilmId()).orElseThrow();
        if (film.getDays() > 0) {
            throw new RuntimeException("Film already rented");
        }
        return film;
    }

    private double calculateFilmFee(RentalFilm rentalFilm, Film film) {
        switch (film.getType()) {
            case NEW -> {
                return rentalFilm.getRentedDays() * PREMIUM_PRICE;
            }
            case REGULAR -> {
                if (rentalFilm.getRentedDays() <= 3) {
                    return BASIC_PRICE;
                } else {
                    return BASIC_PRICE + (rentalFilm.getRentedDays()-3) * BASIC_PRICE;
                }
            }
            case OLD -> {
                if (rentalFilm.getRentedDays() <= 5) {
                    return BASIC_PRICE;
                } else {
                    return BASIC_PRICE + (rentalFilm.getRentedDays()-5) * BASIC_PRICE;
                }
            }
        }
        return 0;
    }

    public String getLateFee(List<RentalFilm> rentalFilms) {
        //        Rental rental = rentalRepository.findById(rentalId).orElseThrow();

        double sum = 0;

        // TODO: Timestamp tagasi toomiseks
        for (RentalFilm rentalFilm : rentalFilms) {
            Film film = getDbFilm(rentalFilm);
            Rental rental = film.getRental();
            int daysLate = rentalFilm.getRentedDays() - film.getDays();
            if (daysLate > 0) {
                sum += getFilmLateFee(film, rental, daysLate);
            }

            film.setDays(0);
            film.setRental(null);
            rentalRepository.save(rental); // CascadeType.PERSIST teeb salvestusi
        }

        return "Total late charge: " + sum;
    }

    private Film getDbFilm(RentalFilm rentalFilm) {
        if (rentalFilm.getRentedDays() <= 0) {
            throw new RuntimeException("Cannot have been rented for 0 days or less");
        }
        Film film = filmRepository.findById(rentalFilm.getFilmId()).orElseThrow();
        if (film.getDays() == 0 || film.getRental() == null) {
            throw new RuntimeException("Film not rented");
        }
        return film;
    }

    private double getFilmLateFee(Film film, Rental rental, int daysLate) {
        switch (film.getType()) {
            case NEW -> {
                double filmFee = rental.getLateFee() + daysLate * PREMIUM_PRICE;
                rental.setLateFee(filmFee);
                return filmFee;
            }
            case REGULAR, OLD -> {
                double filmFee = rental.getLateFee() + daysLate * BASIC_PRICE;
                rental.setLateFee(filmFee);
                return filmFee;
            }
        }
        return 0;
    }
}
