package Dados;
public class Relatorio {
    private String titulo;
    private String conteudo;

    public Relatorio(String titulo, String conteudo) {
        this.titulo = titulo;
        this.conteudo = conteudo;
    }  

    public String getTitulo() {
        return titulo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void imprimirRelatorio(){
        System.out.println("\n-----------" + titulo + "-----------");
        System.out.println("\n" + conteudo + "\n");
    }

}
