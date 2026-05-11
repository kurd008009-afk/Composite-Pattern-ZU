# Smart Home Management System – Composite Pattern

## Project Idea
This project demonstrates the **Composite Design Pattern** through a real-world software problem:
managing smart home devices that are organized into a tree hierarchy of rooms, floors, and the home
itself, without writing separate control logic for individual devices and groups of devices.

## Why Composite?
The smart home contains both **individual devices** (a single light, a single fan) and **groups of devices**
(a room, an entire floor). Without the Composite Pattern, the controller must distinguish between the two
cases everywhere. The Composite Pattern solves this by making groups and individuals share one interface,
so the client can call `turnOff()` on a single bulb or on the whole building with identical code.

## Project Structure
- `component/SmartDevice.java` → Component interface
- `leaf/Light.java` → Concrete Leaf
- `leaf/Fan.java` → Concrete Leaf
- `leaf/AirConditioner.java` → Concrete Leaf
- `leaf/SecurityCamera.java` → Concrete Leaf
- `composite/Room.java` → Composite
- `composite/Floor.java` → Composite
- `composite/SmartHome.java` → Root Composite
- `Main.java` → Client / Demo

## How to Run
1. Open the project in any Java IDE.
2. Set `src/` as the source root so package imports resolve correctly.
3. Compile all files.
4. Run `Main.java`.

## Expected Output
The program runs four demos:
- Demo 1 — Turn ON the entire home (all 11 devices, one call)
- Demo 2 — Turn OFF the Ground Floor only
- Demo 3 — Turn OFF the Master Bedroom only
- Demo 4 — Full shutdown of the entire home

## UML
The UML class diagram is included in:
- composite_pattern_smarthome_UML.svg

## Submission Notes
This package includes:
- Report document
- Source code
- README
- UML diagram

