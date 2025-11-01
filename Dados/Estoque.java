package Dados;

import java.util.HashMap;

import Models.Vinho;

public class Estoque {
    public HashMap<Vinho, Integer> estoqueVinhos;

    public Estoque() {
        this.estoqueVinhos = new HashMap<>();
    }

    public void adicionarVinho(Vinho vinho, int quantidade){
        this.estoqueVinhos.put(vinho, this.estoqueVinhos.getOrDefault(vinho, 0) + quantidade);
    }

    public void retirarVinho(Vinho vinho, int quantidade){
        if(this.estoqueVinhos.containsKey(vinho)){
            int estoqueAtual = this.estoqueVinhos.get(vinho);
            if(estoqueAtual >= quantidade){
                this.estoqueVinhos.put(vinho, estoqueAtual - quantidade);
            } else {
                System.out.println("Quantidade insuficiente em estoque.");
            }
        } else {
            System.out.println("Vinho não encontrado no estoque.");
        }
    }

    public void exibirEstoque(){
        System.out.println("\nEstoque Atual:");
        for(Vinho vinho : this.estoqueVinhos.keySet()){
            System.out.println("Vinho: " + vinho.getNome() + " | Quantidade: " + this.estoqueVinhos.get(vinho));
        }
    }
}


