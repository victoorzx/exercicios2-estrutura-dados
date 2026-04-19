public class Pilha {

    private String[] vetor;
    private int topo;

    public Pilha(int capacidade) {
        this.vetor = new String[capacidade];
        this.topo = -1;
    }


    public void empilhar(String valor) {
        if (topo == vetor.length - 1) {
            System.out.println("pilha cheia");
            return;
        }

        topo++;
        vetor[topo] = valor;
    }

    public String desempilhar() {
        if (estaVazia()) {
            return null;
        }

        String valor = vetor[topo];
        vetor[topo] = null;
        topo--;

        return valor;
    }

    public boolean estaVazia() {
        return topo == -1;
    }


    public void limpar() {
        this.topo = -1;
    }
}