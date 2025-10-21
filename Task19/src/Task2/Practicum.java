package Task2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Practicum {

    public static void main(String[] args) throws IOException {
        Map<String, Integer> frequencyMap = new HashMap<>();

        FileReader reader = new FileReader("src\\Task2\\result.txt");
        BufferedReader br = new BufferedReader(reader);

        // читайте файл построчно и сразу обновляйте frequencyMap.
        while(br.ready()) {
            String str = br.readLine();
            if (frequencyMap.containsKey(str))
                frequencyMap.put(str, frequencyMap.get(str) + 1);
            else
                frequencyMap.put(str, 1);
        }
        reader.close();

        // выведите результат в формате "<буква>: <количество>".
        for (Map.Entry item : frequencyMap.entrySet()) {
            System.out.println(item.getKey() + ": " + item.getValue());
        }

    }
}