# SafeRoute

## Project Goal

SafeRoute is a personal travel safety application designed to help people feel safer when traveling alone. The idea came from concerns about personal safety during transportation, especially in Vietnam. My long-term goal is to develop SafeRoute into an application that can be used by people around the world.

For this project, I developed a Java console prototype that simulates the main safety features.

## MVP Scope

The current version of SafeRoute allows users to:

- Enter their starting location, destination, and planned route.
- Enter and view vehicle information.
- Add, view, and remove emergency contacts.
- Simulate GPS location updates and detect route deviations.
- Calculate risk scores based on simulated travel conditions.
- Request safety check-ins when potential risks are detected.
- Simulate emergency alerts to trusted contacts.
- Confirm safe arrival at the destination.
- Manually activate emergency alerts.
- Customize the safety check-in response timeout.
- Save and view trip information using local text files.

This version does not use real GPS tracking or send actual emergency notifications. Emergency contacts are stored during the current session, while trip history is saved in a local text file.

## Program Logic

SafeRoute uses a risk scoring system to monitor the user's simulated trip.

- Each location update represents five minutes of simulated travel.
- Each location update outside the planned route increases the risk score by 10 points.
- Returning to the planned route resets the route-related risk to 0.
- When the risk score reaches 40 while the user is off route, the program requests a safety check-in.
- If the user confirms that they are unsafe, the program simulates an emergency alert.
- If the user does not respond within the selected timeout, the program checks their location again. If they are still off route, it adds 30 risk points and simulates an emergency alert.
- When the user reaches the destination, the program requests safe arrival confirmation. Each missed confirmation adds 20 risk points. An emergency alert is simulated when the total risk score reaches 70 or higher.
- Users can also manually activate an emergency alert, which sets the risk score to 100.

The default safety check-in timeout is 10 minutes, which users can change in Safety Settings. For demonstration purposes, the response timers use seconds instead of minutes. The risk scoring system is designed for this simulation and is not intended for real-world safety decisions.

## Future Plans

In future versions, I hope to add:

- Real-time GPS tracking and interactive maps.
- Live location sharing with trusted friends and family.
- Real notifications to emergency contacts.
- Offline location storage and synchronization when an internet connection becomes available.
- A graphical user interface and mobile application.
- Persistent storage for emergency contacts.

## Tech Stack

- **Programming Language:** Java
- **Libraries and Tools:** Scanner, ArrayList, AtomicBoolean, Thread, FileWriter, PrintWriter
- **Development Environment:** Visual Studio Code (VS Code)
- **Version Control:** Git and GitHub
- **Data Storage:** Local text files
- **External APIs:** None

## Project Status

The SafeRoute MVP has been completed and manually tested with different scenarios, including route deviations, unanswered safety check-ins, successful arrivals, emergency alerts, and trip history storage.

The current version serves as a working console prototype and a foundation for future development.
