package org.example.biblio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(  "/API/reservations")
public class ReservationController {
    @Autowired
    IReservationService resService;
    @PostMapping("/AddReservation")
    public Reservation addReservation(@RequestBody Reservation r)
    {
        return resService.addReservation(r);

    }
    @GetMapping("/getOne/{id}")
    public Reservation getOne(@PathVariable Long id)
    {
        return resService.getById(id);
    }
    @GetMapping("/getAll")
    public List<Reservation> getAll(){
        return resService.getReservations();
    }

}
