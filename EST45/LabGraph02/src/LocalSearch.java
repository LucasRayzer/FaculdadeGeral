

import java.util.Random;

    public class LocalSearch {
    //Algorítmo de melhoria, enquanto há melhoria, ele irá executar os próximos passos
    public Solution run(Instance instance, Solution solution) {
        Solution s = new Solution(solution.instance, solution.s.clone());

        boolean melhoria = true;

        while (melhoria) {
            Solution [] best = shaking(new Solution(s.instance, s.s.clone()));
            Solution bestSolution = obtemMelhorSolucao(best);

            if (s.objectiveFunction() < bestSolution.objectiveFunction()) {
                s = bestSolution;
            } else {
                melhoria = false;
            }
        }

        return s;
    }
    //Algorítmo de agitação da solução, irá conturbar e realocar os tenis de maneira que
    //retiro um tenis e aloco em outra posição, e armazeno tal solução em um array de soluções, denominado solutions
    //ele retira o tenis de maneira aleatório dentre os "m" tenis que foram escolhidos para
    //serem levados à feira, então ele irá alocar em uma nova posição que não foi testada
    public Solution[] shaking (Solution solution){
        Random r = new Random();

        Solution s = new Solution(solution.instance, solution.s.clone());
        Solution [] solutions = new Solution[s.instance.t*5];

        int[] indices = new int [s.instance.m];

        int count1 = 0;
        while (count1 < solutions.length) {

            int countJ = s.instance.m-s.instance.m;
            //encontra o indidice de onde foi alocado o tenis pela construção heuristica
            for (int i = 0; i < s.s.length && countJ < indices.length ; i++) {
                if (s.s[i] == 1) {
                    indices[countJ] = i;
                    countJ++;
                }
            }
            //remoção baseada no menor dentre os que foram escolhidos para levar para a feira
            //contém erro de implementação o qual sempre fica alternando entre o menor dentre os n escolhidos para a
            //feira, com o maior que não não foi escolhido e nem acabou de ser removido, contudo o programa na próxima
            //iteração acaba voltando ao que tinha sido removido no primeiro passo, por ele ser o maior que o atual
           /* int []searchMin = new int[indices.length];
            for(int i=0; i< indices.length;i++){
                for (int j = 0; j < indices.length; j++){
                    //if (s.s[i] == 1)
                    searchMin[i] += s.instance.n[indices[i]][indices[j]];
                }
            }


            int indiceRemovido = menorNumVetor(s.instance,searchMin);
            s.s[indices[indiceRemovido]] = 0;


            indiceRemovido = indices[indiceRemovido];
            */
            //remove de maneira aleatória
            int aux = s.instance.m;
            int indiceRemovido = r.nextInt(indices.length);
            s.s[indices[indiceRemovido]] = 0;
            indiceRemovido = indices[indiceRemovido];

            aux--;

            //Aloca o novo tenis a ser levado com estratégia de encontrar
            // o indice com melhor chance de melhoria
            int []sum = new int[s.s.length];

            while (aux < s.instance.m){
                for (int i = 0; i < s.instance.t; i++) {
                    if (s.s[i] != 0) {
                        for (int j = 0; j < s.instance.t; j++){
                            sum[j] += s.instance.n[i][j];
                        }
                    }
                }


                s.s[maiorNumVetor(s.instance, sum,indiceRemovido,s)] =1;
                aux++;
            }

            solutions[count1] = new Solution(s.instance, s.s.clone());

            count1++;
        }
        return solutions;
    }

    //Método para encontrar a melhor solução dentro de "Solutions"
    //se não gerar melhor do que constructive dentro de solutions
    //ele irá entender que não consegui melhorar.
    public Solution obtemMelhorSolucao (Solution[] best){

        Solution bestSolution= new Solution();
        int maior = 0;
        for (int i = 0; i < best.length; i++){

            if (i == 0){
                maior = best[i].objectiveFunction();
                bestSolution = new Solution(best[i].instance, best[i].s.clone());
                //System.out.println(best[i]);
            }else
            if (maior < best[i].objectiveFunction()){
                maior = best[i].objectiveFunction();
                bestSolution = new Solution(best[i].instance, best[i].s.clone());
                //System.out.println(best[i].objectiveFunction());
            }
        }

        return bestSolution;
    }
    //encontra o maior numero, assim como em constructive
    public int maiorNumVetor(Instance instance, int[] sum,int indiceRemovido, Solution s){

        int maior = 0;
        int indice = 0;

        for (int i = 0; i < sum.length; i++) {
            if (i != indiceRemovido && s.s[i] != 1) {
                if (maior < sum[i]) {
                    maior = sum[i];
                    indice = i;
                }
            }
        }

        return indice;
    }

    //Utilizado na estratégia que não é aleatória**
    /*public int menorNumVetor(Instance instance, int []searchMin){

        int menor = 0;
        int indice = 0;

        for (int i = 0; i < searchMin.length; i++) {
                  if (menor > searchMin[i]) {
                    menor = searchMin[i];
                    indice = i;
                }
        }

        return indice;
    }*/

}
