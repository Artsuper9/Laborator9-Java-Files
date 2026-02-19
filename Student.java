public class Student {
    int nr;
    String name;
    String surname;
    String city;
    String phone;
    double average;

    public Student(int nr, String name, String surname,
                   String city, String phone, double average) {
        this.nr = nr;
        this.name = name;
        this.surname = surname;
        this.city = city;
        this.phone = phone;
        this.average = average;
    }

    public String toFileString() {
        return nr + ";" + name + ";" + surname + ";" +
               city + ";" + phone + ";" + average;
    }

    public static Student fromFileString(String line) {
        String[] p = line.split(";");
        return new Student(
                Integer.parseInt(p[0]),
                p[1],
                p[2],
                p[3],
                p[4],
                Double.parseDouble(p[5])
        );
    }

    public void print() {
        System.out.println(nr + " | " + name + " " + surname +
                " | " + city + " | Средний балл: " + average);
    }
}
