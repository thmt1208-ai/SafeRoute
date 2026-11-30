# SafeRoute

A Java console application that simulates personal travel safety monitoring.

## The Problem

SafeRoute was designed to help people feel safer when traveling alone. The idea came from concerns about personal safety during transportation, especially in Vietnam.

The goal is to detect unexpected route deviations, request safety confirmations, and simulate emergency alerts when potential risks are detected. My long-term goal is to develop SafeRoute into an application that can be used by people around the world.

## How It Works

SafeRoute allows users to create a trip, enter their planned route and vehicle information, and manage emergency contacts.

The program simulates GPS location updates and uses a risk scoring system to monitor travel conditions.

- Each location update represents five minutes of simulated travel.
- Each off-route location update adds 10 risk points.
- Returning to the planned route resets route-related risk.
- When the risk score reaches the warning threshold of 40, the program requests a safety check-in if no warning has already been issued.
- If the user confirms that they are unsafe, the program simulates an emergency alert.
- If the user misses a check-in and remains off route, the program adds 30 risk points and simulates an emergency alert.
- When the user reaches the destination, the program requests safe arrival confirmation.
- Each missed arrival confirmation adds 20 risk points.
- An emergency alert is simulated when the total risk score reaches 70 or higher during arrival monitoring.
- Manually activating an emergency alert during an active trip sets the risk score to 100.

The program uses background threads to manage safety check-in and arrival confirmation timers.

Users can customize their safety check-in response timeout through Safety Settings. For demonstration purposes, response timers use seconds instead of minutes.

Trip history and emergency contacts are stored in local text files and can be accessed after restarting the program.

### System Diagram

![SafeRoute System Architecture](docs/SafeRoute%20-system%20architecture.png)

## Tech Stack

- **Programming Language:** Java
- **Libraries and Tools:** Scanner, ArrayList, AtomicBoolean, Thread, File, FileWriter, PrintWriter
- **Development Environment:** Visual Studio Code (VS Code)
- **Version Control:** Git and GitHub
- **Data Storage:** Local text files
- **External APIs:** None

## How to Run

### Requirements

- Java Development Kit (JDK 8 or newer)
- Git
- A terminal or command prompt

Make sure Java and Git are installed before running the project.

### Setup Instructions

1. Clone the repository:

   ```bash
   git clone https://github.com/thmt1208-ai/SafeRoute.git
   ```

2. Navigate to the project folder:

   ```bash
   cd SafeRoute
   ```

3. Compile the Java source files:

   ```bash
   javac src/*.java
   ```

4. Run the application:

   ```bash
   java -cp src Main
   ```

No external libraries, API keys, or internet connection are required to run the application after cloning.

## Example Input and Output

After running the application, the main menu will appear:

```text
===== SafeRoute =====
1. Start a new trip
2. View trip information
3. Manage emergency contacts
4. View trip history
5. Emergency menu
6. Safety settings
7. Exit
Enter your choice:
```

### Example Trip

- Starting location: Home
- Destination: School
- Route stop: Library
- Vehicle type: Taxi
- License plate: ABC123
- Driver name: Alex

The planned route is Home, Library, and School.

If the user updates their current location to Mall, which is outside the planned route, the program displays:

```text
Current location: Mall
Elapsed time: 5 minutes
Risk score: 10
Risk level: MEDIUM
```

After four consecutive off-route updates in a new trip, the risk score reaches 40 and the program requests a safety check-in:

```text
===== SAFETY CHECK-IN =====
Are you safe?
Type YES to confirm your safety.
Type NO if you need help.
Response timeout: 10 seconds (demo).
```

If the user does not respond within the timeout and remains off route, the program simulates an emergency alert.

## Roadmap

### MVP Features

- [x] Create trips and enter planned routes
- [x] Store and display vehicle information
- [x] Add, view, and remove emergency contacts
- [x] Simulate GPS location updates
- [x] Detect route deviations
- [x] Implement risk scoring
- [x] Implement safety check-in timers
- [x] Simulate emergency alerts
- [x] Confirm safe arrival at the destination
- [x] Save and view trip history
- [x] Test different travel scenarios

### Additional Features

- [x] Customizable safety check-in response timeout
- [x] Persistent emergency contact storage (Schedule Feature)

Persistent emergency contact storage was developed on the `feature/persistent-contacts` branch.

The feature was tested by adding and removing emergency contacts, restarting the application, and checking whether the changes were saved correctly. The original MVP was also tested before merging the feature into the main branch.

### Future Plans

- [ ] Real-time GPS tracking and interactive maps
- [ ] Live location sharing with trusted friends and family
- [ ] Real notifications to emergency contacts
- [ ] Offline location storage and synchronization
- [ ] Graphical user interface
- [ ] Mobile application

## Project Status

The SafeRoute MVP has been completed and manually tested with different scenarios, including route deviations, missed safety check-ins, successful arrivals, emergency alerts, trip history storage, and persistent emergency contact storage.

The current version serves as a working Java console prototype and a foundation for future development.

This version does not use real GPS tracking or send actual emergency notifications. The risk scoring system is intended for simulation only and is not designed for real-world safety decisions.

## Demo
Video walkthrough link will be added after recording.
[Watch the SafeRoute Video Walkthrough](https://youtu.be/WNDrBRJt60A?si=e2Z8aNTaLqF0RUsG)
