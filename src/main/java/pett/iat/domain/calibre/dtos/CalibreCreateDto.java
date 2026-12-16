package pett.iat.domain.calibre.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CalibreCreateDto(

      @NotNull
      @Size(min = 3, message = "O calibre deve ter no mínimo 3 caracteres")
      String nome) {}
