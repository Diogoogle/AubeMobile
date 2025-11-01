package Dados;

import Pessoas.Representante;

public class RelatorioRepresentante extends Relatorio {
    private Representante representante;

    public RelatorioRepresentante(String titulo, String conteudo, Representante representante) {
        super(titulo, conteudo);
        this.representante = representante;
    }

    public Representante getRepresentante() {
        return representante;
    }
}
