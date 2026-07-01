package org.example.biblio;

import org.example.biblio.repositories.ReservationRepo;
import org.example.biblio.Reservation;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalDate;
import java.util.stream.Stream;

@SpringBootApplication
public class BiblioApplication {

    public static void main(String[] args) {
        SpringApplication.run(BiblioApplication.class, args);
    }

    // ✅ LE @Bean DOIT ÊTRE ICI (dans la classe, pas dans main)
    @Bean
    ApplicationRunner startReservation(ReservationRepo repo) {
        return args -> {
            Stream.of(
                    new Reservation("Sofia", LocalDate.of(2026, 1, 10), 2L),
                    new Reservation("Ahmed", LocalDate.of(2026, 1, 12), 4L)
            ).forEach(repo::save);

            repo.findAll().forEach(System.out::println);
        };
    }

}
