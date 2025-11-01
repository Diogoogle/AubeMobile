package Dados;
public class RelatorioPeriodo extends Relatorio {
    private String periodo;

    public RelatorioPeriodo(String titulo, String conteudo, String periodo) {
        super(titulo, conteudo);
        this.periodo = periodo;
    }

    public String getPeriodo() {
        return periodo;
    }
}
