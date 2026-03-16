public class Main {
    public static void main(String[] args) {
        //Task1
        System.out.println("Задание 1");
        int age = 19;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершенолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершенолетия");
        }
        //Task2
        System.out.println("Задание 2");
        int temperature = -5;
        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку");
        }
        if (temperature > 5) {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки");
        }
        //Task3
        System.out.println("Задание 3");
        int speed = 65;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
        }
        if (speed < 60) {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        }
        //Task4
        System.out.println("Задание 4");
        int age1 = 5;
        if (age1 >= 2 && age1 <= 6) {
            System.out.println("Если возраст человека равен " + age1 + ", то ему нужно ходить в детский сад");
        }
        if (age1 >= 7 && age1 <= 17) {
            System.out.println("Если возраст человека равен " + age1 + ", то ему нужно ходить в школу");
        }
        if (age1 >= 18 && age1 <= 24) {
            System.out.println("Если возраст человека равен " + age1 + ", то ему нужно ходить в университет");
        }
        if (age1 > 24) {
            System.out.println("Если возраст человека равен " + age1 + ", то ему нужно ходить на работу");
        }
        //Task5
        System.out.println("Задание 5");
        int age2 = 4;
        if (age2 < 5) {
            System.out.println("Если возраст ребенка равен " + age2 + ", то ему нельзя кататься на аттракционе");
        }
        if (age2 > 5 && age2 <= 14) {
            System.out.println("Если возраст ребенка равен " + age2 + ", то ему можно кататься на аттракционе в сопровождении взрослого");
        }
        if (age2 > 14) {
            System.out.println("Если возраст ребенка равен " + age2 + ", то ему можно кататься на аттракционе без сопровождения взрослого");
        }
        //Task6
        System.out.println("Задание 6");
        int people = 55;
        int places = 102;
        int sitPlaces = 60;
        if (people <= sitPlaces) {
            System.out.println("В вагоне есть сидячие места");
        }
        if (people > sitPlaces && people <= places) {
            System.out.println("В вагоне остались стоячие места");
        }
        if (people > places) {
            System.out.println("В вагоне не осталось места");
        }
        //Task7
        System.out.println("Задание 7");
        int one = 1;
        int two = 2;
        int three = 3;
        if (one > two && one > three) {
            System.out.println(one + " большее число");
        }
        if (two > one && two > three) {
            System.out.println(two + " большее число");
        }
        if (three > one && three > two) {
            System.out.println(three + " большее число");
        }
    }
}