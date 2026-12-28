# Q3: Polymorphism
Compile-time: the two overloaded calculateBonus methods. The compiler picks one from the arguments.

Run-time: the overridden calculatePay() and getRole(), called from toString() and totalPayroll().

Each employee prints the correct role although the array is Employee[] because Java chooses an overridden
instance method from the object's actual class at run time (dynamic dispatch), not from the variable's type.
