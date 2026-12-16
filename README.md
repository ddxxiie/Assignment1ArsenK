# Object-Oriented Student Management System

## Project overview

This console application stores student academic information, organizes students into a course, and calculates simple statistics. It demonstrates Java data types, variables, conditionals, loops, arrays of objects, classes, constructors, methods, encapsulation, and composition: a `Course` contains an array of `Student` objects.

## Class descriptions

### `Student`

The `Student` class keeps `name`, `id`, `major`, `gpa`, and `credits` as private fields. Its constructor accepts the name, ID, and major, and initializes GPA and credits to zero. Getters and setters manage access to the fields. GPA is limited to the 0.0–4.0 scale, and credits cannot be negative. `addCredits` adds earned credits, `updateGPA` changes GPA, `isHonors` checks whether GPA is at least 3.5, and `toString` returns a readable summary.

### `Course`

The `Course` class stores its name, instructor, and a fixed-size array of students. This is the composition relationship used in the project. `addStudent` places a student at a chosen array index. `courseAverageGPA` computes the mean GPA of enrolled students, and `highestCreditStudent` finds the enrolled student with the most credits.

### `Main`

`Main` creates five students, updates their GPAs and credits, adds them to a course, and prints the results. It also contains the required static methods: `getTopStudent`, `countHonors`, and `totalCredits`.

## Compile and run

Install a Java Development Kit (JDK), then open a terminal in the `src` directory and run:

```sh
javac *.java
java Main
```

## Example output

```text
=== Student Management System ===
Students:
  Student{name='Amina Sadykova', id='S001', major='Computer Science', GPA=3.85, credits=54}
  Student{name='Timur Karimov', id='S002', major='Mathematics', GPA=3.40, credits=72}
  Student{name='Dana Omarova', id='S003', major='Physics', GPA=3.72, credits=48}
  Student{name='Arman Bekov', id='S004', major='Computer Science', GPA=3.10, credits=90}
  Student{name='Sara Nurgali', id='S005', major='Biology', GPA=3.95, credits=36}

Course:
  Course{name='Object-Oriented Programming', instructor='Dr. A. Teacher', enrolled=5/5, average GPA=3.60}
  Highest-credit student: Arman Bekov
  Average course GPA: 3.60

Array calculations:
  Highest GPA student: Sara Nurgali
  Honors students (GPA >= 3.5): 3
  Total credits earned: 300
```

## Screenshots

Program output:

![Program output](docs/screenshots/program-output.png)

This image shows the output from running `Main` after compiling the Java files.

## Reflection (personalize before submission)

Use this as a starting point and revise it to reflect your own experience: “In this project, I practiced creating Java classes and objects, using private fields with getters and setters, and processing arrays of objects with loops. I also learned how one class can contain objects of another class.”

Add a second sentence or paragraph describing a challenge you actually encountered while writing or running the program and how you solved it. Replace this note with your own experience before submitting.

## Repository structure

```text
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```

## Suggested Git commit sequence

```text
init: project structure and base files
feat(student): implement Student class
feat(course): add Course class and student array
feat(driver): add main program and array calculations
docs(readme): document project and run instructions
```
