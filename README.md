# Slot Machine

A simple Slot Machine game written in Java. This project simulates a classic slot machine experience, including spinning reels, random win/loss logic, and user interaction via the console or a GUI.

## Features

- Classic slot machine logic with customizable reels and symbols
- Console-based or GUI user interface (depending on your implementation)
- Tracks user credits, bets, and winnings
- Easily extensible for additional features or visual improvements

## Getting Started

### Prerequisites

- Java 8 or higher
- (Optional) [Maven](https://maven.apache.org/) for dependency management

### Clone the Repository

```bash
git clone https://github.com/kaemiks/Slot-Machine.git
cd Slot-Machine
```

### Compile and Run

#### If using command line:

```bash
javac -d bin src/*.java
java -cp bin SlotMachine
```

_Update the class name as appropriate if your entry class is named differently._

#### If using Maven:

```bash
mvn compile
mvn exec:java -Dexec.mainClass="SlotMachine"
```

## Usage

Once the program is running, follow the prompts to place bets, spin the reels, and see if you win!

You can adjust the initial credits, bet amounts, and other settings in the source code.

## Project Structure

```
Slot-Machine/
├── src/
│   ├── SlotMachine.java
│   └── ... (other classes)
├── bin/         # Compiled classes (if using)
├── README.md
└── pom.xml      # If using Maven
```

## Customization

- Add more symbols or reels by editing the source code
- Implement different UI styles: console, Swing, JavaFX, etc.
- Refactor the logic for modular gameplay or additional bonus features


## Author

- [kaemiks](https://github.com/kaemiks)
