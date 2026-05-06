package com.example.testinglab.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Facture {
    private Client client;
    private double montant;
}
