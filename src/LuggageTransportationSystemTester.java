import java.util.NoSuchElementException;

public class LuggageTransportationSystemTester {
  public static void main(String[] args) {
    if (runAllTests()) {
      System.out.println("All tests passed!");
    } else {
      System.out.println("Some tests failed.");
    }
  }

  public static boolean runAllTests() {
    boolean allPass = true;
    
    allPass &= testStackPush();
    allPass &= testStackPeekIsEmptySizeContains();
    allPass &= testStackPop();
    
    allPass &= testQueueEnqueue();
    allPass &= testQueuePeekIsEmptySizeContains();
    allPass &= testQueueDequeue();
    
    allPass &= testAddToPackingCart();
    allPass &= testTransferToConveyorBelt();
    allPass &= testDeliverLuggage();
    
    return allPass;
  }

  // ======== LuggageStack Test ========
  
  public static boolean testStackPush() {
    LuggageStack testStack = new LuggageStack(); // creating an empty stack
    // creating luggage to add
    Luggage lug1 = new Luggage("Alice", "MSN");
    Luggage lug2 = new Luggage("Alex", "ORD");

    // Test push to an empty stack
    testStack.push(lug1);

    if (testStack.isEmpty()) {
      System.out.println("testStackPush failed: stack should not be empty");
      return false;
    }
    if (testStack.top == null) {
      System.out.println("testStackPush failed: cannot access top");
      return false;
    }
    if (testStack.size() != 1) {
      System.out.println("testStackPush failed: stack's size should be 1");
      return false;
    }
    if (!testStack.contains(lug1)) {
      System.out.println("testStackPush failed: stack should contain lug1");
      return false;
    }
    if (testStack.top.getNext() != null) {
      System.out.println("testStackPush failed: top has a next node");
      return false;
    }

    // Test push to a nonempty stack
    testStack.push(lug2);

    if (testStack.isEmpty()) {
      System.out.println("testStackPush failed: stack should not be empty");
      return false;
    }
    if (testStack.top == null) {
      System.out.println("testStackPush failed: cannot access top");
      return false;
    }
    if (testStack.size() != 2) {
      System.out.println("testStackPush failed: stack's size should be 2");
      return false;
    }
    if (!testStack.contains(lug2)) {
      System.out.println("testStackPush failed: stack should contain lug2");
      return false;
    }
    if (!testStack.top.getData().equals(lug2)) {
      System.out.println("testStackPush failed: top is not lug2");
      return false;
    }
    if (testStack.top.getNext() == null) {
      System.out.println("testStackPush failed: top doesn't have a next node");
      return false;
    }

    return true;
  }

  public static boolean testStackPeekIsEmptySizeContains() {
    LuggageStack test = new LuggageStack();
    
    if (!test.isEmpty()) {
      System.out.println("testStackPeekIsEmptySizeContains failed: stack should be empty!");
      return false;
    }
    
    Luggage lug1 = new Luggage("Alice", "MSN");
    test.push(lug1);
    
    if (test.top == null) {
      System.out.println("testStackPeekIsEmptySizeContains failed: cannot access top");
      return false;
    }
    
    if (test.isEmpty()) {
      System.out.println("testStackPeekIsEmptySizeContains failed: stack should not be empty!");
      return false;
    }
    
    if (test.size() != 1) {
      System.out.println("testStackPeekIsEmptySizeContains failed: stack's size should be 1");
      return false;
    }
    
    if (!test.contains(lug1)) {
      System.out.println("testStackPeekIsEmptySizeContains failed: stack should contain lug1");
      return false;
    }
    
    Luggage peekLug = test.peek();
    if (!peekLug.equals(lug1)) {
      System.out.println("testStackPeekIsEmptySizeContains failed:");
      System.out.println("Actual luggage peeked is: " + peekLug.toString());
      System.out.println("Expected luggage peeked is: " + lug1.toString());
      return false;
    }
    
    String expectedSummary = "Stack Summary:\nLuggage (Owner: Alice) -> "
        + "Destination: MSN";
    if (test.size() != 1 || !test.getSummary().equals(expectedSummary)) {
      System.out.println("testStackPeekIsEmptySizeContains failed:");
      System.out.println("Actual Size after Peek is: " + test.size());
      System.out.println("Expected Size after Peek is: " + 1);
      System.out.println("Actual Summary after Peek is: " + test.getSummary());
      System.out.println("Expected Summary after Peek is: " + expectedSummary);
      return false;
    }
    
    return true;
  }

  public static boolean testStackPop() {
    LuggageStack testStack = new LuggageStack(); // creating an empty stack
    // creating luggage to add
    Luggage lug1 = new Luggage("Alice", "MSN");
    Luggage lug2 = new Luggage("Alex", "ORD");

    // Test popping from stack with size = 1
    testStack.push(lug1);
    Luggage popped = testStack.pop(); // holds popped luggage

    if (!testStack.isEmpty()) {
      System.out.println("testStackPop failed: stack should be empty");
      return false;
    }
    if (testStack.top != null) {
      System.out.println("testStackPop failed: top has a reference");
      return false;
    }
    if (testStack.size() != 0) {
      System.out.println("testStackPop failed: stack's size should be 0");
      return false;
    }
    if (!popped.equals(lug1)) {
      System.out.println("testStackPop failed: pop didn't return the top");
      return false;
    }

    // Test popping from stack with size > 1
    testStack.push(lug1);
    testStack.push(lug2);
    popped = testStack.pop();

    if (testStack.isEmpty()) {
      System.out.println("testStackPop failed: stack should not be empty");
      return false;
    }
    if (testStack.top == null) {
      System.out.println("testStackPop failed: cannot access top");
      return false;
    }
    if (testStack.size() != 1) {
      System.out.println("testStackPop failed: stack's size should be 1");
    }
    if (!popped.equals(lug2)) {
      System.out.println("testStackPop failed: pop didn't return the top");
      return false;
    }
    if (!testStack.top.getData().equals(lug1)) {
      System.out.println("testStackPop failed: top wasn't reassigned properly");
      return false;
    }

    return true;
  }
  
  // ======== LuggageQueue Test ========

  public static boolean testQueueEnqueue() {
    LuggageQueue testQueue = new LuggageQueue(); // creating an empty queue
    // creating luggage to add
    Luggage lug1 = new Luggage("Alice", "MSN");
    Luggage lug2 = new Luggage("Alex", "ORD");

    // Test enqueue to an empty queue
    testQueue.enqueue(lug1);
    
    if (testQueue.isEmpty()) {
      System.out.println("testQueueEnqueue failed: queue should not be empty");
      return false;
    }
    if (testQueue.front == null) {
      System.out.println("testQueueEnqueue failed: cannot access front");
      return false;
    }
    if (testQueue.back == null) {
      System.out.println("testQueueEnqueue failed: cannot access back");
      return false;
    }
    if (testQueue.size() != 1) {
      System.out.println("testQueueEnqueue failed: queue's size should be 1");
      return false;
    }
    if (!testQueue.contains(lug1)) {
      System.out.println("testQueueEnqueue failed: queue should contain lug1");
      return false;
    }
    if (testQueue.front.getNext() != null) {
      System.out.println("testQueueEnqueue failed: top has a next node");
      return false;
    }

    // Test enqueue to a nonempty queue
    testQueue.enqueue(lug2);

    if (testQueue.isEmpty()) {
      System.out.println("testQueueEnqueue failed: queue should not be empty");
      return false;
    }
    if (testQueue.front == null) {
      System.out.println("testQueueEnqueue failed: cannot access front");
      return false;
    }
    if (testQueue.back == null) {
      System.out.println("testQueueEnqueue failed: cannot access back");
      return false;
    }
    if (testQueue.size() != 2) {
      System.out.println("testQueueEnqueue failed: queue's size should be 2");
      return false;
    }
    if (!testQueue.contains(lug2)) {
      System.out.println("testQueueEnqueue failed: queue should contain lug2");
      return false;
    }
    if (!testQueue.back.getData().equals(lug2)) {
      System.out.println("testQueueEnqueue failed: back is not lug2");
      return false;
    }

    return true;
  }

  public static boolean testQueuePeekIsEmptySizeContains() {
    LuggageQueue test = new LuggageQueue();
    
    if (!test.isEmpty()) {
      System.out.println("testQueuePeekIsEmptySizeContains failed: queue should be empty!");
      return false;
    }
    
    Luggage lug1 = new Luggage("Alice", "MSN");
    test.enqueue(lug1);
    
    if (test.front == null) {
      System.out.println("testStackPeekIsEmptySizeContains failed: cannot access front");
      return false;
    }
    
    if (test.back == null) {
      System.out.println("testStackPeekIsEmptySizeContains failed: cannot access back");
      return false;
    }
    
    if (test.isEmpty()) {
      System.out.println("testQueuePeekIsEmptySizeContains failed: queue should not be empty!");
      return false;
    }
    
    if (test.size() != 1) {
      System.out.println("testQueuePeekIsEmptySizeContains failed: queue's size should be 1");
      return false;
    }
    
    if (!test.contains(lug1)) {
      System.out.println("testQueuePeekIsEmptySizeContains failed: queue should contain lug1");
      return false;
    }
    
    Luggage peekLug = test.peek();
    if (!peekLug.equals(lug1)) {
      System.out.println("testQueuePeekIsEmptySizeContains failed:");
      System.out.println("Actual luggage peeked is: " + peekLug.toString());
      System.out.println("Expected luggage peeked is: " + lug1.toString());
      return false;
    }
    
    String expectedSummary = "Queue Summary:\nLuggage (Owner: Alice) -> "
        + "Destination: MSN";
    if (test.size() != 1 || !test.getSummary().equals(expectedSummary)) {
      System.out.println("testQueuePeekIsEmptySizeContains failed:");
      System.out.println("Actual Size after Peek is: " + test.size());
      System.out.println("Expected Size after Peek is: " + 1);
      System.out.println("Actual Summary after Peek is: " + test.getSummary());
      System.out.println("Expected Summary after Peek is: " + expectedSummary);
      return false;
    }
    
    return true;
  }

  public static boolean testQueueDequeue() {
    LuggageQueue testQueue = new LuggageQueue(); // creating an empty queue
    // creating luggage to add
    Luggage lug1 = new Luggage("Alice", "MSN");
    Luggage lug2 = new Luggage("Alex", "ORD");

    // Test dequeue from queue with size = 1
    testQueue.enqueue(lug1);
    Luggage popped = testQueue.dequeue(); // holds popped luggage

    if (!testQueue.isEmpty()) {
      System.out.println("testQueueDequeue failed: queue should be empty");
      return false;
    }
    if (testQueue.front != null) {
      System.out.println("testQueueDequeue failed: front has a reference");
      return false;
    }
    if (testQueue.back != null) {
      System.out.println("testQueueDequeue failed: back has a reference");
      return false;
    }
    if (testQueue.size() != 0) {
      System.out.println("testQueueDequeue failed: queue's size should be 0");
      return false;
    }
    if (!popped.equals(lug1)) {
      System.out.println("testQueueDequeue failed: dequeue didn't return the front");
      return false;
    }

    // Test dequeue from queue with size > 1
    testQueue.enqueue(lug2);
    testQueue.enqueue(lug1);
    popped = testQueue.dequeue(); // holds popped luggage

    if (testQueue.isEmpty()) {
      System.out.println("testQueueDequeue failed: queue should not be empty");
      return false;
    }
    if (testQueue.front == null) {
      System.out.println("testQueueDequeue failed: front doesn't have a reference");
      return false;
    }
    if (testQueue.size() != 1) {
      System.out.println("testQueueDequeue failed: queue's size should be 1");
      return false;
    }
    if (!popped.equals(lug2)) {
      System.out.println("testQueueDequeue failed: dequeue didn't return the front");
      return false;
    }
    if (!testQueue.front.getData().equals(lug1)) {
      System.out.println("testQueueDequeue failed: front wasn't reassigned properly");
      return false;
    }

    return true;
  }
  
  // ======== LuggageTransportationSystem Test ========
  
  public static boolean testAddToPackingCart() {
    // creating a new LuggageTransportationSystem
    String[] passengers = {"John", "Alice", "Alex"};
    LuggageTransportationSystem system = new LuggageTransportationSystem("MSN", passengers);
    // creating luggage to add
    Luggage lug1 = new Luggage("Alice", "MSN");
    boolean result; // this will store the result of calling addToPackingCart()

    // Test adding normal luggage to packing cart
    result = system.addToPackingCart(lug1);
    
    if (!result) {
      System.out.println("testAddToPackingCart failed: adding normal luggage failed");
      return false;
    }

    // Test adding repetitive luggage to packing cart
    result = system.addToPackingCart(lug1);

    if (result) {
      System.out.println("testAddToPackingCart failed: adding repetitive luggage failed");
      return false;
    }

    return true;
  }

  public static boolean testTransferToConveyorBelt() {
    // creating a new LuggageTransportationSystem
    String[] passengers = {"John", "Alice", "Alex"};
    LuggageTransportationSystem system = new LuggageTransportationSystem("MSN", passengers);

    // Test transferring when packing cart is empty
    try {
      system.transferToConveyorBelt();
      System.out.println("testTransferToConveyorBelt failed: transferring an empty packing" +
          " cart failed");
      return false;
    } catch (NoSuchElementException e) {
      // creating so that the empty catch block isn't removed during runtime
      String works = "test passed";
      System.out.println(works);
    } catch (Exception e) {
      System.out.println("testTransferToConveyorBelt failed: transferring an empty packing" +
          " cart threw an exception");
      System.out.println(e.getMessage());
      return false;
    }

    // Test transferring normal luggage to conveyor belt
    // creating luggage to add
    Luggage lug1 = new Luggage("Alice", "MSN");
    Luggage lug2 = new Luggage("Alex", "ORD");

    // adding luggage to packing cart
    system.addToPackingCart(lug2);
    system.addToPackingCart(lug1);

    try {
      system.transferToConveyorBelt();
      if (!system.findLuggageLocation(lug1).equals("Found on Conveyor Belt")) {
        System.out.println("testTransferToConveyorBelt failed: lug1 was not transferred to" +
            " the right location");
        return false;
      }
    } catch (Exception e) {
      System.out.println("testTransferToConveyorBelt failed: transferring normal luggage" +
          " threw an exception");
      System.out.println(e.getMessage());
      return false;
    }

    // Test transferring luggage with incorrect airportCode to conveyor belt
    try {
      system.transferToConveyorBelt();
      if (!system.findLuggageLocation(lug2).equals("Found in Lost Luggage")) {
        System.out.println("testTransferToConveyorBelt failed: lug2 was not transferred to" +
            " the right location");
        return false;
      }
    } catch (Exception e) {
      System.out.println("testTransferToConveyorBelt failed: transferring incorrect airport" +
          " code threw an exception");
      System.out.println(e.getMessage());
      return false;
    }

    return true;
  }

  public static boolean testDeliverLuggage() {
    // creating a new LuggageTransportationSystem
    String[] passengers = {"Alice", "Alex"};
    LuggageTransportationSystem system = new LuggageTransportationSystem("MSN", passengers);

    // Test delivering when conveyor belt is empty
    try {
      system.deliverLuggage();
      System.out.println("testDeliverLuggage failed: transferring an empty conveyor belt failed");
      return false;
    } catch (NoSuchElementException e) {
      // creating so that the empty catch block isn't removed during runtime
      String works = "test passed";
      System.out.println(works);
    } catch (Exception e) {
      System.out.println("testDeliverLuggage failed: transferring an empty conveyor belt" +
          " threw an exception");
      System.out.println(e.getMessage());
      return false;
    }

    // Test delivering luggage when the passenger is found
    // creating luggage to add
    Luggage lug1 = new Luggage("Alice", "MSN");
    Luggage lug2 = new Luggage("John", "MSN");

    // adding luggage to packing cart
    system.addToPackingCart(lug2);
    system.addToPackingCart(lug1);

    // transferring to conveyor belt
    system.transferToConveyorBelt();
    system.transferToConveyorBelt();

    // delivering luggage
    boolean result = system.deliverLuggage();

    if (!result) {
      System.out.println("testDeliverLuggage failed: delivering luggage when passenger is" +
          " found failed");
      return false;
    }
    if (!system.findLuggageLocation(lug1).equals("Luggage Not Found") &&
        !system.findLuggageLocation(lug1).equals("No Luggage Found")) {
      System.out.println("testDeliverLuggage failed: lug1 was not removed from system");
      System.out.println(system.findLuggageLocation(lug1));
      return false;
    }
    if (system.getLuggageDelivered() != 1) {
      System.out.println("testDeliverLuggage failed: luggageDelivered is not 1");
      return false;
    }

    // Test delivering luggage when the passenger is not found
    result = system.deliverLuggage();

    if (result) {
      System.out.println("testDeliverLuggage failed: delivering luggage when passenger is" +
          " not found failed");
      return false;
    }
    if (!system.findLuggageLocation(lug2).equals("Found in Lost Luggage")) {
      System.out.println("testDeliverLuggage failed: lug2 is not in lost luggage");
      return false;
    }
    if (system.getLuggageDelivered() != 1) {
      System.out.println("testDeliverLuggage failed: luggageDelivered was unnecessarily changed");
    }

    return true;
  }
}