package com.example.testinglab.service;

import com.example.testinglab.model.Employe;
import com.example.testinglab.dto.EmployeDTO;
import java.util.List;
import java.util.Optional;

public interface EmployeService {
    List<Employe> listerTous();
    Optional<Employe> trouverParId(Long id);
    Employe creer(EmployeDTO dto);
}
