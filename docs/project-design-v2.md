# CoRec Muscle Finder — Revised Project Design

CS193 Final Project Planning
Revision: December 3, 2026

## 1.1 Problem Statement

When I work out at the CoRec the machines I want to use are always occupied, and I do not always know which other machines can train the same muscle. Finding an alternative can interupt my workout and can leave me waiting for equipment. I want an easy way to find other suitable machines and their locations so I can keep my workout moving.

## 1.2 Project Idea

I will build a terminal-based Java application that allows users to select a muscle group, view matching equipment with summaries and locations, and select equipment to discover relevant exercises.

## 2.1 Eisenhower Matrix

The revised project priorities are documented in the [revised Eisenhower matrix](eisenhower-matrix-v2.md).

The additional feature selected for implementation is detailed exercise instructions.

## 2.2 Tech Stack

- Language: Java 21.
- Interface: Numbered terminal menus.
- User input: Java Scanner.
- Data storage: Local CSV file.
- Data processing: Java standard library and collections.
- Build tools: javac and java.
- Development environment: Visual Studio Code.
- Version control: Git and GitHub.

Equipment locations will be manually verified at the CoRec. Exercise information will be curated manually with source references.

No external dependencies, database, or live occupancy data are required.

## 2.3 Chunked Build Plan

Each milestone will be tested before committing the corresponding changes.

1. Create the initial Java application and muscle selection menu.
2. Create a small CSV dataset containing equipment names, muscles, summaries, locations, and exercises.
3. Implement CSV loading and equipment matching.
4. Display matching equipment and allow users to select an exercise.
5. Implement input validation and test the complete MVP.
6. Implement detailed exercise instructions on a separate feature branch.
7. Test the additional feature and confirm that the original MVP still works before merging.
8. Finalize the README, system diagram, setup instructions, and video walkthrough.

## 2.4 System Diagram

The revised application will load equipment data from a local CSV file, accept muscle selections through the terminal, filter matching equipment, and display exercises for the selected equipment.

The revised system diagram will reflect the final implementation.

## 3.1 Public GitHub Repository

https://github.com/Rafael-Lindemberg/corec-muscle-finder

## 4. Scope Revision

The original project used JavaFX, Gson, Maven, and JSON. The revised implementation removes these dependencies to reduce development complexity and prioritize a functioning, tested application.

The original problem statement and core functionality remain unchanged. The original planning documents are preserved in the repository to document the project's evolution.
