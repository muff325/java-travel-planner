Java Travel Planner
A Java-based application that helps users organize trips, plan activities, and track estimated travel expenses while staying within a budget.

Video Submission of my Live demo, code walkthrough, etc: https://youtu.be/b2U03LVNjYs

The Problem:
Planning a trip involves keeping track of different destinations, activities, travel dates, and expenses. It can become difficult to organize all this information and keep track of how much money is being sent.

The goal of this project is to create a simple travel planner that allows users to organize their trip information in one place, estimate activity costs, calculate total expenses, and compare their spending with their planned budget.

How it works:
The travel planner is a terminal-based Java application. When the program starts, users can choose to create a new trip or load a previously saved trip.

When creating a trip, users enter the trip name, start date, end date, and budget. They can then add multiple destinations and activities, along with the estimated cost of each activity.

The program displays the trip information and calculates the total estimated expenses and remaining budget. If the expenses exceed the budget, the program displays a warning.

Users can also save their trips to a text file and load them again later, so they do not have to enter the same information every time they use the program.

System Diagram:
The diagram below shows how the main classes work together to manage trip information and file storage.


Features:
- Create trips with a name, start date, end date, and budget.
- Add multiple destinations to each trip
- Add activities with estimated costs
- Calculate total estimated trip expenses
- Calculate the remaining budget
- Display a warning when expenses exceed the budget
- Save trip information to a text file
- Load previously saved trips
- Schedule activities with specific dates and times

Future Plans:
- [x] Add activity scheduling with dates and times.
- [ ] Add weather forecasts for destinations.
- [ ] Generate suggested travel itineraries.
- [ ] Compare expenses across multiple trips.

Tech Stack:
- Language: Java
- IDE: VS Code
- Version control: Git and GitHub
- Data Storage: Plain-text file (trip.txt)
- External APIs: None
- Libraries:
ArrayList for storing multiple destinations and activities
java.io for reading and writing files
java.time.LocalDate for managing trip dates
Scanner for collecting user input


Project Structure:
- Main.java – Handles the menu, user input, and displaying trip information.
- Trip.java – Stores trip details, destinations, and activities, and calculates expenses.
- Activity.java – Stores activity names, estimated costs, scheduled dates, and times.
- FileManager.java – Handles saving and loading trip information.
- docs/ – Contains project documentation and the system diagram.
- .gitignore – Prevents compiled Java files and saved test data from being tracked by Git.

How to Run:
Before running the program, make sure you have:
- Java Development Kit (JDK) installed
- Git installed
- A terminal or command prompt

Step 1: Clone the Repository
git clone https://github.com/muff325/java-travel-planner.git

Step 2: Open the project folder
cd java-travel-planner

Step 3: Compile the Java files
javac src/*.java

Step 4: Run the program
java -cp src Main

It will then give you two options to choose from and you answer the questions and it will automatically move onto the next question whenever you press Enter. At the end, users can choose whether they want to save the trip. Saved information is stored in trip.txt and can be loaded the next time the program runs.

Example output:

<img width="787" height="610" alt="image" src="https://github.com/user-attachments/assets/4091767d-34b0-4b67-86cc-a4a3ea995627" />
