package com.client.api.service;

import com.client.api.dto.ClienteDto;

import java.util.List;

public interface ClienteService {

    List<ClienteDto> obtenerCLientes();
    ClienteDto obtenerCLientePorDocumento(String numeroDocumento);
    ClienteDto obtenerCLientePorDocumentoYTipoDocumento(String numeroDocumento, String tipoDocumento);
}
