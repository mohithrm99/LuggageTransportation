
public class LuggageQueue implements QueueADT<Luggage> {
  // data fields
  protected LinkedNode<Luggage> front;
  protected LinkedNode<Luggage> back;
  private int size;

  public LuggageQueue() {
    front = null;
    back = null;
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
  public void enqueue(Luggage value) {
    LinkedNode<Luggage> newNode = new LinkedNode<Luggage>(value); // creating a node with value
    if (isEmpty()) {
      back = newNode;
      front = newNode;
    } else {
      back.setNext(newNode); // setting current back's next to the new node
      back = newNode; // setting new node as the back of the queue
    }
    size++;
  }

  @Override
  public Luggage dequeue() {
    if (isEmpty()) { // if the queue is empty, return null
      return null;
    } else {
      Luggage data = front.getData(); // getting the data
      front = front.getNext(); // setting front to the next node
      size--;
      if (size == 0) {
        back = null;
      }
      return data; // returning data
    }
  }

  @Override
  public Luggage peek() {
    if (isEmpty()) { // if the queue is empty, return null
      return null;
    } else {
      return front.getData(); // returning the data in the front node
    }
  }

  @Override
  public void clear() {
    // setting front and back to null removes the connection to the data, clearing the queue
    front = null;
    back = null;
    size = 0;
  }

  public boolean contains(Luggage value) {
    LinkedNode<Luggage> temp = front; // we will being using this to traverse the queue
    
    while (temp != null) {
      // checking if the luggage at this node matches the specific element
      if (temp.getData().equals(value)) {
        return true;
      }
      temp = temp.getNext();
    }
    // returning false if we exit the while loop since that means that luggage isn't in the queue
    return false;
  }

  public String getSummary() {
    String summary = "Queue Summary:";
    if (isEmpty()) {
      return summary + "\n";
    } else {
      LinkedNode<Luggage> current = front;
      while (current != null) {
        summary += "\n" + current.getData().toString();
        current = current.getNext();
      }
    }
    return summary;
  }
}