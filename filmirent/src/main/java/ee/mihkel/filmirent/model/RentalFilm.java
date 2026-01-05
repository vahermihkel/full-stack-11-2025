package ee.mihkel.filmirent.model;

import lombok.Data;

@Data
public class RentalFilm {
    private Long filmId;
    private int rentedDays;
}
