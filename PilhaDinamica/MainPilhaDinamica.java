package PilhaDinamica;

public class MainPilhaDinamica {
    public static void main(String[] args) {
        PilhaDinamica pilha = new PilhaDinamica();

        pilha.exibir(); 

        pilha.empilhar("Arroz");
        pilha.empilhar("Feijão");
        pilha.empilhar("Carne");

        pilha.exibir();

        pilha.desempilhar();
        pilha.desempilhar();
        pilha.desempilhar();
        pilha.desempilhar(); // teste erro

        pilha.exibir();
    }
}