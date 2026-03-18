package PilhaSimples;

public class PilhaSimples {
    Integer[] pilha;
    int tamanho;
    int topo;

    public PilhaSimples(int tamanho) {
        if(tamanho <= 0) {
            System.out.println("Tamanho inválido. Criando pilha com tamanho 1.");
            tamanho = 1;
        }

        this.tamanho = tamanho;
        this.pilha = new Integer[tamanho];
        this.topo = -1;
        System.out.println("Pilha criada com sucesso! Tamanho: " + tamanho);
    }

    // empilha um elemento no topo
    public void empilhar(int elemento) {
        if(!estaCheia()) {
            this.topo++;
            this.pilha[topo] = elemento;
            System.out.println("Elemento " + elemento + " adicionado na pilha");
        }
    }

    // remove o elemento do topo
    public void desempilhar() {
        if(!estaVazia()) {
            System.out.println("Elemento " + this.pilha[topo] + " removido da pilha");
            this.pilha[topo] = null;
            this.topo--;
        }
    }

    // verifica se a pilha está cheia
    public boolean estaCheia() {
        if(this.topo == this.tamanho - 1) {
            System.out.println("A pilha está cheia!");
            return true;
        } else {
            return false;
        }
    }

    // verifica se a pilha está vazia
    public boolean estaVazia() {
        if(this.topo == -1) {
            System.out.println("A pilha está vazia.");
            return true;
        } else {
            return false;
        }
    }

    // exibe os elementos
    public void exibir() {
        if(!estaVazia()) {
            for(int i = this.topo; i >= 0; i--) {
                System.out.println(this.pilha[i]);
            }
        }
    }
}