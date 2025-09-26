package com.client.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorsEnum {

    ERROR_CLENTE_DOCUMENTO_NO_ENCONTRADO("Cliente no encontrado con numeroDocumento: %s"),
    ERROR_CLENTE_DOCUMENTO_TIPODOCUMETO_NO_ENCONTRADO("""
            Cliente no encontrado con numeroDocumento: %s y tipoDocumento: %s""");

    private final String mensaje;
}
