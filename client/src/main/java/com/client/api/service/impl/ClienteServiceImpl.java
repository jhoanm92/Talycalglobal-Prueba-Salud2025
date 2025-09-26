package com.client.api.service.impl;

import com.client.api.dto.ClienteDto;
import com.client.api.enums.ErrorsEnum;
import com.client.api.exception.ModeloNotFoundException;
import com.client.api.mapper.ClientDtoMapper;
import com.client.api.repository.ClienteRepository;
import com.client.api.service.ClienteService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.client.api.util.Util.peek;

@Slf4j
@Service
@AllArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClientDtoMapper clientDtoMapper;

    @Override
    public List<ClienteDto> obtenerCLientes() {

        log.info("Service obtenerCLientes");

        return clienteRepository.findAll().stream()
                .map(clientDtoMapper::toDto)
                .toList();
    }

    @Override
    public ClienteDto obtenerCLientePorDocumento(String numeroDocumento) {

        log.info("Service obtenerCLientePorDocumento numeroDocumento: {}", numeroDocumento);

        return clienteRepository.findByNumeroDocumento(numeroDocumento)
                .map(clientDtoMapper::toDto)
                .orElseThrow(() -> {

                    log.info("Cliente numeroDocumento: {} no encontrado",
                            numeroDocumento);

                    return new ModeloNotFoundException(
                            String.format(
                                    ErrorsEnum.ERROR_CLENTE_DOCUMENTO_NO_ENCONTRADO.getMensaje(),
                                    numeroDocumento));
                });
    }

    @Override
    public ClienteDto obtenerCLientePorDocumentoYTipoDocumento(String numeroDocumento, String tipoDocumento) {

        log.info("Service obtenerCLientePorDocumentoYTipoDocumento numeroDocumento: {}, tipoDocumento {}",
                numeroDocumento,
                tipoDocumento);

        return clienteRepository.findByNumeroDocumentoAndTipoDocumento(numeroDocumento, tipoDocumento)
                .map(clientDtoMapper::toDto)
                .map(peek(cliente -> log.info("Cliente encontrado: {}", cliente)))
                .orElseThrow(() -> {

                    log.info("Cliente numeroDocumento: {}, tipoDocumento {} no encontrado",
                            numeroDocumento,
                            tipoDocumento);

                    return new ModeloNotFoundException(
                            String.format(
                                    ErrorsEnum.ERROR_CLENTE_DOCUMENTO_TIPODOCUMETO_NO_ENCONTRADO.getMensaje(),
                                    numeroDocumento,
                                    tipoDocumento));
                });
    }

}
