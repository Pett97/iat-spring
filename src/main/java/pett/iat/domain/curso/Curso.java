package pett.iat.domain.curso;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import pett.iat.domain.curso.dtos.CursoCreateDto;
import pett.iat.domain.curso.dtos.CursoDetailDto;
import pett.iat.domain.curso.dtos.CursoUpdateDto;

@Entity(name = "Curso")
@Table(name = "cursos")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Curso {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String nome;
   private String titulo;

   @Column(name = "sub_titulo")
   private String subTitulo;

   @Column(name = "data_inicio")
   private LocalDate dataInicio;

   @Column(name = "data_fim")
   private LocalDate dataFim;

   @Column(name = "valor_matricula")
   private BigDecimal valorMatricula;

   @Column(name = "valor_material")
   private BigDecimal valorMaterial;

   public Curso(CursoCreateDto cursoCreateDto) {
      this.nome = cursoCreateDto.nome();
      this.titulo = cursoCreateDto.titulo();
      this.subTitulo = cursoCreateDto.subTitulo();
      this.dataInicio = cursoCreateDto.dataInicio();
      this.dataFim = cursoCreateDto.dataFim();
      this.valorMatricula = cursoCreateDto.valorMatricula();
      this.valorMaterial = cursoCreateDto.valorMaterial();
   }

   public Curso(CursoDetailDto cursoDetailDto) {
      this.nome = cursoDetailDto.nome();
      this.titulo = cursoDetailDto.titulo();
      this.subTitulo = cursoDetailDto.subTitulo();
      this.dataInicio = cursoDetailDto.dataInicio();
      this.dataFim = cursoDetailDto.dataFim();
      this.valorMatricula = cursoDetailDto.valorMatricula();
   }

   public void atualizarCurso(CursoUpdateDto dados) {
      if (dados == null) {
         return;
      }
      if (dados.nome() != null) {
         this.nome = dados.nome();
      }
      if (dados.titulo() != null) {
         this.titulo = dados.titulo();
      }
      if (dados.subTitulo() != null) {
         this.subTitulo = dados.subTitulo();
      }
      if (dados.dataInicio() != null) {
         this.dataInicio = dados.dataInicio();
      }
      if (dados.dataFim() != null) {
         this.dataFim = dados.dataFim();
      }
      if (dados.valorMatricula() != null) {
         this.valorMatricula = dados.valorMatricula();
      }
      if (dados.valorFim() != null) {
         this.valorMaterial = dados.valorFim();
      }
   }
}
