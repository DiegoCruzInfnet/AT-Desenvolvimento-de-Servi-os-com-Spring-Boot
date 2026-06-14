package br.com.hospital.controller;

import br.com.hospital.dto.MedicoRequest;
import br.com.hospital.dto.MedicoResponse;
import br.com.hospital.service.MedicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
@RequiredArgsConstructor
public class MedicoController {

    private final MedicoService medicoService;

    @PostMapping
    public ResponseEntity<MedicoResponse> cadastrar(@RequestBody @Valid MedicoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(medicoService.cadastrar(request));
    }

    @GetMapping
    public ResponseEntity<List<MedicoResponse>> listar() {
        return ResponseEntity.ok(medicoService.listar());
    }

    @GetMapping("/ranking")
    public ResponseEntity<List<MedicoResponse>> listarPorQuantidadeDeConsultas() {
        return ResponseEntity.ok(medicoService.listarPorQuantidadeDeConsultas());
    }
}