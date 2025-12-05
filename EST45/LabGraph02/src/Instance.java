
public class Instance {
    int n[][] ;  //Diferença de pesos entre tênis
    int m;          //Tênis a serem levados para a feira
    int t;          //número de tenis totais que estão contidos na matriz m

    public Instance(int[][] n, int m) {
        this.n = n;
        this.m = m;
        this.t = n.length;
    }
}
