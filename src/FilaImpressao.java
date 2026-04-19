public class FilaImpressao {

    private Fila fila;

    public FilaImpressao(int max) {
        this.fila = new Fila(max);
    }

    public void adicionarDocumento(Documento doc) {
        System.out.println("adicionado na fila: " + doc.toString());
        fila.enfileirar(doc);
    }


    public void imprimirProximo() {
        Documento doc = fila.desenfileirar();

        if (doc != null) {
            System.out.println("imprimindo " + doc.toString());
        } else {
            System.out.println("nada para imprimir");
        }
    }

    public void mostrarFila() {
        System.out.println("quantidade na fila: " + fila.getTotalElementos());
        fila.exibirFilaInterna();
        System.out.println("");
    }


    public static void main(String[] args) {

        FilaImpressao sistema = new FilaImpressao(5);

        sistema.adicionarDocumento(new Documento("Relatorio_Mensal.pdf", 4500));
        sistema.adicionarDocumento(new Documento("Contrato.docx", 250));
        sistema.adicionarDocumento(new Documento("Projeto.pptx", 12000));

        sistema.mostrarFila();

        sistema.imprimirProximo();
        sistema.mostrarFila();

        sistema.imprimirProximo();
        sistema.imprimirProximo();

        sistema.imprimirProximo();
    }
}