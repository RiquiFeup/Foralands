# LDTS_T05_G04 - FORALANDS

## Game Description

**Foralands** is a top-down adventure RPG where you guide a Hero through dangerous islands and mysterious dungeons. Your goal is to gather resources, upgrade your equipment, complete quests, and clear dungeons of monsters to travel between lands.
As you progress, you must manage your health, upgrade your weapons from wood to stone, and strategize your combat against enemies to survive.

><p align="center">
>This project was developed by Afonso Cabral (up202405418@up.pt), Henrique Pereira (up202404170@up.pt) and Pedro Monteiro (up202405590@up.pt) for LDTS 2025/2026
></p>

## Table of Contents
- [Controls](#controls)
- [Implemented Features](#implemented-features)
- [Planned and Not Implemented Features](#planned-and-not-implemented-features)
- [General Structure](#general-structure)
    - [Model-View-Controller (MVC)](#the-pattern)
- [Design Patterns](#design-patterns)
  - [1. State Pattern](#1-state-pattern)
  - [2. Observer Pattern](#2-observer-pattern)
  - [3. Flyweight Pattern](#3-flyweight-pattern)
  - [4. Template Method Pattern](#4-template-method-pattern)
  - [5. Strategy Pattern](#5-strategy-pattern)
  - [6. Factory Method Pattern](#6-factory-method-pattern)
  - [7. Composite Pattern](#7-composite-pattern)
- [Code Smells](#known-code-smells)
- [Testing](#testing)
- [Self-evaluation](#self-evaluation)

---


## Controls

| Key | Action |
| :---: | :--- |
| **W** | Move the player **UP** |
| **A** | Move the player **LEFT** |
| **S** | Move the player **DOWN** |
| **D** | Move the player **RIGHT** |
| **SPACE** | Attack / Interact / Open chests |
| **ENTER** | Select menu options |
| **H** | Consume Health Potion |
| **B** | Consume Strength Potion |
| **Q** / **TAB** | Toggle Quests |
| **I** | Open Inventory |
| **P** | Open Shop |
| **ESC** | Leave Game / Return to Menu |

---
## Implemented Features

* **Keyboard Control** - The game is controlled using the keyboard (Arrow Keys/WASD for movement, SPACE/ENTER for interactions and attacks, H to consume health potions, B to consume strength potions, I to open the inventory, P to open the shop and Q/TAB to toggle quests).
* **Turn-Based/Real-Time Hybrid** - Entities update based on a game loop, allowing for fluid movement and combat timing.
* **Quest System** - A progression system where the player must complete a chain of quests (e.g., "Lumberjack", "Armed", "Dungeon Cleared") to unlock new areas and features.
* **Dungeon Crawler** - Players can enter preloaded dungeons, fight monsters, and loot chests.
* **Combat System** - A dedicated combat service handles damage calculation, health management, and entity death logic.
* **Inventory & Shop** - Players can collect resources (Wood, Stone) and use them to buy better equipment (Swords, Pickaxes) and potions in the Shop.
* **Interactable World** - The world contains various interactive elements like Chests (loot), Trees/Rocks (resources), and a Portal (travel).
* **Event-Driven Interactions** - Actions like killing a monster or opening a chest trigger game-wide events that update quests automatically.
* **States & Menus** - Transitions between states like Island, Dungeon, Shop, Inventory, and Pause menus.

## Planned and Not Implemented Features
* **Save/Load system to support users** - Currently, the game resets upon closing. However, in the future we intend to be able to have users with names, characters and coins.
* **Character customization** - Thought of implementing a currency system so that users can change character, colors, etc...
* **Magic Combat System** - Planned but decided to focus on physical combat and resource management for better balancing.
* **Scaling** - Scaling the game to support more dungeons and more island with more resources like iron, diamond, ...

## Game Preview

The following descriptions illustrate the flow of the game:

**Island Gameplay**: GIF of the gameplay in the initial island.

<p align="center" justify="center">
  <img src="images/gameplay/island_gameplay.gif"/>
</p>
<p align="center">
  <b><i>GIF 1. Island Gameplay</i></b>
</p>  

**Dungeon Gameplay**: GIF of the gameplay in the dungeon.
<p align="center" justify="center">
  <img src="images/gameplay/dungeon_gameplay.gif"/>
</p>
<p align="center">
  <b><i>GIF 2. Dungeon Gameplay</i></b>
</p>


1. **Main Menu**: Simple navigation to start the game or exit.
<p align="center" justify="center">
  <img src="images/gameplay/MainMenu.png"/>
</p>
<p align="center">
  <b><i>Fig 1. Main Menu</i></b>
</p> 

2. **Island Exploration**: The player spawns on an island with trees.
<p align="center" justify="center">
  <img src="images/gameplay/Island.png"/>
</p>
<p align="center">
  <b><i>Fig 2. Island Exploration</i></b>
</p>  

<br>
<br />

3. **Shop Interface**: A menu where resources can be traded for upgrades.
<p align="center" justify="center">
  <img src="images/gameplay/Shop3.png"/>
</p>
<p align="center">
  <b><i>Fig 3. Shop Interface</i></b>
</p>

4. **Inventory Interface**: A menu where resources can be traded for upgrades.
<p align="center" justify="center">
  <img src="images/gameplay/Inventory2.png"/>
</p>
<p align="center">
  <b><i>Fig 4. Inventory Interface</i></b>
</p>  

5. **Dungeon Gameplay**: Darker environment with walls, monsters, and chests.
<p align="center" justify="center">
  <img src="images/gameplay/Dungeon1.png"/>
</p>
<p align="center">
  <b><i>Fig 5. Dungeon Combat</i></b>
</p>  

6. **New Island**: Same island has before but with rocks.
<p align="center" justify="center">
  <img src="images/gameplay/NewIsland.png"/>
</p>
<p align="center">
  <b><i>Fig 6. New Island</i></b>
</p>  

7. **Quest Notifications**: Visual feedback when a quest step is completed (e.g., "Dungeon Cleared").

## Design

### General Structure

#### Problem in Context

To organize the complexity of an RPG with multiple screens (Island, Dungeon, Shop) and data (Inventory, Quests), the project follows the **MVC (Model-View-Controller)** architecture.

#### The Pattern

* **Model**: Stores the game state (Hero health, Inventory contents, Quest progress, World map). Independent of the UI.
* **View**: Handles the rendering of the game using the GUI library (Lanterna).
* **Controller**: Processes user input (e.g. handling movement, attacks) and updates the Model.

<p align="center" justify="center">
  <img src="images/UML/Foralands_MVC.png"/>
</p>
<p align="center">
  <b><i>Fig 7. MVC architecture</i></b>
</p> 

### Model Package

The Model is divided into:

* **Elements**: `Hero`, `Monster`, `Chest`, `Tree`, `Rock`, `Portal`.
* **Items**: `Item`, `Potion`, `Weapon` (stored in `Inventory`).
* **Quests**: `QuestManager`, `Quest` and specific implementations like `CollectionQuest` or `DungeonClearQuest`.
* **World**: `Island` and `Dungeon` (environments implementing `HeroEnvironment`).


#### Controller Implementation

The Controller package is the brain of the game:

* **GameController**: An abstract base class that manages the main game loop and common actions (Move, Attack, Open Inventory).
* **HeroController**: Handles specific logic for the Hero on the Island, including interaction with the Boat to enter Dungeons.
* **DungeonController**: Manages the logic inside the Dungeon, including verifying if all monsters are dead before allowing the player to leave.
* **MonsterController**: Controls enemy's movement.


### View Package

The View is responsible for drawing the models. It uses a `Viewer` pattern where each state (Island, Dungeon, Shop) has a corresponding Viewer that knows how to draw its elements.


## Design Patterns

### 1. State Pattern

* **Problem:** The game involves diverse contexts such as exploring an Island, fighting in a Dungeon, navigating the Inventory, or shopping. Managing these transitions with large conditional statements (switches) would lead to monolithic and unmaintainable code.
* **Pattern:** The **State Pattern** allows an object to alter its behavior when its internal state changes. 
* **Implementation:**
* **`State<T>`**: An abstract base class defining the common behavior for all states.
* **Concrete States**: `IslandState`, `DungeonState`, `ShopState`, `InventoryState`, `WinMenuState`, `DeathMenuState`...
* **Context**: The `Game` class holds a reference to the current state and delegates the main loop execution (`step()`) to it.

* **Consequences:** Promotes the **Single Responsibility Principle** (SRP) by isolating the logic for each game mode. It also adheres to the **Open/Closed Principle** (OCP), as adding a new screen (e.g., a "Customize Character Menu") requires creating a new class without modifying existing states.

<p align="center" justify="center">
  <img src="images/UML/State_Pattern.png"/>
</p>
<p align="center">
  <b><i>Fig 8. State Pattern</i></b>
</p> 
### 2. Observer Pattern

* **Problem:** The Quest System needs to track unrelated game events (killing a monster, opening a chest, collecting an item) without tightly coupling the game logic to specific quests. For instance, a `Monster` should not need to know that a `DungeonClearQuest` exists. There are also quests that are very similar like buying a wood pickaxe or buying a stone pickaxe, that's why we implemented events.
* **Pattern:** The **Observer Pattern** defines a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.
* **Implementation:**
* **Observer**: The `Quest` abstract class implements `QuestObserver` and defines the `onEvent(GameEvent event)` method.
* **Subject**: The `QuestManager` acts as the dispatcher. It maintains a list of active quests.
* **Events**: Specific events like `DungeonClearedEvent`, `ChestOpenedEvent`, and `ItemCollectedEvent` carry data about what happened.


* **Consequences:** Decouples the game mechanics from the progression system. The `DungeonController` simply notifies that a dungeon was cleared, and the `QuestManager` propagates this to all quests using a notification system. If a quest cares about that event (e.g., `DungeonClearQuest`), it updates itself; otherwise, it ignores it.
<p align="center" justify="center">
  <img src="images/UML/Observer_Pattern.png"/>
</p>
<p align="center">
  <b><i>Fig 9. Observer Pattern</i></b>
</p> 
### 3. Flyweight Pattern

* **Problem:** The game renders a large number of entities (trees, rocks, floor tiles) using the Lanterna library. Creating a new sprite, color object, or text character for every single entity on the map would consume excessive memory and degrade performance due to frequent garbage collection.
* **Pattern:** The **Flyweight Pattern** uses sharing to support large numbers of fine-grained objects efficiently. It separates intrinsic state (shared data like the sprite/color) from extrinsic state (context-dependent data like position).
* **Implementation:**
* **Cache**: A static `Map` (e.g., in a `SpriteViewer` or `GUI` implementation) stores loaded sprites/colors indexed by their name or hex code.
* **Sharing**: When a `TreeViewer` asks for the "tree_sprite", the system checks the cache. If it exists, the existing reference is returned; otherwise, it is loaded once and cached.


* **Consequences:** Drastically reduces memory footprint. Thousands of trees share the exact same `TextCharacter` or image object in memory, differing only in their (x, y) coordinates. One way we also tried to reduce input delay was changing to a font with a bigger size, but to keep the game with the same proportions as before we need to update the terminal's size to almost fullscreen which wouldn't work on many devices. Knowing the process, we discarded that option.
<p align="center" justify="center">
  <img src="images/UML/Flyweight_Pattern.png"/>
</p>
<p align="center">
  <b><i>Fig 10. Flyweight Pattern</i></b>
</p> 
### 4. Template Method Pattern

* **Problem:** Both `HeroController` and `DungeonController` share the same core game loop logic (processing input, updating physics, handling UI actions) but differ in specific implementations (e.g., how they handle attacks or specific interactions). Duplicating the loop code would be redundant.
* **Pattern:** The **Template Method** defines the skeleton of an algorithm in an operation, deferring some steps to subclasses. It lets subclasses redefine certain steps of an algorithm without changing the algorithm's structure.
* **Implementation:**
* **Abstract Class**: `GameController` defines the `step()` method, which orchestrates the update flow (Check Quit -> Handle Movement -> Handle Interaction).
* **Hooks/Abstract Methods**: Methods like `handleAttack(Game game)` are abstract, and hooks like `onStep()` are provided.
* **Concrete Classes**: `DungeonController` and `HeroController` implement these methods to define their specific behaviors (e.g., blocking exit in dungeons vs. attacking destructibles on islands).


* **Consequences:** Eliminates code duplication in the control layer and ensures a consistent update lifecycle across all gameplay modes.
<p align="center" justify="center">
  <img src="images/UML/TemplateMethod_Pattern.png"/>
</p>
<p align="center">
  <b><i>Fig 11. Template Method Pattern</i></b>
</p> 
### 5. Strategy Pattern

* **Problem:** The game requires generating different types of environments (Islands, Dungeons) with varying rules for object placement (random spawns vs. structured layouts). Hardcoding these rules would make the map generation rigid.
* **Pattern:** The **Strategy Pattern** defines a family of algorithms, encapsulates each one, and makes them interchangeable.
* **Implementation:**
* **Strategy Interface**: `WorldGenerator` defines the `generate(Island island)` contract.
* **Concrete Strategies**: `TreeGenerator`, `RockGenerator`, and `RandomSpawningGenerator`.
* **Context**: The `Island` or `Dungeon` constructor receives a `WorldGenerator` strategy and executes it to populate the map.


* **Consequences:** Allows for dynamic world generation. We can easily tweak the density of forests or rocks by simply passing a different generator instance, or even chain multiple generators (e.g., generate trees first, then rocks).
<p align="center" justify="center">
  <img src="images/UML/Strategy_Pattern.png"/>
</p>
<p align="center">
  <b><i>Fig 12. Strategy Pattern</i></b>
</p> 
### 6. Factory Method Pattern

* **Problem:** The application depends on a specific GUI library (Lanterna). If we wanted to switch to Swing or JavaFX in the future, or use different font sizes for Menus vs. Game, directly instantiating `LanternaGUI` would be problematic.
* **Pattern:** The **Factory Method** defines an interface for creating an object, but let subclasses decide which class to instantiate.
* **Implementation:**
* **Creator**: `GUIFactory` interface.
* **Concrete Creator**: `LanternaGUIFactory`.
<p align="center" justify="center">
  <img src="images/UML/FactoryMethod_Pattern.png"/>
</p>
<p align="center">
  <b><i>Fig 13. Factory Method Pattern</i></b>
</p> 

* **Consequences:** Decouples the game logic from the specific terminal library used, adhering to the Dependency Inversion Principle.

### 7. Composite Pattern

* **Problem:** The game world consists of various entities (`Hero`, `Monster`, `Chest`, `Tree`, `Rock`) that need to be treated uniformly for rendering and collision detection, despite their differences.
* **Pattern:** The **Composite Pattern** composes objects into tree structures to represent part-whole hierarchies. It lets clients treat individual objects and compositions of objects uniformly.
* **Implementation:**
* **Component**: `Element` (abstract base class).
* **Leafs**: `Tree`, `Rock`, `Chest`.
* **Composites**: `Hero` and `Monster` (which are `Destructible` elements).
* **Container**: `Island` or `Dungeon` holds a list of `Element` objects.


* **Consequences:** Simplifies the View and Controller logic. We can iterate over a single list of `Element`s to draw the entire map or check for collisions, without needing to know the specific class of each object.
<p align="center" justify="center">
  <img src="images/UML/Composite_Pattern.png"/>
</p>
<p align="center">
  <b><i>Fig 14. Composite Pattern</i></b>
</p> 


---
**Comunication Diagram**
<p align="center" justify="center">
  <img src="images/UML/Comunication_Diagram.png"/>
</p>
<p align="center">
  <b><i>Fig 15. Comunication Diagram</i></b>
</p> 

## Known Code Smells

* **Instanceof Checks**: Used in `GameController` (e.g., `if (getModel() instanceof Island)`) to toggle quests visibility or handle specific logic. This violates the Open/Closed Principle but was necessary to share common controller logic between `Island` and `Dungeon` without over-engineering.
* **Hardcoded Values**: Some interactions (like distances for the portal or specific quest requirements) are hardcoded in the controllers or `QuestManager`, which makes balancing slightly harder.
* **Coupling in Controllers**: `DungeonController` knows intimately about `MonsterController` and `CombatService`, creating high coupling, though necessary for the intricate interaction of game systems.

## Testing

### Code Coverage

<p align="center" justify="center">
  <img src="images/testCoverage/JacocoReport.png"/>
</p>
<p align="center">
  <b><i>Fig 16. Jacoco Report</i></b>
</p> 

### Mutation Testing

<p align="center" justify="center">
  <img src="images/testCoverage/PITTest.png"/>
</p>
<p align="center">
  <b><i>Fig 17. PITTest Report</i></b>
</p> 

## Self-evaluation

| Member                | Contribution |
|:---------------------|:------------:|
| **Afonso Cabral**    |     33%      |
| **Henrique Pereira** |     33%      |
| **Pedro Monteiro**   |     33%      |

