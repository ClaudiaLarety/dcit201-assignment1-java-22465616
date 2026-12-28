# Q2: Inheritance

    Vehicle
    |-- Trotro
    |-- Taxi
    `-- IntercityBus
        `-- VipBus

## Overriding getRegistrationNumber() in Taxi

    Taxi.java:20: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
        public String getRegistrationNumber() { return "x"; }
                      ^
      overridden method is final
    1 error

The method is declared final in Vehicle, so no subclass may replace it.
