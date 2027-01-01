# Java Programming Lab

Java programs from my BCA lab practicals.

## [ATM Simulator](./ATM.java)

I used a loop and `Scanner` to make a simple ATM menu. You can check your balance, deposit money or withdraw it. Each run starts with ₹1,000 and accepts whole rupees only.

Run it from the folder containing `ATM.java` with a JDK installed.

```sh
javac ATM.java
java ATM
```

## [Library Management System](./LibrarySystem.java)

Register a book with a unique ID and title. Issue it to a reader, check who has it and record its return.

## [Inventory Management System](./InventorySystem.java)

Add products by ID, receive stock and record sales. A sale cannot exceed the available quantity.

## [Student Record Management](./StudentRecord.java)

Use roll numbers to add, find, update and delete student records. Marks range from 0 to 100.

## Running the programs

Open a terminal in this folder with JDK 8 or later installed. Compile once and run one program at a time.

```sh
javac ATM.java LibrarySystem.java InventorySystem.java StudentRecord.java
java ATM
java LibrarySystem
java InventorySystem
java StudentRecord
```

The three record systems start empty. Choose 1 to add a record, then 2 to list records. IDs are case-sensitive. All data resets when the program exits.
