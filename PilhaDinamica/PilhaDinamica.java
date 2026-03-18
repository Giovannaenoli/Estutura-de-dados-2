package PilhaDinamica;

public class PilhaDinamica {
    No topo;

    public PilhaDinamica() {
        this.topo = null;
        System.out.println("Pilha dinamica criada com sucesso!");
    }

    // empilhar (adiciona no topo)
    public void empilhar(String elemento) {

        // validação para não aceitar null
        if(elemento == null) {
            System.out.println("Não é possível inserir valor nulo.");
            return;
        }

        No novoNo = new No(elemento);

        if(estaVazia()) {
            this.topo = novoNo;
        } else {
            novoNo.setProx(this.topo);
            this.topo = novoNo;
        }

        System.out.println("Elemento " + elemento + " empilhado.");
    }

    // desempilhar (remove do topo)
    public void desempilhar() {
        if(estaVazia()) {
            System.out.println("Não há elementos para remover.");
        } else {
            System.out.println("Elemento " + this.topo.getConteudo() + " removido.");
            this.topo = this.topo.getProx();
        }
    }

    // verifica se está vazia
    public boolean estaVazia() {
        if(this.topo == null) {
            return true;
        } else {
            return false;
        }
    }

    // exibir elementos
    public void exibir() {
        if(estaVazia()) {
            System.out.println("Não existem elementos na pilha.");
        } else {
            No aux = this.topo;

            while(aux != null) {
                System.out.println(aux.getConteudo());
                aux = aux.getProx();
            }
        }
    }
}