package com.example.testinglab.service;

import java.time.LocalDate;

public class ReservationService {
    // Calcule le prix total d'un séjour
    // Applique -10% si la durée est >= 7 nuits
    public double calculerPrixTotal(double prixParNuit, int nombreNuits) {
        if (prixParNuit < 0) {
            throw new IllegalArgumentException("Le prix par nuit ne peut pas être négatif");
        }
        double total = prixParNuit * nombreNuits;
        if (nombreNuits >= 7) {
            total = total * 0.9;
        }
        return total;
    }

    public boolean verifierDisponibilite(LocalDate debut, LocalDate fin) {
        if (debut == null || fin == null) {
            throw new IllegalArgumentException("Les dates ne peuvent pas être nulles");
        }
        return true; // Simulation
    }

    public String genererCodeConfirmation() {
        long randomNum = (long) (Math.random() * 900000L) + 100000L;
        return "HOTEL-" + randomNum;
    }
}
