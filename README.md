# CoRec Muscle-to-Machine Finder

A terminal-based Java application that helps CoRec users find alternative equipment for training specific muscle groups.

## The Problem

When machines at the CoRec are busy, finding another way to train the same muscle can be difficult. This application helps users select a muscle group, find matching equipment, and discover exercises they can perform using that equipment.

## Status

Currently in development for the CS193 final project.

## Scope Changes

The original project was planned as a JavaFX desktop application using Maven, Gson, and JSON. I decided to simplify the implementation into a terminal-based Java application using a local CSV file.

This reduces the number of external dependencies and allows me to focus on the core functionality, code quality, and testing while maintaining the original purpose of the project.

## MVP Scope

- Select a target muscle group using a numbered menu.
- Display matching equipment with summaries and CoRec locations.
- Select equipment to view relevant exercises.
- Load equipment and exercise information from a local CSV file.
- Handle invalid user input.

Users will check equipment availability themselves. The application will not track live occupancy.

## How It Works

The application will load equipment information from a local CSV file. Users will select a muscle group through a terminal menu, and the program will search the available equipment data for matching results. Users can then select equipment to view relevant exercises.

The original system diagram will be updated to reflect the revised implementation.

## Tech Stack

- Java 21: application logic and terminal interface.
- Java standard library: file reading, data processing, and user input.
- CSV: local equipment and exercise data storage.
- VS Code: development environment.
- Git and GitHub: version control and documentation.

No external libraries, APIs, or databases are required. Equipment locations were manually verified at the CoRec.

## Project Structure

```text
src/main/java/       Java application source
src/main/resources/  Local CSV equipment data
src/test/java/       Tests for application logic
docs/                Planning documents and diagrams
```

## Roadmap

### MVP

- [x] Define the project problem and initial scope.
- [x] Create the GitHub repository and project structure.
- [x] Revise the project scope and technology stack.
- [ ] Create the Java application and muscle selection menu.
- [ ] Create the local equipment dataset.
- [ ] Implement CSV file reading.
- [ ] Implement muscle-to-equipment matching.
- [ ] Display equipment summaries and locations.
- [ ] Display exercises for selected equipment.
- [ ] Implement input validation and error handling.
- [ ] Test the complete MVP.

### Additional Feature

- [ ] Add detailed exercise instructions.

### Future Features

- [ ] Add a graphical interface.
- [ ] Add a clickable body diagram.
- [ ] Add exercise pictures.
- [ ] Add a visual CoRec equipment map.
- [ ] Explore a mobile-friendly version.

### Final Deliverables

- [ ] Update the system diagram.
- [ ] Complete setup and running instructions.
- [ ] Test the application from a fresh repository clone.
- [ ] Record and upload the video walkthrough.

## Planning Documents

- [Original project design](docs/project-design.pdf)
- [Original Eisenhower matrix PDF](docs/eisenhower-matrix.pdf)
- [Original Eisenhower matrix text](docs/eisenhower-matrix.md)
- [Editable system diagram](docs/system-diagram.drawio)

### Original System Diagram

![Original system diagram](docs/system-diagram.png)
