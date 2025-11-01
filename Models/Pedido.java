package Models;

import java.util.HashMap;

import Pessoas.Cliente;
import Pessoas.Representante;

public class Pedido {
    private String idPedido;
    private Cliente cliente;
    private Representante representante;
    private HashMap<Vinho, Integer> vinhos;
    private String status;
    private double comissao;
    private String modo_de_pagamento;

    public Pedido(String idPedido, Cliente cliente, Representante representante, HashMap<Vinho, Integer> vinhos, String status, double comissao, String modo_de_pagamento) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.representante = representante;
        this.vinhos = vinhos;
        this.status = status;
        this.comissao = comissao;
        this.modo_de_pagamento = modo_de_pagamento;
    }

    public String getIdPedido() {
        return idPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Representante getRepresentante() {
        return representante;
    }

    public HashMap<Vinho, Integer> getVinhos() {
        return vinhos;
    }

    public String getStatus() {
        return status;
    }

    public double getComissao() {
        return comissao;
    }

    public String getModo_de_pagamento() {
        return modo_de_pagamento;
    }

}
