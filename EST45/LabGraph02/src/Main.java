

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {

    //Primeira instância passada como instrução do documento do lab de grafos,
    // foi apenas convertida para cá, ao invés de lida diretamente para ficar
    // visual, além de que me ajudou para compreender como estava funcionando o
    // algoritmo, quais linhas pegava, o motivo e como era dada a soma.
    static int[][] GraphTenis = {
            {0, 1, 1, 4, 0, 6, 1, 9, 7, 0, 8, 6, 5, 9, 8, 6, 0, 8, 3, 2, 9, 3, 6, 8, 7},
            {1, 0, 0, 5, 2, 6, 9, 2, 6, 4, 7, 7, 4, 5, 5, 5, 3, 0, 1, 8, 6, 7, 9, 6, 9},
            {1, 0, 0, 8, 8, 9, 7, 3, 2, 2, 9, 1, 5, 7, 9, 5, 9, 4, 4, 5, 2, 0, 7, 2, 9},
            {4, 5, 8, 0, 0, 2, 8, 2, 5, 4, 0, 8, 0, 8, 8, 6, 2, 8, 7, 3, 0, 3, 5, 0, 0},
            {0, 2, 8, 0, 0, 7, 1, 7, 0, 5, 5, 5, 6, 8, 3, 1, 3, 0, 5, 4, 9, 1, 8, 2, 7},
            {6, 6, 9, 2, 7, 0, 5, 5, 0, 2, 0, 4, 4, 7, 5, 3, 1, 3, 8, 6, 1, 3, 3, 2, 9},
            {1, 9, 7, 8, 1, 5, 0, 8, 2, 8, 1, 1, 9, 5, 4, 2, 6, 9, 3, 2, 5, 1, 1, 8, 7},
            {9, 2, 3, 2, 7, 5, 8, 0, 2, 8, 5, 7, 3, 6, 0, 7, 5, 9, 8, 2, 2, 8, 3, 3, 9},
            {7, 6, 2, 5, 0, 0, 2, 2, 0, 5, 2, 5, 5, 0, 4, 2, 7, 6, 2, 0, 0, 5, 6, 2, 0},
            {0, 4, 2, 4, 5, 2, 8, 8, 5, 0, 6, 9, 4, 6, 0, 2, 8, 3, 9, 1, 6, 8, 6, 3, 8},
            {8, 7, 9, 0, 5, 0, 1, 5, 2, 6, 0, 2, 8, 1, 4, 1, 0, 9, 0, 3, 6, 5, 7, 3, 2},
            {6, 7, 1, 8, 5, 4, 1, 7, 5, 9, 2, 0, 8, 0, 0, 2, 6, 2, 6, 4, 1, 5, 0, 1, 3},
            {5, 4, 5, 0, 6, 4, 9, 3, 5, 4, 8, 8, 0, 9, 4, 4, 7, 9, 9, 1, 4, 7, 3, 8, 1},
            {9, 5, 7, 8, 8, 7, 5, 6, 0, 6, 1, 0, 9, 0, 6, 5, 6, 5, 8, 7, 3, 2, 1, 8, 3},
            {8, 5, 9, 8, 3, 5, 4, 0, 4, 0, 4, 0, 4, 6, 0, 9, 2, 1, 1, 8, 1, 0, 4, 8, 6},
            {6, 5, 5, 6, 1, 3, 2, 7, 2, 2, 1, 2, 4, 5, 9, 0, 0, 0, 4, 6, 4, 0, 0, 6, 0},
            {0, 3, 9, 2, 3, 1, 6, 5, 7, 8, 0, 6, 7, 6, 2, 0, 0, 6, 8, 5, 2, 5, 1, 8, 8},
            {8, 0, 4, 8, 0, 3, 9, 9, 6, 3, 9, 2, 9, 5, 1, 0, 6, 0, 0, 2, 4, 8, 2, 3, 1},
            {3, 1, 4, 7, 5, 9, 3, 8, 2, 9, 0, 6, 9, 8, 1, 4, 8, 0, 0, 7, 7, 3, 4, 1, 2},
            {2, 8, 5, 3, 4, 6, 2, 2, 0, 1, 3, 4, 1, 7, 8, 6, 5, 2, 7, 0, 9, 7, 5, 8, 0},
            {9, 6, 2, 0, 9, 1, 5, 2, 0, 6, 6, 1, 4, 3, 1, 4, 2, 4, 7, 9, 0, 1, 3, 0, 4},
            {3, 7, 0, 3, 1, 3, 1, 8, 5, 8, 5, 5, 7, 2, 0, 0, 5, 8, 3, 7, 1, 0, 7, 3, 5},
            {6, 9, 7, 5, 8, 3, 1, 3, 6, 6, 7, 0, 3, 1, 4, 0, 1, 2, 4, 5, 3, 7, 0, 8, 2},
            {8, 6, 2, 0, 2, 2, 8, 3, 2, 3, 3, 1, 8, 8, 8, 6, 8, 3, 1, 8, 0, 3, 8, 0, 9},
            {7, 9, 9, 0, 7, 9, 7, 9, 0, 8, 2, 3, 1, 3, 6, 0, 8, 1, 2, 0, 4, 5, 2, 9, 0}
    };


    static int m = 3;
    public static void main(String[] args) {

        Instance instance = new Instance(GraphTenis,m);
        Constructive constructive = new Constructive();
        Solution solution = constructive.construcao(instance);
        //Inicializador do algoritmo
        System.out.println(solution.toString());
        System.out.println(solution.objectiveFunction());

        LocalSearch localSearch = new LocalSearch();

        Solution solution1 = localSearch.run(instance, solution);
        System.out.println(solution1.toString());
        System.out.println(solution1.objectiveFunction());

    }
}