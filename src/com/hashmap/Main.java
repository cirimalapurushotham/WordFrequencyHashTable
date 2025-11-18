package com.hashmap;

public class Main {
    public static void main(String[] args) {
        String text = "Paranoids are not paranoid because they are paranoid but because they keep putting themselves deliberately into paranoid avoidable situations";
        String removeWord = "avoidable";

        LinkedListMap<String, Integer> map = new LinkedListMap<>(10);

        String[] words = text.split("\\s+");
        for (String word : words) {
            Integer count = map.get(word);
            if (count == null) count = 0;
            map.put(word, count + 1);
        }

        map.remove(removeWord);

        map.display();
    }
}
