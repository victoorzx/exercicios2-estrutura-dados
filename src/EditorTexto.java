public class EditorTexto {

    private Pilha pilhaDesfazer;
    private Pilha pilhaRefazer;

    private String textoAtual;

    public EditorTexto(int capacidade) {
        this.pilhaDesfazer = new Pilha(capacidade);
        this.pilhaRefazer = new Pilha(capacidade);
        this.textoAtual = "";
    }


    public void inserirTexto(String novoTexto) {
        pilhaDesfazer.empilhar(textoAtual);
        pilhaRefazer.limpar();

        textoAtual += novoTexto;
        System.out.println("texto adicionado: " + novoTexto + " | hash: " + textoAtual.hashCode());
    }

    public void desfazer() {

        if (!pilhaDesfazer.estaVazia()) {
            pilhaRefazer.empilhar(textoAtual);
            textoAtual = pilhaDesfazer.desempilhar();
            System.out.println("desfeito. texto agora: " + textoAtual);
        } else {
            System.out.println("não há o que desfazer");
        }
    }

    public void refazer() {
        if (!pilhaRefazer.estaVazia()) {
            pilhaDesfazer.empilhar(textoAtual);
            textoAtual = pilhaRefazer.desempilhar();
            System.out.println("refeito. texto agora: " + textoAtual);
        } else {
            System.out.println("nao há o que refazer");
        }
    }


    public static void main(String[] args) {

        EditorTexto editor = new EditorTexto(10);

        editor.inserirTexto("SELECT * ");
        editor.inserirTexto("FROM clientes ");

        editor.desfazer();
        editor.refazer();

        editor.inserirTexto("WHERE id = 1;");

        editor.desfazer();
        editor.desfazer();
    }
}