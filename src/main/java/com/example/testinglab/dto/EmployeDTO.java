package com.example.testinglab.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDTO {
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
    
    private String departement;
    
    @Min(value = 1, message = "Le salaire doit être supérieur à 0")
    private double salaire;
}
