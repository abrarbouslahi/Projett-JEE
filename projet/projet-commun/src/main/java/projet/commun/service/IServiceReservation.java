package projet.commun.service;

import java.util.List;

import projet.commun.dto.DtoReservation;
import projet.commun.exception.ExceptionValidation;

public interface IServiceReservation {

 
    int inserer(DtoReservation dtoReservation) throws ExceptionValidation;

    
    void modifier(DtoReservation dtoReservation) throws ExceptionValidation;

  
    void supprimer(int idReservation) throws ExceptionValidation;

   
    DtoReservation retrouver(int idReservation);

    // Lister toutes les réservations
    List<DtoReservation> listerTout();
}
