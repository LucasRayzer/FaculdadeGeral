package graph;

public class Main {
    public static void main(String[] args) {
        // Exemplo de uso
        graphExercise1 grafo = new graphExercise1(5);
        grafo.adicionarAresta(0, 1);
        grafo.adicionarAresta(0, 2);
        grafo.adicionarAresta(1, 3);
        grafo.adicionarAresta(2, 4);

        System.out.println("Grau do vértice 0: " + grafo.grauDoVertice(0));
        System.out.println("Vizinhos do vértice 0: " + grafo.vizinhosDoVertice(0));
        System.out.println("Tamanho do grafo: " + grafo.tamanhoDoGrafo());
    }
}
