package ee.mihkel.filmirent.controller;

import ee.mihkel.filmirent.entity.Film;
import ee.mihkel.filmirent.entity.Rental;
import ee.mihkel.filmirent.model.RentalFilm;
import ee.mihkel.filmirent.repository.FilmRepository;
import ee.mihkel.filmirent.repository.RentalRepository;
import ee.mihkel.filmirent.service.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController // Controller --> selle abil saab väline maailm meie rakendusele ligi
public class RentalController {

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private RentalRepository rentalRepository;

    @Autowired
    private RentalService rentalService;

    @GetMapping("rentals")
    public List<Rental> getRentals() {
        return rentalRepository.findAll();
    }

    @PostMapping("start-rental")
    public String startRental(@RequestBody List<RentalFilm> rentalFilms) {
        return rentalService.getRentalInitialFee(rentalFilms);
    }




    @PostMapping("end-rental")
    public String endRental(@RequestBody List<RentalFilm> rentalFilms) {
        return rentalService.getLateFee(rentalFilms);
    }


}
