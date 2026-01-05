package ee.mihkel.filmirent.repository;

import ee.mihkel.filmirent.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;

 // JpaRepository --> kõikvõimalikud funktsioonid   .findAll   .save   .flush   .findAll(Page)
 // PagingAndSortingRepository --> minimaalsed funktsioonid + kõik Page and Sort funktsioonid
 // CrudRepository --> minimaalsed funktsioonid   .findAll   .save

public interface RentalRepository extends JpaRepository<Rental, Long> {
}
