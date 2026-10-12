package tn.esprit.tic.ssa.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.service.IReservationServ;

import java.util.List;

@RestController
@RequestMapping("/reservation")
@AllArgsConstructor
public class ReservationCont {    IReservationServ reservationServ;

    @GetMapping("/all")
    public String getAllReservations() {
        return reservationServ.retrieveAllReservations().toString();
    }
    @PostMapping("/add")
    public String addReservation(Reservation reservation) {
        return reservationServ.addReservation(reservation).toString();
    }
    @PostMapping("/update")
    public String updateReservation(Reservation reservation) {
        return reservationServ.updateReservation(reservation).toString();
    }
    @GetMapping("/get/{id}")
    public String getReservation(@PathVariable Long id) {
        return reservationServ.retrieveReservation(id).toString();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteReservation(@PathVariable Long id) {
        reservationServ.removeReservation(id);
        return "Reservation with id " + id + " has been deleted.";
    }
    @PostMapping("/addAll")
    public String addReservations(@RequestBody List<Reservation> reservations) {
        return reservationServ.addReservations(reservations).toString();
    }
}
