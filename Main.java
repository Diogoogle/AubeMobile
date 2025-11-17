import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import Dados.Estoque;
import Dados.RelatorioRepresentante;
import Models.Catalogo;
import Models.Router;
import Models.Vinho;
import Pessoas.Representante;
import Models.Grafo;

public class Main {
    public static void permutacoes(List<String> cidades, int inicio, List<List<String>> resultado) {
        if (inicio == cidades.size()) {
            resultado.add(new ArrayList<>(cidades));
            return;
        }
        for (int i = inicio; i < cidades.size(); i++) {
            Collections.swap(cidades, inicio, i);
            permutacoes(cidades, inicio + 1, resultado);
            Collections.swap(cidades, inicio, i);
        }
    }

    public static void main(String[] args) {
        Grafo grafo = new Grafo();

        // Cidades
        String[] cidades = {
            "Urussanga", "Orleans", "Lauro Muller", "Criciuma",
            "Cocal do Sul", "Icara", "Nova Veneza", "Forquilhinha", "Sideropolis"
        };
        for (String c : cidades) grafo.adicionarCidade(c);

        // Distâncias hipotéticas
        grafo.adicionarAresta("Urussanga", "Cocal do Sul", 8);
        grafo.adicionarAresta("Cocal do Sul", "Criciuma", 10);
        grafo.adicionarAresta("Criciuma", "Icara", 12);
        grafo.adicionarAresta("Criciuma", "Forquilhinha", 7);
        grafo.adicionarAresta("Forquilhinha", "Nova Veneza", 15);
        grafo.adicionarAresta("Nova Veneza", "Sideropolis", 9);
        grafo.adicionarAresta("Sideropolis", "Urussanga", 14);
        grafo.adicionarAresta("Urussanga", "Orleans", 20);
        grafo.adicionarAresta("Orleans", "Lauro Muller", 18);

        Scanner sc = new Scanner(System.in);

        System.out.print("Cidade de partida: ");
        String origem = sc.nextLine();

        System.out.print("Quantas cidades deseja visitar hoje? ");
        int n = Integer.parseInt(sc.nextLine());

        List<String> entregas = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Cidade #" + (i + 1) + ": ");
            entregas.add(sc.nextLine());
        }

        // Gera todas as permutações possíveis das cidades de entrega
        List<List<String>> permutacoes = new ArrayList<>();
        permutacoes(entregas, 0, permutacoes);

        int melhorDistancia = Integer.MAX_VALUE;
        List<String> melhorRota = null;

        for (List<String> rota : permutacoes) {
            int distanciaTotal = 0;

            String atual = origem;

            for (String destino : rota) {
                distanciaTotal += grafo.distanciaEntre(atual, destino);
                atual = destino;
            }

            if (distanciaTotal < melhorDistancia) {
                melhorDistancia = distanciaTotal;
                melhorRota = new ArrayList<>(rota);
            }
        }

        System.out.println("\n=== MELHOR ROTA ENCONTRADA ===");
        System.out.print(origem);
        for (String c : melhorRota) System.out.print(" -> " + c);
        System.out.println("\nDistância total: " + melhorDistancia + " km");
    }
}
