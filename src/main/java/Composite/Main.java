package Composite;

public class Main {

    public static void main(String[] args) {
        // Criando arquivos
        Arquivo arquivo1 = new Arquivo("documento.txt", 150);
        Arquivo arquivo2 = new Arquivo("imagem.jpg", 2048);
        Arquivo arquivo3 = new Arquivo("relatorio.pdf", 512);
        Arquivo arquivo4 = new Arquivo("codigo.java", 75);

        // Criando pastas
        Pasta pastaDocumentos = new Pasta("Documentos");
        pastaDocumentos.addElemento(arquivo1);
        pastaDocumentos.addElemento(arquivo3);

        Pasta pastaImagens = new Pasta("Imagens");
        pastaImagens.addElemento(arquivo2);

        Pasta pastaProjetos = new Pasta("Projetos");
        pastaProjetos.addElemento(arquivo4);

        // Criando pasta raiz
        Pasta pastaRaiz = new Pasta("Usuario");
        pastaRaiz.addElemento(pastaDocumentos);
        pastaRaiz.addElemento(pastaImagens);
        pastaRaiz.addElemento(pastaProjetos);

        // Criando sistema de arquivos
        SistemaArquivos sistema = new SistemaArquivos();
        sistema.setRaiz(pastaRaiz);

        // Exibindo estrutura
        System.out.println(sistema.getEstrutura());
    }
}
