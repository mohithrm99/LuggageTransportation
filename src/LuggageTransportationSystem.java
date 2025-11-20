import java.util.NoSuchElementException;

public class LuggageTransportationSystem extends Object {
  // data fields
  private LuggageStack packingCartStack;
  private LuggageStack lostLuggageStack;
  private LuggageQueue conveyorBeltQueue;
  private String airportCode;
  private String[] passengers;
  private int luggageDelivered;
  
  public LuggageTransportationSystem(String airportCode, String[] passengers) {
    packingCartStack = new LuggageStack();
    lostLuggageStack = new LuggageStack();
    conveyorBeltQueue = new LuggageQueue();
    
    if (airportCode == null) {
      throw new IllegalArgumentException("Airport code cannot be empty");
    }
    for (char letter: airportCode.toCharArray()) {
      if (letter < 'A' || letter > 'Z') {
        throw new IllegalArgumentException("Invalid character found");
      }
    }
    if (airportCode.length() != 3) {
      throw new IllegalArgumentException("Airport code must be exactly 3 letters");
    }
    
    if (passengers == null || passengers.length == 0) {
      throw new IllegalArgumentException("Passengers list cannot be null or empty");
    }

    for (String name : passengers) {
      if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("Passenger name cannot be null or blank");
      }
    }
    
    this.airportCode = airportCode;
    this.passengers = passengers;
  }

  public int getLuggageDelivered() {
    return luggageDelivered;
  }

  public String viewPackingCartStack() {
    return packingCartStack.getSummary();
  }

  public String viewConveyorBeltQueue() {
    return conveyorBeltQueue.getSummary();
  }

  public String viewLostLuggageStack() {
    return lostLuggageStack.getSummary();
  }

  public boolean addToPackingCart(Luggage luggage) {
    if (!packingCartStack.contains(luggage)) {
      packingCartStack.push(luggage);
      return true;
    }
    return false;
  }

  public void transferToConveyorBelt() {
    if (packingCartStack.isEmpty()) {
      throw new NoSuchElementException("The packing cart is empty");
    }

    Luggage current = packingCartStack.pop(); // getting the next luggage
    if (current.getDestinationCode().equals(airportCode)) {
      conveyorBeltQueue.enqueue(current);
    } else {
      lostLuggageStack.push(current);
    }
  }

  public boolean deliverLuggage() {
    if (conveyorBeltQueue.isEmpty()) {
      throw new NoSuchElementException("The conveyor belt is empty");
    }
    
    Luggage current = conveyorBeltQueue.dequeue();
    for (String passenger : passengers) {
      if (passenger.equals(current.getOwner())) {
        luggageDelivered++;
        return true;
      }
    }

    lostLuggageStack.push(current);
    return false;
  }

  public Luggage viewNextToTransfer() {
    return packingCartStack.peek();
  }

  public Luggage viewNextToDeliver() {
    return conveyorBeltQueue.peek();
  }

  public String findLuggageLocation(Luggage luggage) {
    String location;
    if (packingCartStack.contains(luggage)) {
      location = "Found in Packing Cart";
    } else if (conveyorBeltQueue.contains(luggage)) {
      location = "Found on Conveyor Belt";
    } else if (lostLuggageStack.contains(luggage)) {
      location = "Found in Lost Luggage";
    } else {
      location = "Luggage Not Found";
    }

    return location;
  }
}
