package com.client.api.controller;

import com.client.api.dto.ClienteDto;
import com.client.api.enums.TipoDocumentoEnum;
import com.client.api.service.ClienteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteCntroller {

    private final ClienteService clienteService;

    @GetMapping()
    public ResponseEntity<List<ClienteDto>> obtenerCLientes() {

        log.info("REST - obtenerCLientes");

        return ResponseEntity.ok(clienteService.obtenerCLientes());
    }

    @GetMapping("/tipo-documento/{tipoDocumento}/numero-documento/{numeroDocumento}")
    public ResponseEntity<ClienteDto> obtenerCLientePorDocumentoYTipoDocumento(
            @PathVariable("tipoDocumento") TipoDocumentoEnum tipoDocumento,
            @PathVariable("numeroDocumento") String numeroDocumento) {

        log.info("REST - obtenerCLientePorDocumentoYTipoDocumento tipoDocumento: {}, numeroDocumento: {}",
                tipoDocumento,
                numeroDocumento);

        return ResponseEntity.ok(clienteService.obtenerCLientePorDocumentoYTipoDocumento(numeroDocumento,
                tipoDocumento.name()));
    }

    @GetMapping("/numero-documento/{numeroDocumento}")
    public ResponseEntity<ClienteDto> obtenerCLientePorDocumento(@PathVariable("numeroDocumento") String numeroDocumento) {

        log.info("REST - obtenerCLientePorDocumentoYTipoDocumento numeroDocumento: {}", numeroDocumento);

        return ResponseEntity.ok(clienteService.obtenerCLientePorDocumento(numeroDocumento));
    }


}
