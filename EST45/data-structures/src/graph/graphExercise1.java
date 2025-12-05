package graph;
import list.ArrayList;
import list.LinkedList;

public class graphExercise1 {
    // Número de vértices no grafo
    private int numVertices;

    // Lista de adjacências usando vetor
    private ArrayList<Integer>[] listaAdjVetor;

    // Lista de adjacências usando lista encadeada
    private LinkedList<ArrayList<Integer>> listaAdjLista;

    // Construtor que inicializa o grafo com um número específico de vértices
    public graphExercise1 (int numVertices) {
        this.numVertices = numVertices;

        // Inicialização da lista de adjacências usando vetor
        listaAdjVetor = new ArrayList[numVertices];
        for (int i = 0; i < numVertices; ++i) {
            listaAdjVetor[i] = new ArrayList<>();
        }

        // Inicialização da lista de adjacências usando lista encadeada
        listaAdjLista = new LinkedList<>();
        for (int i = 0; i < numVertices; ++i) {
            listaAdjLista.add(new LinkedList<Integer>());
        }
    }

    // Adiciona uma aresta ao grafo
    public void adicionarAresta(int origem, int destino) {
        // Adiciona a aresta na lista de adjacências usando vetor
        listaAdjVetor[origem].add(destino);

        // Adiciona a aresta na lista de adjacências usando lista encadeada
        listaAdjLista.get(origem).add(destino);
    }

    // Obtém o grau de um vértice
    public int grauDoVertice(int vertice) {
        // Grau do vértice na lista de adjacências usando vetor
        int grauVetor = listaAdjVetor[vertice].size();

        // Grau do vértice na lista de adjacências usando lista encadeada
        int grauLista = listaAdjLista.get(vertice).size();

        // Pode retornar qualquer um, neste caso, retorno a soma
        return grauVetor + grauLista;
    }

    // Obtém a lista de vizinhos de um vértice
    public LinkedList<Integer> vizinhosDoVertice(int vertice) {
        // Lista de vizinhos na lista de adjacências usando vetor
        LinkedList<Integer> vizinhosVetor = new ArrayList<>(listaAdjVetor[vertice]);

        // Lista de vizinhos na lista de adjacências usando lista encadeada
        LinkedList<Integer> vizinhosLista = new ArrayList<>(listaAdjLista.get(vertice));

        // Combina as listas e retorna
        vizinhosVetor.addAll(vizinhosLista);
        return vizinhosVetor;
    }

    // Obtém o tamanho do grafo (número de vértices)
    public int tamanhoDoGrafo() {
        return numVertices;
    }
}

