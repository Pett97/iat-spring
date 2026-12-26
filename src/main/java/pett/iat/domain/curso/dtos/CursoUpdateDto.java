package pett.iat.domain.curso.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public record CursoUpdateDto(
      @NotNull Long id,
      String nome,
      String titulo,
      String subTitulo,
      LocalDate dataInicio,
      LocalDate dataFim,
      BigDecimal valorMatricula,
      BigDecimal valorFim) {
}
