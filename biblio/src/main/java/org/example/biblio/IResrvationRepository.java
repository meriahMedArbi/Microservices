package org.example.biblio;


import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IResrvationRepository extends CrudRepository<Reservation, Long> {
}
