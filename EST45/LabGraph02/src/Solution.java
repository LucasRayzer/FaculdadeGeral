

public class Solution {

    int []s;
    Instance instance;

    //Realiza a cópia da solução, para não gerar conflito no passo de localsearch
    public Solution(){}
    public Solution(Instance instance, int[] s) {
        this.s = s;
        this.instance = instance;
    }
    //faz a soma do vetor "m", somando os m tenis escolhidos e me retornando o valor
    public int objectiveFunction(){
        int sum = 0;

        for (int i = 0; i < s.length; i++){
            if (s[i] == 1){
                for (int j = i; j < s.length; j++) {
                    if (s[j] == 1) {
                        sum += instance.n[i][j];
                    }
                }
            }
        }


        return sum;
    }

    public String toString() {
        String results = "";

        // Imprime o resultado
        results +=("S = [");
        for (int i = 0; i < s.length; i++) {
            results += s[i]+"";
            if (i <= s.length) {
                results+=(", ");
            }
        }
        results+=("]");
        return results;
    }
}
