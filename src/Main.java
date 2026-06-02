
public class Main {
    public static void main(String[] args) {

        ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();

        arvore.inserir(10);
        arvore.inserir(1);
        arvore.inserir(25);
        arvore.inserir(100);

        arvore.remover(10);
        arvore.imprimirEmOrdem();

    }
}