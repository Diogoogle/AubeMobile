package Models;

import java.util.ArrayList;

public class Catalogo {
    private ArrayList<Vinho> vinhos;

    public Catalogo() {
        this.vinhos = new ArrayList<>();
    }

    public void adicionarVinho(Vinho vinho) {
        vinhos.add(vinho);
    }

    public void exibeCatalogo() {
        System.out.println("\nCatálogo de Vinhos:");
        for (Vinho vinho : vinhos) {
            System.out.println(
                "\n\n Vinho: " + vinho.getNome()
                + "\n Tipo: " + vinho.getTipo()
                + "\n Safra: " + vinho.getSafra()
                + "\n Harmonizações: " + vinho.getHarmonizacoes()
                + "\n Notas de Degustação: " + vinho.getNotas_de_degustacao()
                + "\n Preço: R$ " + vinho.getPreco());
        }
    }
}