package br.com.fiap3espg.checkpoint2.repository;

import br.com.fiap3espg.checkpoint2.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
