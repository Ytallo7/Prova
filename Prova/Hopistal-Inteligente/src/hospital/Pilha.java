package hospital;

public class Pilha<T> extends EstruturaDados<T> {
    private T[] elementos;
    private int topo;

    @SuppressWarnings("unchecked")
    public Pilha(int capacidade) {
        elementos = (T[]) new Object[capacidade];
        topo = -1;
    }

    @Override
    public void adicionar(T elemento) {
        if (topo == elementos.length - 1) {
            System.out.println("Pilha cheia!");
            return;
        }
        elementos[++topo] = elemento;
    }

    @Override
    public T remover() {
        if (estaVazia()) {
            System.out.println("Pilha vazia!");
            return null;
        }
        return elementos[topo--];
    }

    @Override
    public T consultar() {
        if (estaVazia()) return null;
        return elementos[topo];
    }

    @Override
    public boolean estaVazia() {
        return topo == -1;
    }

    @Override
    public void exibir() {
        System.out.print("Pilha: ");
        for (int i = 0; i <= topo; i++) {
            System.out.print(elementos[i] + " ");
        }
        System.out.println();
    }
}