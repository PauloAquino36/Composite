package Composite;

import java.util.ArrayList;
import java.util.List;

public class Pasta extends Elemento {

    private List<Elemento> elementos;

    public Pasta(String nome) {
        super(nome);
        this.elementos = new ArrayList<Elemento>();
    }

    public void addElemento(Elemento elemento) {
        this.elementos.add(elemento);
    }

    public String exibir() {
        String saida = "";
        saida = "Pasta: " + this.getNome() + "\n";
        for (Elemento elemento : elementos) {
            saida += "  " + elemento.exibir();
        }
        return saida;
    }
}
