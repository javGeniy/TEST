import java.util.Random;
import java.util.Scanner;

static void main() {
    Random random = new Random();
    Scanner scanner = new Scanner(System.in);
    int myNum;
    int count;
    int bestCount = 1000;
    boolean letsGo = true;
    System.out.println("Вредные хакеры взломали компьютер JAVA программиста. " +
            "Необходимо найти и уничтожить запущенный злоумышленниками вирус. " +
            "Для этого нужно угадать число от 1 до 100!");

    while (letsGo) {
        int pcNum = random.nextInt(100) + 1;
        System.out.println("Число загадано! Угадывай, брат!");
        count = 0;
        do {
            String myString = scanner.nextLine();

            if (myString.equalsIgnoreCase("RESULT")) {
                System.out.println("кол-во попыток в этой игре " + count + ", кол-во попыток в лучшей игре: " +
                        (bestCount == 1000 ? "сыграй хотя бы одну игру, брат!" : bestCount));
                continue;
            }
            try {
                myNum = Integer.parseInt(myString);
                count++;
            } catch (NumberFormatException e) {
                System.out.println("Соберись! Нужно ввести число от 1 до 100 или команду RESULT");
                continue;
            }
            if (myNum < pcNum) {
                System.out.println("Я сам в шоке, но, загаданное число больше, брат");
            } else if (myNum > pcNum) {
                System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
            } else {
                if (count < bestCount) {
                    bestCount = count;
                }
                System.out.println("Молодец! с " + count + " попытки ты угадал число " + pcNum + " ");
                break;
            }


        } while (true);

        System.out.println("Сыграем еще разок?");
        System.out.println("Напиши ДА или НЕТ");

        while (true) {
            String answer = scanner.nextLine();
            if (answer.equalsIgnoreCase("ДА")) {
                System.out.println("Отлично!");
                break;

            } else if (answer.equalsIgnoreCase("НЕТ")) {
                System.out.println("До свидания!");
                letsGo = false;
                break;
            }
            scanner.close();

        }
    }
}




