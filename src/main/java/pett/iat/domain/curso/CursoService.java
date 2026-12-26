package pett.iat.domain.curso;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pett.iat.domain.ValidacaoExecption;
import pett.iat.domain.curso.dtos.CursoCreateDto;
import pett.iat.domain.curso.dtos.CursoDetailDto;
import pett.iat.domain.curso.dtos.CursoUpdateDto;

@Component
public class CursoService {

  @Autowired
  private CursoRepository cursoRepository;

  public List<CursoDetailDto> list() {
    return cursoRepository.findAll().stream().map(CursoDetailDto::new).toList();
  }

  public CursoDetailDto salvar(CursoCreateDto dados) {
    var curso = new Curso(dados);

    cursoRepository.save(curso);

    return new CursoDetailDto(curso);
  }

  public CursoDetailDto getCurso(Long id) {
    if (id == null) {
      new ValidacaoExecption("nenhum id informado para buscar curso");
    }

    Curso curso = cursoRepository.findById(id)
        .orElseThrow(() -> new ValidacaoExecption("nenhum curso encontrado com o id:" + id));
    return new CursoDetailDto(curso);
  }

  public CursoDetailDto atualizar(CursoUpdateDto dados) {

    if (dados.id() == null) {
      new ValidacaoExecption("não é possivel atualizar um curso sem informar o id");
    }

    Curso curso = cursoRepository
        .findById(dados.id())
        .orElseThrow(() -> new ValidacaoExecption("nenhum curso encontrado com o id:" + dados.id()));

    curso.atualizarCurso(dados);
    return new CursoDetailDto(curso);
  }
}