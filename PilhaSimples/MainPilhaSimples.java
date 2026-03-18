package PilhaSimples;

public class MainPilhaSimples {
    public static void main(String[] args) {
        PilhaSimples pilha = new PilhaSimples(5);

        pilha.exibir(); 

        pilha.empilhar(1);
        pilha.empilhar(2);
        pilha.empilhar(3);

        pilha.exibir();

        pilha.desempilhar();
        pilha.desempilhar();
        pilha.desempilhar();
        pilha.desempilhar(); // teste de erro

        pilha.exibir();
    }
}
