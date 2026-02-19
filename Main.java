import java.io.*;
import java.util.*;

public class Main {

    static final String FILE_NAME = "students.txt";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Добавить студента");
            System.out.println("2. Показать всех студентов");
            System.out.println("3. Показать студентов со средним баллом >= 8");
            System.out.println("0. Выход");
            System.out.print("Выберите: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> showAll();
                case 3 -> showHighAverage();
            }

        } while (choice != 0);
    }

    static void addStudent() {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             PrintWriter pw = new PrintWriter(fw)) {

            System.out.print("Номер: ");
            int nr = sc.nextInt(); sc.nextLine();

            System.out.print("Имя: ");
            String name = sc.nextLine();

            System.out.print("Фамилия: ");
            String surname = sc.nextLine();

            System.out.print("Город: ");
            String city = sc.nextLine();

            System.out.print("Телефон: ");
            String phone = sc.nextLine();

            System.out.print("Средний балл: ");
            double avg = sc.nextDouble();

            Student s = new Student(nr, name, surname, city, phone, avg);
            pw.println(s.toFileString());

            System.out.println("Сохранено!");

        } catch (IOException e) {
            System.out.println("Ошибка записи.");
        }
    }

    static List<Student> readStudents() {
        List<Student> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(Student.fromFileString(line));
            }
        } catch (IOException e) {
            System.out.println("Файл пустой или не существует.");
        }

        return list;
    }

    static void showAll() {
        List<Student> list = readStudents();
        for (Student s : list) {
            s.print();
        }
    }

    static void showHighAverage() {
        List<Student> list = readStudents();
        for (Student s : list) {
            if (s.average >= 8) {
                s.print();
            }
        }
    }
}


