package pett.iat.domain.curso.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;


import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CursoCreateDto(

      @NotBlank String nome,
      @NotBlank String titulo,
      @Nullable String subTitulo,
      @NotBlank LocalDate dataInicio,
      @NotBlank LocalDate dataFim,
      @NotNull BigDecimal valorMatricula,
      @NotNull BigDecimal valorMaterial

) {

}
