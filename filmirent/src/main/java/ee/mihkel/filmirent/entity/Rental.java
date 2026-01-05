package ee.mihkel.filmirent.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Rental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double initialFee;
    private double lateFee;

    @JsonBackReference // seda välja ei näidata. muidu tekib lõputu tsükkel (film -> rental -> film -> rental jne)
    @ManyToMany(cascade = CascadeType.PERSIST)
    private List<Film> films;

    //CascadeType.PERSIST --> kui Rental lisatakse, siis ka Filme lisatakse/muudetakse .save()
    //CascadeType.REMOVE -->  kui Rental kustutatakse, siis ka Filme kustutatakse
    //CascadeType.ALL --> mõlemad
}
