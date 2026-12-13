package chapter2Assignment_;

public class GradeManager {

    private ArrayOfBag<Student> studentBag;
    private int[][] gradeCategories;

    public GradeManager(int capacity) {
        studentBag = new ArrayOfBag<>(capacity);
        gradeCategories = new int[5][1];
    }

    public boolean addStudent(String id, String name, double grade) {
        if (studentBag.IsFull()) {
            System.out.println("... Bag is Full ...");
            return false;
        }

        if (studentBag.contains(new Student(id))) {
            System.out.println("... Error: Student ID already exists! ...");
            return false;
        }

        Student newStudent = new Student(name, id, grade);
        studentBag.Add(newStudent);
        updateCategoryAdd(grade);
        return true;
    }

    private void updateCategoryAdd(double grade) {
        if (grade < 60) {
            gradeCategories[0][0]++;
        } else if (grade < 70) {
            gradeCategories[1][0]++;
        } else if (grade < 80) {
            gradeCategories[2][0]++;
        } else if (grade < 90) {
            gradeCategories[3][0]++;
        } else {
            gradeCategories[4][0]++;
        }
    }

    private void updateCategoryRemove(double grade) {
        if (grade < 60) {
            gradeCategories[0][0]--;
        } else if (grade < 70) {
            gradeCategories[1][0]--;
        } else if (grade < 80) {
            gradeCategories[2][0]--;
        } else if (grade < 90) {
            gradeCategories[3][0]--;
        } else {
            gradeCategories[4][0]--;
        }
    }

    public void removeStudent(String input) {
        Student dummy = new Student(input, input, 0);
        int index = studentBag.indexOf(dummy);
        if (index != -1) {
            Student target = studentBag.get(index);
            updateCategoryRemove(target.getGrade());
            studentBag.Remove(dummy);
        } else {
            System.out.println("Item Not Found");
        }
    }

    public void searchStudent(String input) {
        Student dummy = new Student(input, input, 0);
        boolean found = studentBag.contains(dummy);
        System.out.println("Does student exist in Bag? " + found);
    }

    public void checkFrequency(String input) {
        Student dummy = new Student(input, input, 0);
        studentBag.frequencyOf(dummy);
    }

    public void displayAll() {
        if (studentBag.IsEmpty()) {
            System.out.println("... Bag is Empty ...");
        } else {
            System.out.println("\n--- All Student Records ---");
            for (int i = 0; i < studentBag.Size(); i++) {
                System.out.println((i + 1) + ". " + studentBag.get(i));
            }
        }
    }

    public void displayStatistics() {
        if (studentBag.IsEmpty()) {
            System.out.println("... No Records Available for Statistics ...");
            return;
        }

        double sum = 0;
        double highest = studentBag.get(0).getGrade();  //للمقارنة ابدا من اول عنصر 
        double lowest = studentBag.get(0).getGrade();

        for (int i = 0; i < studentBag.Size(); i++) {
            double g = studentBag.get(i).getGrade();
            sum += g;
            if (g > highest) {
                highest = g;
            }
            if (g < lowest) {
                lowest = g;
            }
        }

        double average = sum / (double) studentBag.Size();

        System.out.println("\n------- Statistical Analysis -------");
        System.out.println("Total Students: " + studentBag.Size());
        System.out.println("Average Grade: " + average);
        System.out.println("--------- Grade Categories ---------");
        System.out.println("Fail (<60): " + gradeCategories[0][0]);
        System.out.println("Pass (60-69): " + gradeCategories[1][0]);
        System.out.println("Good (70-79): " + gradeCategories[2][0]);
        System.out.println("Very Good (80-89): " + gradeCategories[3][0]);
        System.out.println("Excellent (90-100): " + gradeCategories[4][0]);
    }

    public ArrayOfBag<Student> getStudentBag() {
        return studentBag;
    }
}
