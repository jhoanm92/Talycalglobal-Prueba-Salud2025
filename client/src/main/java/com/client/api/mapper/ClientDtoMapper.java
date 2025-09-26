package com.client.api.mapper;

import com.client.api.dto.ClienteDto;
import com.client.api.entity.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientDtoMapper {

    @Mapping(source = "tipoDocumento.acronimo", target = "tipoDocumento")
    ClienteDto toDto(Cliente cliente);
}
