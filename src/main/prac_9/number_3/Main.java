package main.prac_9.number_3;

class Student implements Comparable<Student> {
    private String firstName;
    private String secondName;
    private int age;

    public Student(String secondName, String firstName, int age) {
        this.firstName = firstName;
        this.secondName = secondName;
        this.age = age;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getFullName() {
        return this.secondName + " " + this.firstName;
    }

    @Override
    public int compareTo(Student o) {
        int i = 0;
        int j = 0;
        String thisFullName = this.secondName + this.firstName;
        String parFullName = o.secondName + o.firstName;
        while (i < thisFullName.length() && j < parFullName.length()) {
            if ((int)thisFullName.charAt(i) < (int)parFullName.charAt(j)) {
                return -1;
            }
            else if ((int)thisFullName.charAt(i) > (int)parFullName.charAt(j)) {
                return 1;
            }
            i++;
            j++;
        }
        return 0;
    }
}

public class Main {
    public static Student[] mergeSort(Student[] arr) {
        if (arr.length <= 1) {
            return arr;
        }
        int l = 0;
        int r = arr.length;
        Student[] leftArr = mergeSort(subArray(arr, l, (r + 1) / 2));
        Student[] rightArr = mergeSort(subArray(arr, (r + 1) / 2, r));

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
                    i < leftArr.length && leftArr[i].compareTo(rightArr[j]) < 0) {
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

    public static void main(String[] args) {
        Student[] students = {
                new Student("Vladimirov", "Ivan", 43),
                new Student("Petrova", "Maria", 21),
                new Student("Sidorov", "Alexey", 19),
                new Student("Kozlova", "Olga", 25),
                new Student("Nikolaev", "Dmitry", 32),
                new Student("Volkova", "Anna", 28),
                new Student("Orlov", "Sergey", 22),
                new Student("Lebedeva", "Ekaterina", 30)
        };

        Student[] sortArray = mergeSort(students);
        for (int i = 0; i < sortArray.length; i++) {
            System.out.println(sortArray[i].getFullName());
        }
    }
}
