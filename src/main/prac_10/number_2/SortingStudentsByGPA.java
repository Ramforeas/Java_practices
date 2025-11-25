package main.prac_10.number_2;

import java.util.Comparator;
import java.util.Random;

class Student {
    private String firstName;
    private String secondName;
    private String speciality;
    private int course;
    private int group;
    private int marks;

    public Student(String secondName, String firstName, String speciality, int course, int group, int marks) {
        this.firstName = firstName;
        this.secondName = secondName;
        this.speciality = speciality;
        this.course = course;
        this.group = group;
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public int getGroup() {
        return group;
    }

    public void setGroup(int group) {
        this.group = group;
    }

    public String getFullData() {
        return String.format("=========================\n" +
                        "Полное имя: %s\n" +
                "Обучается на %s на %d курсе в %d группе\n" +
                "Средний балл: %d", this.secondName + " " + this.firstName,
                this.speciality, this.course, this.group, this.marks);
    }
}

public class SortingStudentsByGPA {
    private static Student[] arr;
    private static Comparator<Student> comp;

    public SortingStudentsByGPA(Comparator<Student> comp) {
        arr = null;
        SortingStudentsByGPA.comp = comp;
    };

    public static void setArray(Student[] arr) {
        SortingStudentsByGPA.arr = arr;
    }

    public static void quickSort(Comparator<Student> comp, Student[] arr, int l, int r) {
        SortingStudentsByGPA.comp = comp;

        if (l < r) {
            int after_index = partition(l,r);
            quickSort(SortingStudentsByGPA.comp, SortingStudentsByGPA.arr, l, after_index - 1);
            quickSort(SortingStudentsByGPA.comp, SortingStudentsByGPA.arr, after_index + 1, r);
        }
    }

    private static int partition(int l, int r) {
        Random random = new Random();
        int valueIndex = random.nextInt(r - l + 1) + l;

        Student temp1 = arr[r];
        arr[r] = arr[valueIndex];
        arr[valueIndex] = temp1;
        valueIndex = r;

        for (int i = r - 1; i >= l; i--) {
            if (comp.compare(arr[i], arr[valueIndex]) < 0) {
                if (arr[i] != arr[valueIndex]) {
                    Student temp2 = arr[valueIndex - 1];
                    arr[valueIndex - 1] = arr[i];
                    arr[i] = temp2;
                }

                Student temp3 = arr[valueIndex - 1];
                arr[valueIndex - 1] = arr[valueIndex];
                arr[valueIndex] = temp3;

                valueIndex--;
            }
        }
        return valueIndex;
    }

    public static Student[] mergeSort(Comparator<Student> comp, Student[] arr) {
        SortingStudentsByGPA.comp = comp;
        if (arr.length <= 1) {
            return arr;
        }
        int l = 0;
        int r = arr.length;
        Student[] leftArr = mergeSort(SortingStudentsByGPA.comp,subArray(arr, l, (r + 1) / 2));
        Student[] rightArr = mergeSort(SortingStudentsByGPA.comp, subArray(arr, (r + 1) / 2, r));

        return merge(leftArr, rightArr);
    }

    private static Student[] subArray(Student[] arr, int l, int r) {
        Student[] resultArr = new Student[r - l];
        for (int i = 0; i < resultArr.length; i++) {
            resultArr[i] = arr[l + i];
        }
        return resultArr;
    }

    private static Student[] merge(Student[] leftArr, Student[] rightArr) {
        Student[] resArr = new Student[leftArr.length + rightArr.length];
        int i = 0;
        int j = 0;
        while (i < leftArr.length || j < rightArr.length) {
            if (j == rightArr.length ||
                    i < leftArr.length && comp.compare(leftArr[i], rightArr[j]) > 0) {
                resArr[i + j] = leftArr[i];
                i++;
            }
            else {
                resArr[i+j] = rightArr[j];
                j++;
            }
        }
        return resArr;
    }

    public static void outArray() {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].getFullData());
        }
    }

    public static void main(String[] args) {
        Student[] students = new Student[] {
            new Student("Vladimirov", "Ivan", "Mathematics", 3, 6, 156),
                    new Student("Petrov", "Alexey", "Physics", 2, 4, 178),
                    new Student("Sidorova", "Maria", "Computer Science", 1, 2, 192),
                    new Student("Kuznetsov", "Dmitry", "Engineering", 4, 1, 143),
                    new Student("Ivanova", "Olga", "Biology", 3, 5, 165),
                    new Student("Smirnov", "Pavel", "Chemistry", 2, 3, 185),
                    new Student("Lebedeva", "Anna", "Economics", 4, 2, 174),
                    new Student("Volkov", "Sergey", "Mathematics", 1, 1, 198),
                    new Student("Morozov", "Nikita", "Computer Science", 3, 7, 160),
                    new Student("Fedorova", "Elena", "Linguistics", 2, 4, 170)
        };

        setArray(students);

        SortingStudentsByGPA.quickSort(((o1, o2) -> o1.getMarks() - o2.getMarks()),
                students, 0, students.length - 1);

        //SortingStudentsByGPA.arr = SortingStudentsByGPA.mergeSort(((o1, o2) -> o1.getMarks() - o2.getMarks()), students);



        outArray();
    }
}
