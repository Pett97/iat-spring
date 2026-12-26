package pett.iat.domain.curso.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;

import pett.iat.domain.curso.Curso;

public record CursoDetailDto(
        Long id,
        String nome,
        String titulo,
        String subTitulo,
        LocalDate dataInicio,
        LocalDate dataFim,
        BigDecimal valorMatricula,
        BigDecimal valorMaterial) {

    public CursoDetailDto(Curso curso) {
        this(
                curso.getId(),
                curso.getNome(),
                curso.getTitulo(),
                curso.getSubTitulo(),
                curso.getDataInicio(),
                curso.getDataFim(),
                curso.getValorMatricula(),
                curso.getValorMaterial());
    }
}