package ru.netology;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();

    public static void main(String[] args) throws InterruptedException {

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 1000; i++) {
            Thread thread = new Thread(() -> {
                String route = generateRoute("RLRFR", 100);
                int count = 0;

                for (char c : route.toCharArray()) {
                    if (c == 'R') {
                        count++;
                    }

                }
                synchronized (sizeToFreq) {
                    if (sizeToFreq.containsKey(count)) {

                        sizeToFreq.put(count, sizeToFreq.get(count) + 1);

                    } else {

                        sizeToFreq.put(count, 1);

                    }
                }

            });
            threads.add(thread);
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();

        }
        int maxKey = 0;
        int maxValue = 0;
        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()) {
            if (entry.getValue() > maxValue) {
                maxValue = entry.getValue();
                maxKey = entry.getKey();

            }


        }
        System.out.println("Самое частое количество повторений "
                + maxKey
                + " (встретилось "
                + maxValue
                + " раз)"
        );
        System.out.println("Другие размеры:");

        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()) {

            if (entry.getKey() != maxKey) {
                System.out.println(
                        "- "
                                + entry.getKey()
                                + " ("
                                + entry.getValue()
                                + " раз)"
                );
            }

        }

    }

    public static String generateRoute(String letters, int length) {
        Random random = new Random();
        StringBuilder route = new StringBuilder();
        for (int i = 0; i < length; i++) {
            route.append(letters.charAt(random.nextInt(letters.length())));
        }
        return route.toString();
    }

}