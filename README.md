# Food Rescue System: Recipient Module

BICS 1304 Object-Oriented Programming, Practical Demo Part 2 (Group 5)

A JavaFX screen where a student can view surplus food, request a portion and confirm collection.

## Files
| File | Role |
|---|---|
| `User.java` | Base class for users |
| `Recipient.java` | Extends `User`; has a student ID and requests food |
| `FoodListing.java` | A food item with quantity, location and deadline |
| `Transaction.java` | A request and its status |
| `RecipientApp.java` | JavaFX screen |

## How to run
You need a JDK (17 or later) and the JavaFX SDK. Replace the path with your JavaFX `lib` folder.

```
javac --module-path "PATH_TO_FX" --add-modules javafx.controls -d out *.java
java --module-path "PATH_TO_FX" --add-modules javafx.controls -cp out RecipientApp
```

## Screenshots
![Start screen](screenshots/01-start.png)
![Nothing selected](screenshots/02-nothing-selected.png)
![Food requested](screenshots/03-food-requested.png)
![Collection confirmed](screenshots/04-collected.png)
![Food unavailable](screenshots/05-unavailable.png)

## AI usage
The code, screenshots and this README were produced with Claude (AI). Details are in the submitted report.
