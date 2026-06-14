package br.com.hospital.controller;

import br.com.hospital.dto.ConsultaRequest;
import br.com.hospital.dto.ConsultaResponse;
import br.com.hospital.service.ConsultaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consultas")
@RequiredArgsConstructor
public class ConsultaController {

    private final ConsultaService consultaService;

    @PostMapping
    public ResponseEntity<ConsultaResponse> cadastrar(@RequestBody @Valid ConsultaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consultaService.cadastrar(request));
    }
}