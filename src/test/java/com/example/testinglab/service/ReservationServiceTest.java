package com.example.testinglab.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReservationServiceTest {
    ReservationService service;

    @BeforeEach
    void setUp() {
        service = new ReservationService();
    }

    @Test
    @DisplayName("Séjour de 3 nuits sans remise → prix plein")
    void calculerPrixTotal_sejour_court_devrait_appliquer_prix_plein() {
        double prix = service.calculerPrixTotal(100.0, 3);
        assertThat(prix).isEqualTo(300.0);
    }

    @Test
    @DisplayName("Séjour de 7 nuits → remise de 10%")
    void calculerPrixTotal_sejour_long_devrait_appliquer_remise() {
        double prix = service.calculerPrixTotal(100.0, 7);
        assertThat(prix).isEqualTo(630.0);
    }

    @Test
    @DisplayName("Prix par nuit négatif → IllegalArgumentException")
    void calculerPrixTotal_prix_negatif_devrait_lancer_exception() {
        assertThrows(IllegalArgumentException.class, () -> 
            service.calculerPrixTotal(-10.0, 3)
        );
    }

    @Test
    @DisplayName("Vérifier disponibilité avec dates valides")
    void verifierDisponibilite_dates_valides_devrait_retourner_true() {
        boolean dispo = service.verifierDisponibilite(LocalDate.now(), LocalDate.now().plusDays(1));
        assertThat(dispo).isTrue();
    }

    @Test
    @DisplayName("Vérifier disponibilité avec date nulle → exception")
    void verifierDisponibilite_date_nulle_devrait_lancer_exception() {
        assertThrows(IllegalArgumentException.class, () -> 
            service.verifierDisponibilite(null, LocalDate.now())
        );
    }

    @Test
    @DisplayName("Générer code confirmation → format correct")
    void genererCodeConfirmation_devrait_respecter_format() {
        String code = service.genererCodeConfirmation();
        assertThat(code).startsWith("HOTEL-");
        assertThat(code).hasSize(12);
        assertThat(code.substring(6)).matches("\\d{6}");
    }
}
