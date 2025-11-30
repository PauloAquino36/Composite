package Composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SistemaArquivosTest {

    @Test
    void deveRetornarEstruturaSistemaArquivos() {
        Pasta pasta1 = new Pasta("Documentos");
        Arquivo arquivo11 = new Arquivo("relatorio.pdf", 512);
        Arquivo arquivo12 = new Arquivo("carta.txt", 25);
        pasta1.addElemento(arquivo11);
        pasta1.addElemento(arquivo12);

        Pasta pasta2 = new Pasta("Imagens");
        Arquivo arquivo21 = new Arquivo("foto1.jpg", 2048);
        Arquivo arquivo22 = new Arquivo("foto2.png", 1536);
        pasta2.addElemento(arquivo21);
        pasta2.addElemento(arquivo22);

        Pasta pasta3 = new Pasta("Projetos");
        Arquivo arquivo31 = new Arquivo("Main.java", 150);
        pasta3.addElemento(arquivo31);

        Pasta pastaRaiz = new Pasta("Usuario");
        pastaRaiz.addElemento(pasta1);
        pastaRaiz.addElemento(pasta2);
        pastaRaiz.addElemento(pasta3);

        SistemaArquivos sistema = new SistemaArquivos();
        sistema.setRaiz(pastaRaiz);

        assertEquals("Pasta: Usuario\n" +
                "  Pasta: Documentos\n" +
                "  Arquivo: relatorio.pdf - tamanho: 512 KB\n" +
                "  Arquivo: carta.txt - tamanho: 25 KB\n" +
                "  Pasta: Imagens\n" +
                "  Arquivo: foto1.jpg - tamanho: 2048 KB\n" +
                "  Arquivo: foto2.png - tamanho: 1536 KB\n" +
                "  Pasta: Projetos\n" +
                "  Arquivo: Main.java - tamanho: 150 KB\n", sistema.getEstrutura());
    }

    @Test
    void deveRetornarExcecaoSistemaArquivosSemRaiz() {
        try {
            SistemaArquivos sistema = new SistemaArquivos();
            sistema.getEstrutura();
            fail();
        }
        catch (NullPointerException e) {
            assertEquals("Sistema de arquivos sem raiz", e.getMessage());
        }
    }
}