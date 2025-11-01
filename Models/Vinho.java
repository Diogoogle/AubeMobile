package Models;
public class Vinho
{
    private String nome;
    private int safra;
    private String tipo;
    private String notas_de_degustacao;
    private String harmonizacoes;
    private String imagem;
    private double preco;

    public Vinho(String nome, int safra, String tipo, String notas_de_degustacao, String harmonizacoes, String imagem, double preco)
    {
        this.nome = nome;
        this.safra = safra;
        this.tipo = tipo;
        this.notas_de_degustacao = notas_de_degustacao;
        this.harmonizacoes = harmonizacoes;
        this.imagem = imagem;
        this.preco = preco;
    }

    public String getNome()
    {
        return nome;
    }

    public int getSafra()
    {
        return safra;
    }

    public String getTipo()
    {
        return tipo;
    }

    public String getNotas_de_degustacao()
    {
        return notas_de_degustacao;
    }

    public String getHarmonizacoes()
    {
        return harmonizacoes;
    }

    public String getImagem()
    {
        return imagem;
    }

    public double getPreco()
    {
        return preco;
    }

    
}


