package PilhaSimples;

public class PilhaSimples {
    Integer[] pilha;
    int tamanho;
    int topo;

    public PilhaSimples(int tamanho) {
        this.tamanho = tamanho;
        this.pilha = new Integer[tamanho];
        this.topo = -1;
        System.out.println("Pilha criada com sucesso! Tamanho: " + tamanho);
    }
}