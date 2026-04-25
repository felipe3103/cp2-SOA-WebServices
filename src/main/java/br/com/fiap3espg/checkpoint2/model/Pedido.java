package br.com.fiap3espg.checkpoint2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.LocalDate;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "O nome do cliente é obrigatório.")
    @Column(name = "cliente_nome", nullable = false)
    private String clienteNome;

    @Column(name = "data_pedido")
    private LocalDate dataPedido;

    @PositiveOrZero(message = "O valor total não pode ser negativo.")
    @Column(name = "valor_total", nullable = false)
    private double valorTotal;

    public Pedido() {}

    public Pedido(Long id, String clienteNome, LocalDate dataPedido, double valorTotal) {
        this.id = id;
        this.clienteNome = clienteNome;
        this.dataPedido = dataPedido;
        this.valorTotal = valorTotal;
    }

    @PrePersist
    public void prePersist() {
        if (this.dataPedido == null) {
            this.dataPedido = LocalDate.now();
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getClienteNome() { return clienteNome; }
    public void setClienteNome(String clienteNome) { this.clienteNome = clienteNome; }

    public LocalDate getDataPedido() { return dataPedido; }
    public void setDataPedido(LocalDate dataPedido) { this.dataPedido = dataPedido; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
}
