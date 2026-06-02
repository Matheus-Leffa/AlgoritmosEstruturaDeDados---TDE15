public class ArvoreBinariaBusca {
    private No raiz;

    public ArvoreBinariaBusca(){
        this.raiz = null;
    }

    public void inserir(int valor){
        raiz = inserirRec(raiz, valor);
    }

    private No inserirRec(No atual, int valor){
        if(atual == null){
            atual = new No(valor);
            return atual;
        }

        if(valor < atual.valor){
            atual.esquerda = inserirRec(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = inserirRec(atual.direita, valor);
        }

        return atual;
    }

    public boolean buscar(int valor){
        return buscarRec(raiz, valor);
    }

    private boolean buscarRec(No atual, int valor){
        if(atual == null){
            return false;
        }

        if(valor == atual.valor){
            return true;
        }

        if(valor < atual.valor){
            return buscarRec(atual.esquerda, valor);
        } else {
            return buscarRec(atual.direita, valor);
        }
    }

    public void remover(int valor){
        raiz = removerRec(raiz, valor);
    }

    private No removerRec(No atual, int valor){
        if(atual == null){
            return raiz;
        }

        if(valor < atual.valor){
            atual.esquerda = removerRec(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = removerRec(atual.direita, valor);
        } else {
            if(atual.esquerda == null && atual.direita == null){
                return null;
            } else if (atual.esquerda == null) {
                return atual.direita;
            } else if (atual.direita == null) {
                return atual.esquerda;
            } else {
                No sucessor = buscarMenor(atual.direita);
                atual.valor = sucessor.valor;
                atual.direita = removerRec(atual.direita, sucessor.valor);
            }

            return atual;
        }


        return null;
    }

    private No buscarMenor(No atual){
        while(atual.esquerda != null){
            atual = atual.esquerda;
        }
        return atual;
    }

    public void imprimirEmOrdem(){
        System.out.println("Em ordem: ");
        imprimirEmOrdemRecursivo(raiz);
        System.out.println();
    }

    private void imprimirEmOrdemRecursivo(No atual){
        if(atual != null){
            imprimirEmOrdemRecursivo(atual.esquerda);
            System.out.println(atual.valor + " ");
            imprimirEmOrdemRecursivo(atual.direita);
        }
    }

    public void imprimirPreOrdem() {
        System.out.println("Pré-Ordem:");
        imprimirPreOrdemRecursivo(raiz);
        System.out.println();
    }

    private void imprimirPreOrdemRecursivo(No atual) {
        if (atual != null) {
            System.out.print(atual.valor + " ");
            imprimirPreOrdemRecursivo(atual.esquerda);
            imprimirPreOrdemRecursivo(atual.direita);
        }
    }

    public void imprimirPosOrdem() {
        System.out.println("Pós-Ordem:");
        imprimirPosOrdemRecursivo(raiz);
        System.out.println();
    }

    private void imprimirPosOrdemRecursivo(No atual) {
        if (atual != null) {
            imprimirPosOrdemRecursivo(atual.esquerda);
            imprimirPosOrdemRecursivo(atual.direita);
            System.out.print(atual.valor + " ");
        }
    }

    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(No atual) {
        if (atual == null) {
            return -1;
        }

        return 1 + Math.max(
                alturaRec(atual.esquerda),
                alturaRec(atual.direita)
        );
    }

    public int contarNos() {
        return contarNosRec(raiz);
    }

    private int contarNosRec(No atual) {
        if (atual == null) {
            return 0;
        }

        return 1
                + contarNosRec(atual.esquerda)
                + contarNosRec(atual.direita);
    }

    public int contarFolhas() {
        return contarFolhasRec(raiz);
    }

    private int contarFolhasRec(No atual) {
        if (atual == null) {
            return 0;
        }

        if (atual.esquerda == null && atual.direita == null) {
            return 1;
        }

        return contarFolhasRec(atual.esquerda)
                + contarFolhasRec(atual.direita);
    }

    public int profundidadeNo(int valor) {
        return profundidadeRec(raiz, valor, 0);
    }

    private int profundidadeRec(No atual, int valor, int profundidade) {
        if (atual == null) {
            return -1;
        }

        if (atual.valor == valor) {
            return profundidade;
        }

        if (valor < atual.valor) {
            return profundidadeRec(
                    atual.esquerda,
                    valor,
                    profundidade + 1
            );
        } else {
            return profundidadeRec(
                    atual.direita,
                    valor,
                    profundidade + 1
            );
        }
    }
}
