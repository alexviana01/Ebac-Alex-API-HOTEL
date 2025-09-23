package com.hotelplaza.controller;

import com.hotelplaza.model.Quarto;
import com.hotelplaza.service.ReservaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas") // Todos os endpoints aqui começarão com /reservas
public class ReservaController {

    private final ReservaService reservaService;

    // Injeção de Dependência pelo Spring
    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    // Endpoint para ver o relatório de ocupação
    // Acessível via GET http://localhost:8080/reservas/ocupacao
    @GetMapping("/ocupacao")
    public ResponseEntity<List<Quarto>> getRelatorioOcupacao() {
        List<Quarto> quartosOcupados = reservaService.relatorioOcupacao();
        return ResponseEntity.ok(quartosOcupados);
    }

    // Endpoint para fazer um check-in
    // Acessível via POST http://localhost:8080/reservas/checkin
    // Os dados do check-in virão no corpo da requisição
    @PostMapping("/checkin")
    public ResponseEntity<Quarto> fazerCheckIn(@RequestBody CheckInRequestDTO request) {
        Quarto quarto = reservaService.realizarCheckIn(
                request.nomeHospede(),
                request.emailHospede(),
                request.numeroQuarto(),
                request.depositoInicial()
        );
        return ResponseEntity.ok(quarto);
    }

    // DTO (Data Transfer Object) para representar os dados da requisição de check-in
    public record CheckInRequestDTO(String nomeHospede, String emailHospede, int numeroQuarto, double depositoInicial) {}
}