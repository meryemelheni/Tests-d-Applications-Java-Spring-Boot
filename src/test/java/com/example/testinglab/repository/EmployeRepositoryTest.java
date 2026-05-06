package com.example.testinglab.repository;

import com.example.testinglab.model.Employe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class EmployeRepositoryTest {

    @Autowired
    private EmployeRepository repository;

    @BeforeEach
    void setUp() {
        repository.save(new Employe("Salah", "Informatique", 3500.0));
        repository.save(new Employe("Eya", "RH", 2800.0));
        repository.save(new Employe("Amar", "Informatique", 4200.0));
    }

    @Test
    void findByDepartement_devrait_retourner_employes_du_departement() {
        List<Employe> results = repository.findByDepartement("Informatique");
        
        assertThat(results).hasSize(2);
        assertThat(results).extracting(Employe::getNom)
                .containsExactlyInAnyOrder("Salah", "Amar");
    }

    @Test
    void findBySalaireSuperieurA_devrait_filtrer_selon_le_seuil() {
        List<Employe> results = repository.findBySalaireSuperieurA(3000.0);
        
        assertThat(results).hasSize(2);
        assertThat(results).extracting(Employe::getNom)
                .containsExactlyInAnyOrder("Salah", "Amar");
        assertThat(results).extracting(Employe::getNom)
                .doesNotContain("Eya");
    }

    @Test
    void findByDepartement_cas_vide_devrait_retourner_liste_vide() {
        List<Employe> results = repository.findByDepartement("Comptabilité");
        assertThat(results).isEmpty();
    }
}
