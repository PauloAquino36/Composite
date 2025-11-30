package Composite;

public class SistemaArquivos {

    private Elemento raiz;

    public void setRaiz(Elemento raiz) {
        this.raiz = raiz;
    }

    public String getEstrutura() {
        if (this.raiz == null) {
            throw new NullPointerException("Sistema de arquivos sem raiz");
        }
        return this.raiz.exibir();
    }
}
