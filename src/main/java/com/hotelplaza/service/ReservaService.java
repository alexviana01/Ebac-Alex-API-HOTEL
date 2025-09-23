package com.hotelplaza.service;

import com.hotelplaza.repository.QuartoRepository;
import org.springframework.stereotype.Service; // Importe!
// ... outros imports

@Service // Adicione esta linha
public class ReservaService {

    private final QuartoRepository quartoRepository;

    // O Spring vai precisar de um construtor para injetar a dependência
    public ReservaService(QuartoRepository quartoRepository) {
        this.quartoRepository = quartoRepository;
    }

    // ... resto do código ...
}