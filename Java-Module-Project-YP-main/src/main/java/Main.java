import java.util.Scanner;

// Main: читает ввод пользователя и выводит победителя
public class Main {
    private static final int CARS_COUNT = 3;
    private static final int MAX_SPEED = 250;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Race race = new Race();

        for (int i = 1; i <= CARS_COUNT; i++) {
            String name = readName(scanner, i);
            int speed = readSpeed(scanner, i);
            race.updateLeader(new Car(name, speed));
        }

        System.out.println("Самая быстрая машина: " + race.getLeaderName());
        scanner.close();
    }

    // Повторяет запрос, пока название пустое
    private static String readName(Scanner scanner, int number) {
        while (true) {
            System.out.println("Введите название машины №" + number + ":");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("Название не может быть пустым");
        }
    }

    // Повторяет запрос, пока не введено целое число от 1 до 250
    private static int readSpeed(Scanner scanner, int number) {
        while (true) {
            System.out.println("Введите скорость машины №" + number + ":");
            String input = scanner.nextLine().trim();
            try {
                int speed = Integer.parseInt(input);
                if (speed > 0 && speed <= MAX_SPEED) {
                    return speed;
                }
                System.out.println("Неправильная скорость");
            } catch (NumberFormatException e) {
                System.out.println("Неправильная скорость: введите целое число");
            }
        }
    }
}
