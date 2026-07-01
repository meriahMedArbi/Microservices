package org.example.biblio;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clientName;
    @Temporal(TemporalType.DATE)
    private LocalDate reservationDate;

    private Long numberOfSeats;


    public Reservation() {
        super();
    }

    public Reservation(String clientName, LocalDate reservationDate, Long numberOfSeats) {
        this.clientName = clientName;
        this.reservationDate= reservationDate;
        this.numberOfSeats = numberOfSeats;
    }
    // getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }

    public LocalDate getReservationDate() { return reservationDate; }
    public void setReservationDate(LocalDate reservationDate) { this.reservationDate = reservationDate; }

    public Long getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(Long numberOfSeats) { this.numberOfSeats = numberOfSeats; }
}
