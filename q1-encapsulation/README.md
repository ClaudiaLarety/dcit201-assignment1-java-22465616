# Question 1: Encapsulation

There is no setBalance() because the balance should only change through
deposit, withdraw and transfer, which check the rules.

There is no getPin() because the PIN is secret. The class checks it
internally, so outside code never needs to read it.

If balance were public, any code could change it to a fake or negative
amount, skipping the PIN check, daily limit and transaction count.