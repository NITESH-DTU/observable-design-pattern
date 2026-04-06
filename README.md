# Observer Pattern Implementation in Java (Push Model)

This project is a clean, decoupled implementation of the **Observer Design Pattern** in Java. It demonstrates the pattern using a real-world analogy: a video channel (like YouTube) and its subscribers.

## Overview

The Observer pattern defines a one-to-many dependency between objects so that when one object (the Observable/Subject) changes state, all its dependents (the Observers) are notified and updated automatically. 

In this specific implementation, we use the **"Push" data model**:
Instead of passing the entire `Channel` object to the subscriber, the channel only "pushes" the exact piece of data the subscriber needs (in this case, the `String` name of the channel). 

* **Observable (`Channel`)**: Maintains a list of subscribers and notifies them by sending its string name.
* **Observer (`Subscriber`)**: Subscribes to channels and receives a string update when the channel triggers a notification.

## Project Structure

* `ChannelInterface.java`: The contract for the Observable (`add`, `remove`, `notifySubscribers`, `videoUpload`).
* `SubscriberInterface.java`: The contract for the Observer (`update(String ch)`, `getName`).
* `Channel.java`: Concrete implementation of the channel.
* `Subscriber.java`: Concrete implementation of the user/subscriber.
* `Main.java`: The entry point to test the implementation.

## Key Design Principles Demonstrated

1. **Loose Coupling:** The `Channel` interacts with `SubscriberInterface` rather than the concrete `Subscriber` class. This means the Channel doesn't care *how* a subscriber is implemented, as long as it fulfills the interface contract.
2. **Strict Encapsulation:** By only passing a `String` in the `update(String channelName)` method, the `Subscriber` is completely prevented from modifying the `Channel` object.
3. **Interface Segregation:** The `SubscriberInterface` only exposes methods necessary for the Channel to interact with it (`update` and `getName`). Mutator methods, like `setName()`, are kept exclusively within the concrete `Subscriber` class to prevent unauthorized state changes by the Observable.

## How to Run

1. Ensure you have the Java Development Kit (JDK) installed.
2. Place all the `.java` files inside a directory named `implementation`.
3. Open your terminal or command prompt, navigate to the parent directory of `implementation`, and compile the code:
   ```bash
   javac implementation/*.java

# Expected output
Subscriber nitesh subscribed to the channel code x
A new video has been uploaded to the channel code_x
Subscriber nitesh has received an update from the channelcode_x
Subscriber nitesh has unsubscribed from the channel code_x
A new video has been uploaded to the channel code x
