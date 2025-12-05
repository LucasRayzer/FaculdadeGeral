

import java.util.Random;

public class Constructive {

    //Responsável pela Construção inicial da solução, onde o 1° é escolhido \leatoriamente
    //o segundo segue a estratégia de encontrar o calçado com maior peso final de soma.
    public Solution construcao(Instance instance) {

        int[] s = new int[instance.t]; // índices de 1 a n
        Random rand = new Random();

        // Inicializa S[i] = 0 para i = {1, 2, ..., n}
        for (int i = 0; i < instance.t; i++) {
            s[i] = 0;
        }

        // Seleciona um modelo ainda não escolhido (i.e. S[v] é 0) e marca como escolhido
        int v;
        v = rand.nextInt(instance.t); // Gera um número aleatório entre 1 e n
        s[v] = 1;

        //vetor que contém as somas, para tomada de decisão
        int []sum = new int[s.length];
        int aux = instance.m;
        while (aux >1){

            for (int i = 0; i < instance.t; i++) {
                if (s[i] != 0) {
                    for (int j = 0; j < instance.t; j++){
                        sum[j] += instance.n[i][j];
                    }
                }
            }
            aux--;

            s[maiorNumVetor(instance, sum)] = 1;
        }



        Solution solution = new Solution(instance, s);

        return solution;
    }

    //calcula o peso descrito no passo "construcao"
    public int maiorNumVetor(Instance instance, int[] sum){

        int maior = 0;
        int indice = 0;
        for (int i = 0; i < sum.length; i++) {
           // if (i != indiceRemovido && s.s[i] != 1){
                if (maior < sum[i]) {
                    maior = sum[i];
                    indice = i;
                }
       // }
        }

        return indice;
    }

}

