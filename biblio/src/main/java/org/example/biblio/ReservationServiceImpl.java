package org.example.biblio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationServiceImpl implements IReservationService{
    @Autowired
    IResrvationRepository reservRepo;
    @Override
    public Reservation addReservation(Reservation r) {
        return reservRepo.save(r);
    }

    @Override
    public List<Reservation> getReservations() {
        return (List<Reservation>) reservRepo.findAll();
    }

    @Override
    public Reservation getById(Long id) {
        Reservation r = reservRepo.findById(id).orElse(null);
        return reservRepo.findById(id).orElse(null);
    }
}
