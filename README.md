# Student Grades Management System

**Course:** Data Structures — First Semester (2025–2026)  
**Institution:** Al-Aqsa University — Faculty of IT, Department of Computer Science  
**Instructor:** Firas Foad Al-Ejla  
**Author:** Ahmed Nidal Al-Neder  

---

## 1. Problem / Assignment Overview
The assignment (`ASS1-BAG.pdf`) requires developing a **Student Grades Management System** using Java to manage student records (**Student ID**, **Student Name**, and **Grade** from `0` to `100`), apply standard Java arrays (including a 2D array for grade categories), and implement a custom generic **`ArrayBag<T>`** using a regular Java array without relying on built-in collection classes (`ArrayList`, `LinkedList`, `HashMap`, `HashSet`)[cite: 9, 10].

---

## 2. Implemented Solution

### A. Project Structure & Files
- **`Student.java`** (`package chapter2Assignment_`): Defines the `Student` model with `idStudent`, `nameStudent`, and `Grade`, along with `toString()` and `equals()` (comparing students by `idStudent`).
- **`ArrayOfBag.java`** (`package chapter2Assignment_`): Generic array-based Bag implementation (`ArrayOfBag<T>`) backed by a standard Java array (`T[]`), with capacity tracking and operations for adding, removing, searching, checking frequency, and inspecting bag state.
- **`GradeManager.java`** (`package chapter2Assignment_`): Coordinates student record operations on `ArrayOfBag<Student>`, prevents duplicate student IDs, handles empty/full states, and maintains a 2D array (`int[5][1]`) for grade categories along with statistical calculations.
- **`Main.java`** (`package chapter2Assignment_`): Provides an interactive console menu (`Scanner`) for entering bag capacity, managing student records, viewing bag status, displaying statistics, and listing records[cite: 1, 2, 3, 7].

### B. Grade Categories (`int[5][1]`)
| Category | Grade Range |
| :--- | :--- |
| **Fail** | Below 60 |
| **Pass** | 60 – 69 |
| **Good** | 70 – 79 |
| **Very Good** | 80 – 89 |
| **Excellent** | 90 – 100 |[cite: 3, 9, 10]

### C. Key Implemented Operations
- **Bag Operations (`ArrayOfBag<T>`):** `Add(T Item)`, `Remove(T item)`, `contains(T item)`, `frequencyOf(T item)`, `indexOf(T Item)`, `get(int index)`, `Size()`, `IsEmpty()`, and `IsFull()`.
- **Record & Statistical Operations (`GradeManager`):** `addStudent(...)`, `removeStudent(...)`, `searchStudent(...)`, `checkFrequency(...)`, `displayAll()`, and `displayStatistics()` (total count, average with division-by-zero protection when empty, highest/lowest grade tracking, and grade category counts)[cite: 2, 3, 10].

---

## 3. How to Run

### Using an IDE
1. Open the project folder in **IntelliJ IDEA**, **Eclipse**, or **NetBeans**.
2. Keep all source files under the `chapter2Assignment_` package.
3. Run `Main.java`[cite: 1, 6].

### Using Command Line (Terminal)
1. Navigate to the folder containing `chapter2Assignment_`:
   ```bash
   javac chapter2Assignment_/*.java
   java chapter2Assignment_.Main
   ```[cite: 1, 7]

---

## 4. Assignment Alignment Notes
- **Current Implementation:** Implements the core data structure (`ArrayOfBag<T>`), array-based grade category tracking, input/capacity validation, and console-based interaction.
- **Additional Deliverables in `ASS1-BAG.pdf`:** The assignment specification also outlines a JavaFX GUI (`TableView`, `BarChart`/`PieChart`), a PDF technical report, and a 5–8 minute YouTube demonstration video for full course submission[cite: 3, 7, 11, 12].