import java.util.ArrayList;
import Dados.Estoque;
import Dados.RelatorioRepresentante;
import Models.Catalogo;
import Models.Router;
import Models.Vinho;
import Pessoas.Representante;


public class Main {
    public static void main(String[] args) {
        System.out.println("Sistema de Gestão de Vinhos");

        Vinho vinho_1 = new Vinho("Cabernet Sauvignon", 2018, "Tinto", "Frutas vermelhas, especiarias", "Carnes vermelhas, queijos fortes", "imagem1.jpg", 150.00);
        Vinho vinho_2 = new Vinho("Chardonnay", 2020, "Branco", "Frutas tropicais, baunilha", "Peixes, frutos do mar", "imagem2.jpg", 120.00);
        Vinho vinho_3 = new Vinho("Merlot", 2019, "Tinto", "Frutas negras, chocolate", "Massas, aves", "imagem3.jpg", 130.00);

        Catalogo catalogo = new Catalogo();
        catalogo.adicionarVinho(vinho_1);
        catalogo.adicionarVinho(vinho_2);
        catalogo.adicionarVinho(vinho_3);

        Estoque estoque = new Estoque();
        estoque.adicionarVinho(vinho_1, 50);
        estoque.adicionarVinho(vinho_2, 30);
        estoque.adicionarVinho(vinho_3, 20);

        catalogo.exibeCatalogo();
        estoque.exibirEstoque();


        ArrayList<String> metas = new ArrayList<>();
        metas.add("Vender 100 vinhos no mês");
        
        Representante representante = new Representante(
            "João",
            "joao123",
            "senha123",
            metas,
            0.10f);

        RelatorioRepresentante relatorio = new RelatorioRepresentante(
            "Relatório de Representante",
            "O representante vendeu os vinhos como o esperado e ainda mais além, foi muito prolifico !",
            representante);

        relatorio.imprimirRelatorio();

        Router router = new Router();
        router.openRoute("Mina de Visitação \"Octávio Fontana\", R. Quintino Dal Pont, s/n - Arquimedes Naspolini, Criciúma - SC, 88810-800", "Parque Astronômico Albert Einstein E=mc², R. Aristides Bolan, 64 - Mina Brasil, Criciúma - SC, 88810-201");

    }
}
