package pett.iat.domain.curso;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import pett.iat.domain.BaseTest;
import pett.iat.domain.curso.dtos.CursoUpdateDto;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@AutoConfigureJsonTesters
@Transactional
class CursoControllerTest extends BaseTest {

  @Autowired private MockMvc mockMvc;

  @Autowired private CursoRepository cursoRepository;

  @Autowired private JacksonTester<CursoUpdateDto> cursoUpdateJson;

  @BeforeEach
  void setup() {
    CursoFixture.persistido(cursoRepository);
  }

  @Test
  @DisplayName("Deve ser possível listar todos os cursos")
  void deveListarCursos() throws Exception {
    CursoFixture.persistido(cursoRepository);
    CursoFixture.persistido(cursoRepository);

    mockMvc
        .perform(get("/cursos"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").isArray())
        .andExpect(jsonPath("$.length()").value(3));
  }

  @Test
  @DisplayName("Deve ser possivel atualizar um curso")
  void deveSerPossivelAtualizarUmCurso() throws Exception {
    var curso = cursoRepository.save(new Curso(CursoFixture.dtoValido()));
    var cursoUpdate = CursoFixture.updateValidado(curso.getId());

    mockMvc
        .perform(
            put("/cursos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(cursoUpdateJson.write(cursoUpdate).getJson()))
        .andExpect(status().isOk());
  }
}