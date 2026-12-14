<div align="center">

<img src="assets/banner.svg" alt="Student Grades Management System banner" width="100%"/>

<br/>

![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Bag ADT](https://img.shields.io/badge/ADT-Bag-10b981?style=for-the-badge)
![Generics](https://img.shields.io/badge/Generics-%3CT%3E-0ea5e9?style=for-the-badge)
![Storage](https://img.shields.io/badge/Storage-Fixed%20Array-8b5cf6?style=for-the-badge)
![No java.util](https://img.shields.io/badge/java.util%20collections-0-ef4444?style=for-the-badge)
![Interface](https://img.shields.io/badge/UI-Console-64748b?style=for-the-badge)

**A hand-built generic Bag, a student records manager, and live grade statistics.**

[Overview](#-overview) •
[Features](#-features) •
[Architecture](#-architecture) •
[Inside the Bag](#-inside-the-bag) •
[Run It](#-getting-started) •
[Demo](#-usage-and-demo) •
[Tests](#-test-cases-and-edge-cases) •
[FAQ](#-faq)

</div>

---

## ⚡ At a Glance

| | |
|---|---|
| **What it is** | A console app that stores student records and reports grade statistics |
| **Core idea** | Build a generic **Bag ADT** on a plain array, then use it to manage real data |
| **Built with** | Pure Java: generic `ArrayOfBag<T>`, a `Student` model, and a `GradeManager` |
| **Highlights** | Duplicate-ID protection, grade validation, and incrementally maintained grade categories |
| **Assignment** | Chapter 2 Assignment (Bag ADT) |

---

## 🌟 Overview

A **Bag** is an unordered collection that **allows duplicates** and has no notion of "insert at position". It only answers questions like *how many items do I have, is this item in the bag, how many times does it appear, and remove one of them*.

This project implements a Bag from scratch on top of a fixed-size array, then puts it to work:

| Layer | Class | Responsibility |
|---|---|---|
| **Data structure** | `ArrayOfBag<T>` | Generic, array-based Bag with a fixed capacity |
| **Model** | `Student` | Holds ID, name, and grade. Two students are equal when their **IDs** are equal |
| **Logic** | `GradeManager` | Validates, adds, finds, and removes students and maintains grade counters |
| **UI** | `Main` | Console menu and user input |

> [!NOTE]
> The Bag is written manually with an array and a `size` counter. The project uses no `ArrayList`, `LinkedList`, or any other `java.util` collection. Only `Scanner` and `Objects` are imported from `java.util`.

---

## ✨ Features

<table>
<tr>
<td width="50%" valign="top">

### ➕ Add with Validation
Grades must be between **0 and 100**. A full bag and a duplicate ID are both rejected with a clear message.

</td>
<td width="50%" valign="top">

### 🔎 Search and Frequency
Check whether a student exists, and how many times they appear in the bag.

</td>
</tr>
<tr>
<td width="50%" valign="top">

### ➖ Remove with Auto-Shift
Removing a student shifts the following elements left, so the array stays contiguous with no gaps.

</td>
<td width="50%" valign="top">

### 📊 Live Grade Categories
Five counters are updated **on every add and remove**, so category totals are always ready.

</td>
</tr>
<tr>
<td width="50%" valign="top">

### 🧮 Statistics
Total number of students, class average, and a breakdown by grade category.

</td>
<td width="50%" valign="top">

### 📋 Bag Status
View the current size and whether the bag is empty or full.

</td>
</tr>
</table>

---

## 🏗️ Architecture

### Component map

```mermaid
flowchart TD
    M["Main<br/>menu and user input"] --> GM["GradeManager<br/>validation and logic"]
    GM --> B["ArrayOfBag&lt;Student&gt;<br/>fixed-capacity array bag"]
    GM --> C["gradeCategories<br/>int[5][1] counters"]
    B -.stores.-> S(["Student"])
```

### Class diagram

```mermaid
classDiagram
    class ArrayOfBag~T~ {
        -T[] Items
        ~int Capacity
        ~int size
        +Size() int
        +IsFull() boolean
        +IsEmpty() boolean
        +Add(T) void
        +contains(T) boolean
        +frequencyOf(T) int
        +Remove(T) void
        +indexOf(T) int
        +get(int) T
    }
    class Student {
        -String nameStudent
        -String idStudent
        -double Grade
        +getId() String
        +getName() String
        +getGrade() double
        +equals(Object) boolean
        +toString() String
    }
    class GradeManager {
        -ArrayOfBag~Student~ studentBag
        -int[][] gradeCategories
        +addStudent(String, String, double) boolean
        +removeStudent(String) void
        +searchStudent(String) void
        +checkFrequency(String) void
        +displayAll() void
        +displayStatistics() void
    }
    class Main {
        +main(String[]) void
    }

    Main ..> GradeManager : uses
    GradeManager *-- ArrayOfBag : owns
    GradeManager ..> Student : creates
    ArrayOfBag ..> Student : stores (as T)
```

### Request lifecycle: adding a student

```mermaid
sequenceDiagram
    actor User
    participant Main
    participant GM as GradeManager
    participant Bag as ArrayOfBag

    User->>Main: Choose 1, enter ID, name, grade
    alt grade outside 0 to 100
        Main-->>User: Invalid Grade message
    else grade is valid
        Main->>GM: addStudent(id, name, grade)
        GM->>Bag: IsFull()
        alt bag is full
            GM-->>User: Bag is Full, return false
        else has room
            GM->>Bag: contains(new Student(id))
            alt ID already exists
                GM-->>User: Error, Student ID already exists
            else new ID
                GM->>Bag: Add(newStudent)
                GM->>GM: updateCategoryAdd(grade)
                GM-->>User: return true
            end
        end
    end
```

### Request lifecycle: removing a student

```mermaid
flowchart TD
    A["removeStudent(input)"] --> B["Build dummy Student(input, input, 0)"]
    B --> C{"indexOf(dummy) found?"}
    C -- No --> D["Print: Item Not Found"]
    C -- Yes --> E["Read the stored student with get(index)"]
    E --> F["updateCategoryRemove(grade)"]
    F --> G["Bag.Remove(dummy): shift left, null the last slot, size--"]
    G --> H["Print: Delete successfully ..."]
```

---

## 🧠 Inside the Bag

Click any section to expand it.

<details>
<summary><b>🗃️ ArrayOfBag&lt;T&gt;: how it works</b></summary>

<br/>

The bag keeps its items in the first `size` slots of an array. Everything after index `size - 1` is unused.

```
 Capacity = 6, size = 4

 index:   0     1     2     3     4      5
        ┌─────┬─────┬─────┬─────┬──────┬──────┐
 Items: │ S1  │ S2  │ S3  │ S4  │ null │ null │
        └─────┴─────┴─────┴─────┴──────┴──────┘
                                ↑
                           next free slot (Add writes here)
```

| Method | What it does | Time |
|---|---|:---:|
| `Size` / `IsFull` / `IsEmpty` | Compare the `size` counter with `0` or `Capacity` | `O(1)` |
| `Add` | Writes at `Items[size]` and increments `size`, or prints `Bag Is Full` | `O(1)` |
| `get(i)` | Returns `Items[i]` when `0 <= i < size`, otherwise `null` | `O(1)` |
| `indexOf` | Linear scan with `equals`, returns the index or `-1` | `O(n)` |
| `contains` | Linear scan, returns `true` or `false` | `O(n)` |
| `frequencyOf` | Linear scan that counts every match | `O(n)` |
| `Remove` | Finds the item, shifts everything after it left by one, nulls the last slot, `size--` | `O(n)` |

**Removal trace.** Removing `S2` from `[S1, S2, S3, S4]`:

| Step | Action | Array |
|:-:|---|---|
| 1 | `index = indexOf(S2) = 1` | `S1 S2 S3 S4` |
| 2 | `Items[1] = Items[2]` | `S1 S3 S3 S4` |
| 3 | `Items[2] = Items[3]` | `S1 S3 S4 S4` |
| 4 | `Items[3] = null`, `size = 3` | `S1 S3 S4 null` |

</details>

<details>
<summary><b>🎓 Student and the equality contract</b></summary>

<br/>

`Student.equals` compares **only the ID**. That single decision drives the whole manager:

- **Duplicate check:** `contains(new Student(id))` builds a lightweight lookup object that carries just an ID.
- **Search, frequency, and remove:** `GradeManager` builds a dummy `Student(input, input, 0)` and lets the bag find the real one using `equals`.

```java
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null) return false;
    if (getClass() != obj.getClass()) return false;
    final Student other = (Student) obj;
    return Objects.equals(this.idStudent, other.idStudent);
}
```

Since IDs are unique inside the manager, `frequencyOf` returns either `0` or `1` for a student. The Bag itself supports duplicates, but `GradeManager` never lets one in.

</details>

<details>
<summary><b>📊 Grade categories: incremental counters</b></summary>

<br/>

Instead of recounting every student each time statistics are requested, `GradeManager` keeps five counters in `gradeCategories` and updates them on every add (`updateCategoryAdd`) and remove (`updateCategoryRemove`).

| Index | Category | Rule |
|:-:|---|---|
| `0` | Fail | `grade < 60` |
| `1` | Pass | `60 <= grade < 70` |
| `2` | Good | `70 <= grade < 80` |
| `3` | Very Good | `80 <= grade < 90` |
| `4` | Excellent | `grade >= 90` |

**Boundary behavior:**

| Grade | Category |
|:-:|---|
| `0` | Fail |
| `59.99` | Fail |
| `60` | Pass |
| `69.99` | Pass |
| `70` | Good |
| `79.99` | Good |
| `80` | Very Good |
| `89.99` | Very Good |
| `90` | Excellent |
| `100` | Excellent |

**Counter trace.** Adding grades `55, 70, 85, 90, 100`, then removing the student with `90`:

| Action | Fail | Pass | Good | Very Good | Excellent |
|---|:-:|:-:|:-:|:-:|:-:|
| add `55` | 1 | 0 | 0 | 0 | 0 |
| add `70` | 1 | 0 | 1 | 0 | 0 |
| add `85` | 1 | 0 | 1 | 1 | 0 |
| add `90` | 1 | 0 | 1 | 1 | 1 |
| add `100` | 1 | 0 | 1 | 1 | 2 |
| remove `90` | 1 | 0 | 1 | 1 | 1 |

</details>

---

## ⏱️ Complexity Analysis

| Operation | Time | Why |
|---|:---:|---|
| `Add` | `O(1)` | Writes directly at index `size` |
| `get(i)` | `O(1)` | Direct array access |
| `Size`, `IsFull`, `IsEmpty` | `O(1)` | Counter comparison |
| `contains`, `indexOf`, `frequencyOf` | `O(n)` | Linear scan |
| `Remove` | `O(n)` | Scan plus shifting the tail |
| `GradeManager.addStudent` | `O(n)` | The duplicate-ID check scans the bag |
| `GradeManager.displayStatistics` | `O(n)` | One pass for sum, highest, and lowest |
| Category counters | `O(1)` | Updated incrementally |
| **Space** | `O(capacity)` | One fixed array |

> [!TIP]
> Adding is `O(1)` inside the bag, but `GradeManager.addStudent` is `O(n)` because it first checks for a duplicate ID. A bag has no indexing by key, so any lookup is a scan.

---

## 🧭 Design Decisions

| Decision | Reasoning |
|---|---|
| **Array storage** | Simple, cache-friendly, and `get(i)` and `Add` are constant time. |
| **Fixed capacity chosen at start** | The user sets the capacity once, and `IsFull` is a trivial check. |
| **Shift left on removal** | Keeps all items in `0..size-1`, so every loop can simply run to `size`. |
| **Generic `ArrayOfBag<T>`** | One bag serves any type. Here it stores `Student`. |
| **`(T[]) new Object[Capacity]`** | Java forbids creating a generic array directly, so an `Object[]` is cast to `T[]`. |
| **`equals` on ID only** | Identity of a student is their ID, so lookups work with a lightweight dummy object. |
| **Incremental category counters** | Category totals are always ready and never recomputed. |
| **Manager separate from Main** | `Main` only handles input and output. `GradeManager` holds all the rules. |

---

## 📁 Project Structure

```
StudentGradesManagement/
├── assets/
│   └── banner.svg                  # README banner
├── src/
│   └── chapter2Assignment_/
│       ├── Main.java               # 🚀 Entry point and console menu
│       ├── GradeManager.java       # 🧮 Business logic and statistics
│       ├── ArrayOfBag.java         # 🗃️ Generic array-based Bag
│       └── Student.java            # 🎓 Student model with ID-based equals
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites

- **JDK 8 or higher** (JDK 17+ recommended)
- A terminal, or an IDE such as NetBeans, IntelliJ IDEA, Eclipse, or VS Code

### Run from the terminal

```bash
# 1. Clone the repository
git clone https://github.com/<your-username>/<your-repo-name>.git
cd <your-repo-name>

# 2. Compile
javac -d out src/chapter2Assignment_/*.java

# 3. Run
java -cp out chapter2Assignment_.Main
```

> [!NOTE]
> The compiler may print *"Note: ArrayOfBag.java uses unchecked or unsafe operations."* That is expected. It comes from the `(T[]) new Object[Capacity]` cast. See the [FAQ](#-faq).

### Run from an IDE

1. Open the project folder in your IDE.
2. Make sure all files are inside the `chapter2Assignment_` package.
3. Run `Main.java`.

---

## 🎮 Usage and Demo

### Main menu

```
Please Enter Bag Capacity: 3

----- Student Grades Management System -----
---------------------------------
1. Add Student
2. Display Bag Size & Status
3. Search Student
4. Check Frequency
5. Remove Student from Bag
6. Statistical Analysis
7. Display All Student Records
8. Exit
---------------------------------
Enter selected value:
```

### Demo 1: adding, duplicates, and a full bag

```text
Enter selected value: 1
Please enter Student ID: 1001
Please enter Student Name: Ahmed
Please enter Grade (0-100): 92.5
ID: 1001 | Name: Ahmed | Grade: 92.5 : Item Added Successfully

Enter selected value: 1
Please enter Student ID: 1001
Please enter Student Name: Someone Else
Please enter Grade (0-100): 80
... Error: Student ID already exists! ...

Enter selected value: 1
Please enter Student ID: 1002
Please enter Student Name: Sara
Please enter Grade (0-100): 75
ID: 1002 | Name: Sara | Grade: 75.0 : Item Added Successfully

Enter selected value: 1
Please enter Student ID: 1003
Please enter Student Name: Omar
Please enter Grade (0-100): 48
ID: 1003 | Name: Omar | Grade: 48.0 : Item Added Successfully

Enter selected value: 1
Please enter Student ID: 1004
Please enter Student Name: Lina
Please enter Grade (0-100): 88
... Bag is Full ...
```

### Demo 2: search, frequency, remove, and the left shift

```text
Enter selected value: 3
Enter Student Name or ID to search: 1002
Does student exist in Bag? true

Enter selected value: 4
Enter Student Name or ID to check frequency: 1002
counter :1

Enter selected value: 5
Enter Student Name or ID to remove: 1001
Delete successfully ...

Enter selected value: 7

--- All Student Records ---
1. ID: 1002 | Name: Sara | Grade: 75.0
2. ID: 1003 | Name: Omar | Grade: 48.0
```

After removing `1001` from the front, Sara and Omar **shifted one slot to the left**.

### Demo 3: statistics (continuing from Demo 2)

```text
Enter selected value: 6

------- Statistical Analysis -------
Total Students: 2
Average Grade: 61.5
--------- Grade Categories ---------
Fail (<60): 1
Pass (60-69): 0
Good (70-79): 1
Very Good (80-89): 0
Excellent (90-100): 0
```

Removing Ahmed (92.5) also decremented the **Excellent** counter automatically.

---

## 🧪 Test Cases and Edge Cases

| # | Scenario | Expected result | How to reproduce |
|:-:|---|---|---|
| 1 | Add a student within capacity | Student is added, size increases by 1, the right category counter goes up | Option `1` with valid data, then `2` and `6` |
| 2 | Add a student when the bag is full | `... Bag is Full ...` and nothing is stored | Fill the bag, then option `1` once more |
| 3 | Add a student with an existing ID | `... Error: Student ID already exists! ...` | Option `1` twice with the same ID |
| 4 | Enter a grade below 0 or above 100 | `... Invalid Grade! Must be 0 to 100 ...` | Option `1` with grade `-5` or `101` |
| 5 | Search an existing / missing ID | `true` / `false` | Option `3` |
| 6 | Frequency of an existing / missing ID | `counter :1` / `counter :0` | Option `4` |
| 7 | Remove a student from the middle | Later items shift left, size decreases, counter decreases | Add 3, remove the 2nd, then option `7` and `6` |
| 8 | Remove an ID that does not exist | `Item Not Found` | Option `5` with an unknown ID |
| 9 | Remove from an empty bag | `Item Not Found` and no crash | Fresh start, option `5` |
| 10 | Display all on an empty bag | `... Bag is Empty ...` | Fresh start, option `7` |
| 11 | Statistics on an empty bag | `... No Records Available for Statistics ...` | Fresh start, option `6` |
| 12 | Boundary grades `0, 59.99, 60, 69.99, 70, 79.99, 80, 89.99, 90, 100` | Each lands in the category from the boundary table | Add each (capacity 10 or more), then option `6` |

---

## 🔮 Known Limitations and Roadmap

> [!IMPORTANT]
> **Search, frequency, and remove match by ID only.** The prompts say *"Student Name or ID"*, but `Student.equals` compares IDs only, so typing a student's **name** will not find them. The prompt text should say "Student ID", or the lookup should also compare names.

- [ ] **Show highest and lowest grades.** `displayStatistics` already computes both values but does not print them.
- [ ] **Fix the lookup prompt** (ID only), or add real search by name.
- [ ] **Input validation:** non-numeric input throws `InputMismatchException`, and a capacity of `0` or less is not handled (a negative capacity throws `NegativeArraySizeException`).
- [ ] **Validate before reporting a full bag:** today the user types all fields before being told the bag is full.
- [ ] **Override `hashCode`** to match `equals`, so `Student` stays correct if it is ever used in a hash-based collection.
- [ ] **Avoid the double lookup on removal:** `removeStudent` and `Remove` each call `indexOf`.
- [ ] **Resizable bag:** grow the array when it fills up.
- [ ] **Unit tests** with JUnit for `ArrayOfBag` and `GradeManager`.

---

## 🎓 What I Learned

- Designing a **Bag ADT** and implementing it on a plain array.
- Writing a **generic** class and working around Java's generic-array restriction.
- Overriding `equals` so that identity is defined by a business key (the ID).
- Maintaining derived statistics **incrementally** instead of recomputing them.
- Keeping the UI, business logic, and data structure in separate classes.
- Thinking about edge cases: empty bag, full bag, duplicates, and boundary grades.

---

## ❓ FAQ

<details>
<summary><b>Why does <code>frequencyOf</code> only ever return 0 or 1 here?</b></summary>

<br/>

`ArrayOfBag` supports duplicates, but `GradeManager` refuses to add a student whose ID already exists. Since equality is ID-based, no student can appear twice.

</details>

<details>
<summary><b>Why is there an "unchecked" compiler note?</b></summary>

<br/>

Java does not allow `new T[capacity]`, so the code creates an `Object[]` and casts it to `T[]`. The compiler cannot verify that cast, so it prints a note. It is safe here because the array never leaves the class.

</details>

<details>
<summary><b>Why shift elements on removal instead of leaving a gap?</b></summary>

<br/>

Every loop in the bag runs from `0` to `size - 1`. Leaving a gap would force each method to skip empty slots. Shifting keeps the used area contiguous, at the cost of an `O(n)` removal.

</details>

<details>
<summary><b>Why does <code>GradeManager</code> keep counters instead of counting when asked?</b></summary>

<br/>

The category totals are updated in constant time on every add and remove, so they are always ready. The statistics method only needs one pass for the average.

</details>

---

<details>
<summary><b>🇵🇸 ملخص بالعربي</b></summary>

<div dir="rtl">

<br/>

**نظام إدارة علامات الطلبة** هو تطبيق جافا يعمل من سطر الأوامر، مبني فوق هيكل بيانات **Bag** كتبته بنفسي من الصفر باستخدام مصفوفة ثابتة السعة، دون أي كلاس جاهز من `java.util`.

- **ArrayOfBag:** حقيبة عامة (Generic) تدعم `Add` و`Remove` و`contains` و`frequencyOf` و`indexOf` و`get`.
- **Student:** نموذج الطالب، والمقارنة بين طالبين تتم عن طريق **رقم الطالب (ID)** فقط.
- **GradeManager:** يتحقق من صحة العلامة (من 0 إلى 100) ويمنع تكرار الـ ID ويمنع الإضافة عند امتلاء الحقيبة، ويحدّث عدّادات التصنيفات (راسب، مقبول، جيد، جيد جداً، ممتاز) مع كل إضافة أو حذف.
- **Main:** القائمة التفاعلية وقراءة المدخلات.

**ملاحظة مهمة:** البحث والحذف وفحص التكرار يعتمدون على الـ ID فقط، رغم أن نص القائمة يقول "Name or ID".

**التشغيل:** قم بتجميع الملفات باستخدام `javac` ثم شغّل `chapter2Assignment_.Main` كما هو موضح في قسم Getting Started.

</div>

</details>

---

## 👤 Author

<table>
<tr>
<td>

**Student Name:** Ahmed Nidal Mohammed Abdel Azim Al-Neder
**University Number:** `1320250014`
**Assignment:** Chapter 2 (Bag ADT)

</td>
</tr>
</table>

---

<div align="center">

⭐ If this project helped you, give it a star!

*Built with ☕ and one carefully shifted array.*

</div>
