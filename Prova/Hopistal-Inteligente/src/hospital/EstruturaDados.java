package hospital;

public abstract class EstruturaDados<T> {
    public abstract void adicionar(T elemento);
    public abstract T remover();
    public abstract T consultar();
    public abstract boolean estaVazia();
    public abstract void exibir();
}
