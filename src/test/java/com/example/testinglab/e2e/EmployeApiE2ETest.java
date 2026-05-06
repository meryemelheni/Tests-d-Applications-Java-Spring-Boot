package com.example.testinglab.e2e;

import com.example.testinglab.dto.EmployeDTO;
import com.example.testinglab.model.Employe;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Pourquoi Testcontainers est préférable à H2 pour tester la persistance ?
 * 
 * Testcontainers permet de tester avec la base de données réelle (ex: PostgreSQL) utilisée en production, 
 * ce qui évite les comportements divergents propres à H2 (types de données, syntaxe SQL spécifique, index).
 * Cela garantit que le code qui passe les tests fonctionnera de la même manière en production.
 * H2 reste approprié pour des tests unitaires rapides ou quand l'environnement n'autorise pas Docker.
 */
class EmployeApiE2ETest extends AbstractIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void parcours_complet_creer_et_recuperer_employe() {
        // 1. Créer un employé
        EmployeDTO dto = new EmployeDTO("Jean Dupont", "Marketing", 3200.0);
        ResponseEntity<Employe> createResponse = restTemplate.postForEntity("/api/employes", dto, Employe.class);
        
        assertThat(createResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Employe created = createResponse.getBody();
        assertThat(created).isNotNull();
        Long id = created.getId();

        // 2. Récupérer l'employé
        ResponseEntity<Employe> getResponse = restTemplate.getForEntity("/api/employes/" + id, Employe.class);
        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResponse.getBody().getNom()).isEqualTo("Jean Dupont");
    }
}
