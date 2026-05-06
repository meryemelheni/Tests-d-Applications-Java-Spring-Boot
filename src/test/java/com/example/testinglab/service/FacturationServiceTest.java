package com.example.testinglab.service;

import com.example.testinglab.exception.ClientNotFoundException;
import com.example.testinglab.model.Client;
import com.example.testinglab.model.Facture;
import com.example.testinglab.repository.ClientRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FacturationServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private FacturationService facturationService;

    @Test
    @DisplayName("Cas nominal : génération de facture et envoi email")
    void genererFacture_cas_nominal_devrait_creer_facture_et_notifier() {
        // Arrange
        Long clientId = 1L;
        double montant = 250.0;
        Client mockClient = new Client(clientId, "Acme Corp", "contact@acme.com");
        when(clientRepository.findById(clientId)).thenReturn(Optional.of(mockClient));

        // Act
        Facture result = facturationService.genererFacture(clientId, montant);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getMontant()).isEqualTo(montant);
        assertThat(result.getClient()).isEqualTo(mockClient);

        // Verification des interactions
        verify(notificationService, times(1))
                .envoyerEmail("contact@acme.com", "Votre facture : 250.0€");
    }

    @Test
    @DisplayName("Cas d'erreur : client introuvable")
    void genererFacture_client_inconnu_devrait_lancer_exception() {
        // Arrange
        Long clientId = 99L;
        when(clientRepository.findById(clientId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ClientNotFoundException.class, () -> 
            facturationService.genererFacture(clientId, 100.0)
        );

        // Verification : l'email n'est jamais envoyé
        verify(notificationService, never()).envoyerEmail(anyString(), anyString());
    }
}
