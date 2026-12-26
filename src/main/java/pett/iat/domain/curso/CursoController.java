package pett.iat.domain.curso;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import pett.iat.domain.curso.dtos.CursoDetailDto;
import pett.iat.domain.curso.dtos.CursoUpdateDto;

@RestController
@Tag(name = "Cursos")
@RequestMapping("/cursos")
@SecurityRequirement(name = "bearer-key")
public class CursoController {

   @Autowired
   private CursoService cursoService;

   @GetMapping
   public ResponseEntity<List<CursoDetailDto>> lista() {
      var cursos = cursoService.list();
      
      return ResponseEntity.ok(cursos);
   }

   @GetMapping("/{id}")
   public ResponseEntity<CursoDetailDto> getCurso(@PathVariable Long id) {
      var curso = cursoService.getCurso(id);
      return ResponseEntity.ok(curso);
   }

   @PutMapping()
   @Transactional
   public ResponseEntity<CursoDetailDto> atualizar(@RequestBody @Valid CursoUpdateDto dados) {
      var curso = cursoService.atualizar(dados);
      return ResponseEntity.ok(curso);
   }
}
