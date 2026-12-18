package org.example;

public class GradesAnalysis {
    public static void main(String[] args) {
        int[] grades = {85, 42, 91, 67, 55, 78, 34, 90, 61, 73};
        int max = grades[0];
        int min = grades[0];
        int sum = 0;
        int passedCount = 0;
        char[] letterGrades = new char[grades.length];
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] > max) {
                max = grades[i];
            }
            if (grades[i] < min) {
                min = grades[i];
            }
            sum = sum + grades[i];
            if (grades[i] >= 60) {
                passedCount++;

            }
            if (grades[i] >= 90 && grades[i] <= 100) {
                letterGrades[i] = 'A';
            } else if (grades[i] >= 75 && grades[i] <= 89) {
                letterGrades[i] = 'B';
            } else if (grades[i] >= 60 && grades[i] <= 74) {
                letterGrades[i] = 'C';
            } else {
                letterGrades[i] = 'F';
            }

        }

        int average = sum / grades.length;
        boolean allPassed = passedCount == grades.length;
        for (int i = 0; i < grades.length; i++) {
            System.out.println(grades[i] + " -> " + letterGrades[i]);
        }

        System.out.println("Максимальная оценка: " + max);
        System.out.println("Минимальная оценка: " + min);
        System.out.println("Средняя оценка: " + average);
        System.out.println("Количество сдавших: " + passedCount);
        System.out.println("Весь класс сдал: " + allPassed);

    }

}
