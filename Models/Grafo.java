package Models;

import java.util.*;

public class Grafo {
    private Map<String, List<Aresta>> adj = new HashMap<>();

    public void adicionarCidade(String nome) {
        adj.putIfAbsent(nome, new ArrayList<>());
    }

    public void adicionarAresta(String origem, String destino, int distancia) {
        adj.get(origem).add(new Aresta(destino, distancia));
        adj.get(destino).add(new Aresta(origem, distancia)); // grafo não-direcionado
    }

    public int distanciaEntre(String origem, String destino) {
        Map<String, Integer> dist = new HashMap<>();
        PriorityQueue<Aresta> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.distancia));

        for (String c : adj.keySet()) dist.put(c, Integer.MAX_VALUE);
        dist.put(origem, 0);
        pq.add(new Aresta(origem, 0));

        while (!pq.isEmpty()) {
            Aresta atual = pq.poll();
            String cidadeAtual = atual.destino;

            if (cidadeAtual.equals(destino)) return dist.get(cidadeAtual);

            for (Aresta viz : adj.get(cidadeAtual)) {
                int novaDist = dist.get(cidadeAtual) + viz.distancia;
                if (novaDist < dist.get(viz.destino)) {
                    dist.put(viz.destino, novaDist);
                    pq.add(new Aresta(viz.destino, novaDist));
                }
            }
        }
        return Integer.MAX_VALUE; // não alcançável
    }
}

class Aresta {
    String destino;
    int distancia;
    public Aresta(String destino, int distancia) {
        this.destino = destino;
        this.distancia = distancia;
    }
}

