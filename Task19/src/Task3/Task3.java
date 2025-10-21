package Task3;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Task3 {
    private static Scanner scanner = new Scanner(System.in);
    private static String filePath = "src\\Task3\\words.txt";

    public static void main(String[] args) throws IOException {

        System.out.println("Введите количество участников: ");
        int playersNumber = scanner.nextInt();
        scanner.nextLine();

        List<String> words = readWordsFromFile(filePath);

        // если слов меньше, чем участников, то выведите сообщение:
        // "Недостаточно слов в файле. Добавьте слова и обновите файл."
        // и завершите выполнение программы
        if(words.size() < playersNumber) {
            System.out.println("Недостаточно слов в файле. Добавьте слова и обновите файл.");

        }

        // воспользуйтесь статическим методом Collections.shuffle(List<?> list),    
        // чтобы поменять порядок слов случайным образом
        Collections.shuffle(words);

        int wordsNumber = words.size() / playersNumber;

        for (int i = 0; i < playersNumber; i++) {
            String filename = String.format("player%s.txt", i + 1);
            List<String> subList = words.subList(i * wordsNumber, (i + 1) * wordsNumber);

            writeListToFile(subList, filename);
        }

        System.out.println("Карточки готовы!");
    }

    private static List<String> readWordsFromFile(String filename) throws IOException {
        // добавьте построчное чтение из файла с помощью BufferedReader
        // в случае ошибки выведите сообщение: "Произошла ошибка во время чтения файла."
        List<String> resultList = new ArrayList<>();
        FileReader reader = new FileReader(filename);
        BufferedReader br = new BufferedReader(reader);
        try(reader) {
            while (br.ready()) {
                String name = br.readLine();
                resultList.add(name);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Произошла ошибка во время чтения файла.");
            e.printStackTrace();
        }
        return resultList;
    }

    private static void writeListToFile(List<String> list, String filename) throws IOException {
        // добавьте запись слов в файл с помощью FileWriter
        // в случае ошибки выведите сообщение: "Произошла ошибка во время записи файла."
        System.out.println("Введите слово которое хотите добавить: ");
        String word = scanner.nextLine();
        FileWriter writer = new FileWriter(filename, true);
        try (writer) {
            writer.write("\n" + word);
            list.add(word);
        } catch (FileNotFoundException e) {
            System.out.println("Произошла ошибка во время записи файла.");
            e.printStackTrace();
        }
    }
}