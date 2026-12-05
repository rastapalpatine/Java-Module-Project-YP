import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Car[] cars = new Car[3];

        for (int i = 0; i < cars.length; i++) {
            String name = "";
            int speed = 0;
            int counter = i + 1;

            while (name.isBlank()) {
                System.out.println("Введите название автомобиля номер " + counter);
                name = scanner.nextLine();
            }

            while (true) {
                System.out.println("Введите скорость автомобиля номер " + counter);
                String input = scanner.nextLine();

                try {
                    speed = Integer.parseInt(input);

                    if (speed > 0 && speed <= 250) {
                        break;
                    } else {
                        System.out.println("Скорость должна быть от 1 до 250!");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Необходимо ввести целое число!");
                }
            }

            cars[i] = new Car(name, speed);
        }

        Race race = new Race();
        Car winner = race.findWinner(cars);

        System.out.println("Победитель: " + winner.name);
        System.out.println("Он проехал " + winner.speed*24 + " километров");
    }
}

class Car {
    String name;
    int speed;

    Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }
}

class Race {
    Car findWinner (Car[] cars) {
        Car winner = cars[0];
        for (int i = 1; i < cars.length; i++) {
            if (cars[i].speed > winner.speed) {
                winner = cars[i];
            }
        }
        return winner;
    }
}
