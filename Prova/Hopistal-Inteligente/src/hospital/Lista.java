package hospital;

public class Lista<T> extends EstruturaDados<T> {
    private T[] elementos;
    private int tamanho;

    @SuppressWarnings("unchecked")
    public Lista(int capacidade) {
        elementos = (T[]) new Object[capacidade];
        tamanho = 0;
    }

    @Override
    public void adicionar(T elemento) {
        if (tamanho == elementos.length) {
            System.out.println("Lista cheia!");
            return;
        }
        elementos[tamanho++] = elemento;
    }

    public void adicionarNaPosicao(int posicao, T elemento) {
        if (tamanho == elementos.length) {
            System.out.println("Lista cheia!");
            return;
        }
        for (int i = tamanho; i > posicao; i--) {
            elementos[i] = elementos[i - 1];
        }
        elementos[posicao] = elemento;
        tamanho++;
    }

    @Override
    public T remover() {
        if (estaVazia()) {
            System.out.println("Lista vazia!");
            return null;
        }
        return elementos[--tamanho];
    }

    @Override
    public T consultar() {
        if (estaVazia()) return null;
        return elementos[tamanho - 1];
    }

    @Override
    public boolean estaVazia() {
        return tamanho == 0;
    }

    @Override
    public void exibir() {
        System.out.print("Lista: ");
        for (int i = 0; i < tamanho; i++) {
            System.out.print(elementos[i] + " ");
        }
        System.out.println();
    }
}