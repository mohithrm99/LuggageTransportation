
public class LuggageStack implements StackADT<Luggage> {
  // data fields
  protected LinkedNode<Luggage> top;
  private int size;

  public LuggageStack() {
    top = null;
    size = 0;
  }

  @Override
  public boolean isEmpty() {
    if (size == 0) {
      return true;
    } else {
      return false;
    }
  }

  @Override
  public int size() {
    return size;
  }

  @Override
  public void push(Luggage value) {
    if (isEmpty()) { // checking if the stack is empty and if it is, setting this new node to top
      top = new LinkedNode<Luggage>(value);
    } else { // creating a new node and setting it to top
      // creating a new node with the luggage as its data and top as its next node
      LinkedNode<Luggage> newNode = new LinkedNode<Luggage>(value, top);
      top = newNode; // setting the new node to the top node
    }
    size++;
  }

  @Override
  public Luggage pop() {
    if (isEmpty()) { // if the stack is empty, return null
      return null;
    } else {
      Luggage data = top.getData(); // getting the data
      top = top.getNext(); // setting top to the next node
      size--;
      return data; // returning data
    }
  }

  @Override
  public Luggage peek() {
    if (isEmpty()) { // if the stack is empty, return null
      return null;
    } else {
      return top.getData(); // returning the data in the top node
    }
  }

  @Override
  public void clear() {
    top = null; // setting top to null removes the connection to the data, clearing the stack
    size = 0;
  }

  @Override
  public boolean contains(Luggage value) {
    LinkedNode<Luggage> temp = top; // we will being using this to traverse the stack
    
    while (temp != null) {
      // checking if the luggage at this node matches the specific element
      if (temp.getData().equals(value)) {
        return true;
      }
      temp = temp.getNext();
    }
    // returning false if we exit the while loop since that means that luggage isn't in the stack
    return false;
  }

  public String getSummary() {
    String summary = "Stack Summary:";
    if (isEmpty()) {
      return summary + "\n";
    } else {
      LinkedNode<Luggage> current = top;
      while (current != null) {
        summary += "\n" + current.getData().toString();
        current = current.getNext();
      }
    }
    return summary;
  }
}