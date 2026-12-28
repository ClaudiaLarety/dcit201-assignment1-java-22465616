# Q4: Abstraction

## Trying new Notification("a", "b") in main

    NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
            new Notification("a", "b");
            ^
    1 error

An abstract class is incomplete: getChannel(), isValidRecipient() and getCost() have no bodies,
so Java will not create an object of it.

## Why an abstract class and an interface?
Notification is an abstract class because all notifications share state (recipient, message) and code (send()).
Schedulable is an interface because it is only a capability that some channels have (SMS and email, not push).
A class can extend one class but still implement interfaces.
