# Smart Airport Baggage & Flight Dispatch System

WIA1002 Data Structure | Group 9 | Semester 1, 2026/2027

Our project simulates what happens to a passenger's bags from check-in until the flight leaves. The system will also decide which flight boards next based on priority and scheduled departure time.

## Who's working on what

| Member | Task | Classes |
| --- | --- | --- |
| Yousef | Linked list, queue, stack, undo and menu integration | `CustomLinkedList`, `CustomQueue`, `CustomStack`, `AirportSystem`, `Main` |
| Nafi | Terminal map and shortest routes using Dijkstra's algorithm | `TerminalLocation`, `TerminalGraph` |
| Arkana | Flight scheduling and dispatch | `Flight`, `FlightPriorityQueue` |
| Prince | Passenger check-in, search and removal | `Passenger` |
| Fishee | Baggage tagging, loading and unloading | `BaggageItem` |

## Getting started

1. Clone this repository and open the `SmartAirport` folder in NetBeans using **File > Open Project**.
2. Select JDK 16 for the project. All our Java files are in [src/smartairport](src/smartairport).
3. Run `Main.java` with **Shift + F6**.

We've set up the classes so far. The menu is still empty, so running the project won't print anything yet.

## Working on your part

Create your own branch from `main` before you start coding. Once you've tested your changes, push your branch and open a pull request into `main`. If you need to change a method someone else uses, let them know in the group chat first.
