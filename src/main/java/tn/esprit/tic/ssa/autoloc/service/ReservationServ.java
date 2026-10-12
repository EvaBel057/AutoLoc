package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.domain.Reservation;
import tn.esprit.tic.ssa.autoloc.repository.ReservationRepo;

import java.util.List;
@AllArgsConstructor
@Service
public class ReservationServ implements IReservationServ{
    ReservationRepo reservationRepo;
    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepo.findAll();
    }

    @Override
    public Reservation addReservation(Reservation c) {
        return reservationRepo.save(c);
    }

    @Override
    public Reservation updateReservation(Reservation c) {
        return reservationRepo.save(c);
    }
    @Override
    public Reservation retrieveReservation(Long idReservation) {
        return reservationRepo.findById(idReservation).orElse(null);
    }

    @Override
    public void removeReservation(Long idReservation) {
        reservationRepo.deleteById(idReservation);
    }

    @Override
    public List<Reservation> addReservations(List<Reservation> reservations) {
        return reservationRepo.saveAll(reservations);
    }
}
