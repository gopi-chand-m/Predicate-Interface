Predicate<Integer>                A predicate that accepts an
Integer value

  Predicate<String>                 A predicate that accepts a String
value

  i -> i % 2 == 0                   Returns true when the number is
divisible by 2

  i -> i % 2 == 1                   Returns true when the number has
a remainder of 1 after division by
2

  i -> i > 0                        Returns true when the number is
greater than zero

  i -> i >= 18                      Returns true when the number is
at least 18

  s -> s.startsWith("Java")         Returns true when the string
begins with Java
.test(value)                      Executes the predicate condition
and returns a boolean
Important Points
1. Predicate<T> is a predefined functional interface in Java 8.
2. It belongs to the java.util.function package.
3. It accepts one input argument.
4. Its test() method returns a boolean.
5. It can be implemented using a lambda expression.
6. The generic type specifies the input type, such as Integer or
   String.
Predicate Methods
  Method                              Purpose
  test(T t)                         Tests the condition for the given
input

  and(Predicate other)              Combines two predicates using
logical AND

  or(Predicate other)               Combines two predicates using
logical OR

  negate()                          Reverses the result of a predicate
isEqual(Object targetRef)         Creates a predicate that checks
equality with a target value
Example: Combining Predicates
Predicate<Integer> isEven = n -> n % 2 == 0;
Predicate<Integer> isGreaterThanTen = n -> n > 10;

System.out.println(isEven.and(isGreaterThanTen).test(12)); // true
System.out.println(isEven.or(isGreaterThanTen).test(7));   // false
System.out.println(isEven.negate().test(7));               // true
Note About the String Predicate
A condition such as s -> s.startsWith(s) compares the string with
itself, so it returns true for every non-null string. To check for a
particular prefix, use a fixed value such as
s -> s.startsWith("Java").
How to Run
1. Create a Java project in Eclipse.
2. Create the package com.predefinedfunctionalinterfaces.
3. Create a class named PredicateFunction.
4. Paste the program into the class.
5. Run the class as a Java application.