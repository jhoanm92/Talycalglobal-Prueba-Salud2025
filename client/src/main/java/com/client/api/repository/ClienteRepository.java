package com.client.api.repository;

import com.client.api.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    @Query("select c from Cliente c where c.numeroDocumento = ?1")
    Optional<Cliente> findByNumeroDocumento(String numeroDocumento);

    @Query("""
    select c from Cliente c
    where c.numeroDocumento = :numeroDocumento
    and c.tipoDocumento.acronimo = :acronimo
    """)
    Optional<Cliente> findByNumeroDocumentoAndTipoDocumento(@Param("numeroDocumento") String numeroDocumento,
                                                                     @Param("acronimo") String acronimo);


}