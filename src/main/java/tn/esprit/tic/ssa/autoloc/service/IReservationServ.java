package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.domain.Reservation;

import java.util.List;

public interface IReservationServ {
    List<Reservation> retrieveAllReservations();
    Reservation addReservation(Reservation c);
    Reservation updateReservation(Reservation c);
    Reservation retrieveReservation(Long idReservation);
    void removeReservation(Long idReservation);
    List<Reservation> addReservations (List<Reservation> reservations);
}
