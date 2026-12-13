# Project_BlackJack

A console-based Blackjack game written in Java for Fundamentals of Software Design and Development (SYST17796)

## Team

- Simon Jaramillo (group leader)
- Baldeep Johal
- Gurnoor Gill
- Michelle Prasad
- Abdul-Samad Ajibodu

## Folder structure

- `src/main/java/` – Java source code 
- `src/test/java/` – JUnit 5 tests
- `docs/` – Deliverable 1, 2 and 3 PDFs
- `uml/` – class diagrams 
- `pom.xml` – Maven project file

## How to run

**Main class:** `ca.sheridancollege.project.BlackjackApp`

1. Clone the repo: `git clone https://github.com/Gill-G/Project_BlackJack.git`
2. Open it as a Maven project:
   - **Eclipse:** File → Import → Maven → Existing Maven Projects → select the folder
   - **NetBeans:** File → Open Project → select the folder
3. Run `BlackjackApp.java` and play in the console.

Requires JDK 17 or newer.

## How to play

- 1–4 players, each starting with 1000 coins. The minimum bet is 10
- Each turn, choose (h)it, (s)tand or (d)ouble down (ex. type "h" to hit)
- The dealer hits until 17 or more. Blackjack pays 3:2.
- The game ends when everyone stops or runs out of coins. The player with the most coins wins.

## Team workflow

- Pull before you start working.
- Commit straight to `main` with a clear message.
- Add your `@author` name and date to every file you create or change.
