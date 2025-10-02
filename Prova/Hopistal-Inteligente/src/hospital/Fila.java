package hospital;

public class Fila<T> extends EstruturaDados<T> {
    private T[] elementos;
    private int frente, tras, tamanho;

    @SuppressWarnings("unchecked")
    public Fila(int capacidade) {
        elementos = (T[]) new Object[capacidade];
        frente = 0;
        tras = -1;
        tamanho = 0;
    }

    @Override
    public void adicionar(T elemento) {
        if (tamanho == elementos.length) {
            System.out.println("Fila cheia!");
            return;
        }
        tras = (tras + 1) % elementos.length;
        elementos[tras] = elemento;
        tamanho++;
    }

    @Override
    public T remover() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return null;
        }
        T removido = elementos[frente];
        frente = (frente + 1) % elementos.length;
        tamanho--;
        return removido;
    }

    @Override
    public T consultar() {
        if (estaVazia()) return null;
        return elementos[frente];
    }

    @Override
    public boolean estaVazia() {
        return tamanho == 0;
    }

    @Override
    public void exibir() {
        System.out.print("Fila: ");
        for (int i = 0; i < tamanho; i++) {
            int index = (frente + i) % elementos.length;
            System.out.print(elementos[index] + " ");
        }
        System.out.println();
    }
}