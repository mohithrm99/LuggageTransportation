
public interface QueueADT<T> {

  public boolean isEmpty();

  public int size();

  public void enqueue(T value);

  public T dequeue();

  public T peek();

  public void clear();

  public boolean contains(T value);
}
