public class Fila {

    private Documento[] vetor;
    private int inicio;
    private int fim;
    private int totalElementos;

    public Fila(int capacidade) {
        this.vetor = new Documento[capacidade];
        this.inicio = 0;
        this.fim = 0;
        this.totalElementos = 0;
    }


    public void enfileirar(Documento doc) {
        if (totalElementos == vetor.length) {
            System.out.println("fila cheia");
            return;
        }

        vetor[fim] = doc;
        fim = (fim + 1) % vetor.length;
        totalElementos++;
    }

    public Documento desenfileirar() {

        if (estaVazia()) {
            return null;
        }

        Documento doc = vetor[inicio];
        vetor[inicio] = null;

        inicio = (inicio + 1) % vetor.length;
        totalElementos--;

        return doc;
    }

    public boolean estaVazia() {
        return totalElementos == 0;
    }

    public int getTotalElementos() {
        return totalElementos;
    }

    public void exibirFilaInterna() {
        if (estaVazia()) {
            System.out.println("fila vazia");
            return;
        }

        int atual = inicio;
        for (int i = 0; i < totalElementos; i++) {
            System.out.print("[" + vetor[atual].getNome() + "] ");
            atual = (atual + 1) % vetor.length;
        }
        System.out.println();
    }
}