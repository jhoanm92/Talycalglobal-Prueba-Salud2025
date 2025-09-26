package com.client.api.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TipoDocumentoEnum {

    C(1),
    P(2);

    private final int idTipoDocumento;
}

