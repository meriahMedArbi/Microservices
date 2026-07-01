package org.example.biblio;

import java.util.List;

public interface IReservationService {
    public Reservation addReservation(Reservation r);
    public List<Reservation> getReservations();
    public Reservation getById(Long id);
}
