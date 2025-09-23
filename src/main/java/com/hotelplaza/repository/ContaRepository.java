package com.hotelplaza.repository;

import org.springframework.stereotype.Repository; // Importe!
// ... outros imports

@Repository // Adicione esta linha
public class ContaRepository implements QuartoRepository {
    // ... resto do código ...
}