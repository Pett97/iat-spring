package pett.iat.domain.produto;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
  boolean existsBySkuIgnoreCase(String sku);

  boolean existsByNomeIgnoreCase(String nome);

  Optional<Produto> findBySku(String sku);
}
