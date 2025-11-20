
public interface StackADT<T> {

  public boolean isEmpty();

  public int size();

  public void push(T value);

  public T pop();

  public T peek();

  public void clear();

  public boolean contains(T value);
}
