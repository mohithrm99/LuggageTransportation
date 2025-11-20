
public class LinkedNode<T> {
  // data fields
  private T data; // Data contained within this node.
  private LinkedNode<T> next;// Reference to the next node in the list

  public LinkedNode(T data) {
    this.data = data;
  }

  public LinkedNode(T data, LinkedNode<T> next) {
    this.data = data;
    this.next = next;
  }

  public T getData() {
    return data;
  }

  public LinkedNode<T> getNext() {
    return next;
  }

  public void setNext(LinkedNode<T> next) {
    this.next = next;
  }

  @Override
  public boolean equals(Object o) {
    // ensure o is an instance of LinkedNode
    if (o instanceof LinkedNode<?>) {
      LinkedNode<T> other = (LinkedNode) o;
      // check for deep equality
      return this.equalsHelper(other);
    }

    return false; // o is not a LinkedNode
  }
  
  /*
   * Recursively compares this node to another LinkedNode to check for deep equality.
   * Two nodes are deeply equal if:
   *  They contain equal data values, AND
   *  Both have next references that are either null or deeply equal
   */
  protected boolean equalsHelper(LinkedNode<T> other) {
    // base case: this node has no next. Check if other is also a single-node equivalent
    if(this.next == null){
      return this.data.equals(other.data) && other.next == null;
    }

    // recursive case: This node has a non-null next node in the list
    // Ensure both nodes must have equal data and their next nodes must be deeply equal
    return this.data.equals(other.data) && other.next != null && this.next.equalsHelper(other.next);
  }

  @Override
  public String toString(){
    String s = this.data.toString();
    if(this.next != null) // node connected to next when in the list
      s += " -> ";
    return s;
  }

}
