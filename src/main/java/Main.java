import java.util.Scanner;

public class Main {
    private static final int RACE_DURATION_HOURS = 24;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Car[] cars = new Car[3];

        for (int i = 0; i < cars.length; i++) {
            String name = "";
            int speed;
            int counter = i + 1;

            while (name.isBlank()) {
                System.out.println("Введите название автомобиля номер " + counter);
                name = scanner.nextLine();
            }
            speed = getSpeed(scanner, counter);
            cars[i] = new Car(name, speed);
        }

        Race race = new Race();
        Car winner = race.findWinner(cars);

        int distance = winner.getSpeed()*RACE_DURATION_HOURS;

        System.out.println("Победитель: " + winner.getName());
        System.out.println("Он проехал " + distance + " километров");
    }

    private static int getSpeed (Scanner scanner, int counter) {
        int speed;
        while (true) {
            System.out.println("Введите скорость автомобиля номер " + counter);
            String input = scanner.nextLine();

            try {
                speed = Integer.parseInt(input);
                if (speed >= 0 && speed <= 250) {
                    return speed;
                } else {
                    System.out.println("Скорость должна быть от 0 до 250!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Необходимо ввести целое число!");
            }
        }
    }
}

class Car {
    private String name;
    private int speed;

    Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    String getName() {
        return name;
    }

    int getSpeed() {
        return speed;
    }
}

class Race {
    Car findWinner (Car[] cars) {
        Car winner = cars[0];
        for (int i = 1; i < cars.length; i++) {
            if (cars[i].getSpeed() > winner.getSpeed()) {
                winner = cars[i];
            }
        }
        return winner;
    }
}
