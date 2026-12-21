package pett.iat.domain.arma;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.sql.Date;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import pett.iat.domain.arma.dtos.ArmaCreateDto;
import pett.iat.domain.arma.dtos.ArmaUpdateDto;
import pett.iat.domain.calibre.Calibre;
import pett.iat.domain.marcas.Marca;
import pett.iat.enums.LocalRegistroArma;
import pett.iat.enums.SentidoRaiasArma;
import pett.iat.enums.TipoAlmaArma;
import pett.iat.enums.TipoUsoArma;

@Entity(name = "Arma")
@Table(name = "armas")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Arma {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "local_registro_arma")
  @Enumerated(EnumType.STRING)
  private LocalRegistroArma localRegistroArma;

  @Column(name = "numero_craf")
  private String numeroCraf;

  @Column(name = "numero_serie")
  private String numeroSerie;

  @Column(name = "numero_cano")
  private String numeroCano;

  private String modelo;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "calibre_id", nullable = false)
  private Calibre calibre;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "marca_id", nullable = false)
  private Marca marca;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_alma_arma")
  private TipoAlmaArma tipoAlmaArma;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_uso_arma")
  private TipoUsoArma tipoUsoArma;

  @Column(name = "numero_raias")
  private int numeroRaias;

  @Enumerated(EnumType.STRING)
  @Column(name = "sentido_raia_arma")
  private SentidoRaiasArma sentidoRaiasArma;

  @JdbcTypeCode(SqlTypes.TINYINT)
  @Column(name = "vencimento_indeterminado")
  // indeterminado 1 armas de militar
  private Boolean vencimentoIndeterminado;

  @Column(name = "data_vencimento_craf")
  private Date dataVencimentoCraf;

  @JdbcTypeCode(SqlTypes.TINYINT)
  @Column(name = "deletada")
  private Boolean deletada;

  @Column(name = "delete_at")
  private LocalDateTime deletedAt;

  public Arma(ArmaCreateDto dto, Calibre calibre, Marca marca) {
    this.localRegistroArma = dto.localRegistroArma();
    this.numeroCraf = dto.numeroCraf();
    this.numeroSerie = dto.numeroSerie().toUpperCase().trim();
    this.numeroCano = dto.numeroCano().toUpperCase().trim();
    this.modelo = dto.modelo();
    this.tipoAlmaArma = dto.tipoAlmaArma();
    this.tipoUsoArma = dto.tipoUsoArma();
    this.numeroRaias = dto.numeroRaias();
    this.sentidoRaiasArma = dto.sentidoRaiasArma();
    this.calibre = calibre;
    this.marca = marca;
    this.vencimentoIndeterminado = dto.vencimentoIndeterminado();
    this.dataVencimentoCraf = dto.dataVencimentoCraf();
    this.deletada = false;
  }

  public Arma(
      LocalRegistroArma localRegistroArma,
      String numeroCraf,
      String numeroSerie,
      String numeroCano,
      String modelo,
      Calibre calibre,
      Marca marca,
      TipoAlmaArma tipoAlmaArma,
      TipoUsoArma tipoUsoArma,
      int numeroRaias,
      SentidoRaiasArma sentidoRaiasArma,
      Boolean vencimentoIndeterminado,
      Date dataVencimentoCraf) {
    this.localRegistroArma = localRegistroArma;
    this.numeroCraf = numeroCraf;
    this.numeroSerie = numeroSerie.toUpperCase().trim();
    this.numeroCano = numeroCano.toUpperCase().trim();
    this.modelo = modelo;
    this.calibre = calibre;
    this.marca = marca;
    this.tipoAlmaArma = tipoAlmaArma;
    this.tipoUsoArma = tipoUsoArma;
    this.numeroRaias = numeroRaias;
    this.sentidoRaiasArma = sentidoRaiasArma;
    this.vencimentoIndeterminado = vencimentoIndeterminado;
    this.dataVencimentoCraf = dataVencimentoCraf;
    this.deletada = false;
  }

  public void deletar() {
    this.deletada = true;
    this.deletedAt = LocalDateTime.now();
  }

  public void atualizar(ArmaUpdateDto dto) {
    if (dto.localRegistroArma() != null) {
      this.localRegistroArma = dto.localRegistroArma();
    }
    if (dto.numeroCraf() != null) {
      this.numeroCraf = dto.numeroCraf();
    }
    if (dto.numeroSerie() != null) {
      this.numeroSerie = dto.numeroSerie().toUpperCase().trim();
    }
    if (dto.numeroCano() != null) {
      this.numeroCano = dto.numeroCano().toUpperCase().trim();
    }
    if (dto.modelo() != null) {
      this.modelo = dto.modelo();
    }
    if (dto.tipoAlmaArma() != null) {
      this.tipoAlmaArma = dto.tipoAlmaArma();
    }
    if (dto.tipoUsoArma() != null) {
      this.tipoUsoArma = dto.tipoUsoArma();
    }
    if (dto.numeroRaias() != 0) {
      this.numeroRaias = dto.numeroRaias();
    }
    if (dto.sentidoRaiasArma() != null) {
      this.sentidoRaiasArma = dto.sentidoRaiasArma();
    }
    if (dto.vencimentoIndeterminado() != null) {
      this.vencimentoIndeterminado = dto.vencimentoIndeterminado();
    }
    if (dto.dataVencimentoCraf() != null) {
      this.dataVencimentoCraf = dto.dataVencimentoCraf();
    }
  }
}
