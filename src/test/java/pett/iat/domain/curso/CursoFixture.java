package pett.iat.domain.curso;

import java.math.BigDecimal;
import java.time.LocalDate;
import pett.iat.domain.curso.dtos.CursoCreateDto;
import pett.iat.domain.curso.dtos.CursoUpdateDto;

public final class CursoFixture {

  private CursoFixture() {
  }

  public static CursoCreateDto dtoValido() {
    LocalDate inicio = LocalDate.now();
    LocalDate fim = inicio.plusDays(30);

    return new CursoCreateDto(
        "CURSO-SPRING-01",
        "Spring Boot na prática",
        "APIs REST e testes",
        inicio,
        fim,
        new BigDecimal("199.90"),
        new BigDecimal("1999.00"));
  }

  public static CursoUpdateDto updateValidado(Long id) {
    LocalDate inicio = LocalDate.now();
    LocalDate fim = inicio.plusDays(20);

    return new CursoUpdateDto(
        id,
        "CURSO-SPRING-01",
        "Spring Boot na prática",
        "APIs REST e testes",
        inicio,
        fim,
        new BigDecimal("199.90"),
        new BigDecimal("1999.00"));
  }

  public static CursoCreateDto dtoSemSubtitulo() {
    var base = dtoValido();
    return new CursoCreateDto(
        base.nome(),
        base.titulo(),
        null,
        base.dataInicio(),
        base.dataFim(),
        base.valorMatricula(),
        base.valorMaterial());
  }

  public static Curso entidadeValida() {
    return new Curso(dtoValido());
  }

  public static Curso persistido(CursoRepository repository) {
    return repository.save(entidadeValida());
  }
}