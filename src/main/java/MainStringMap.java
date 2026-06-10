import java.util.Set;
import java.util.TreeMap;

public class MainStringMap {
    public static void main(String[] args) {
        printCharsValues("caabbcaabbc");
        printWordsReverse("hello any hello bye hello bye bye any");
    }

    public static void printWordsReverse(String s) {
        ComparatorStringReverse comp = new ComparatorStringReverse();
        TreeMap<String,Integer> map = new TreeMap<>(comp);
        String[] ar = s.split(" ");
        for (String str : ar) {
            if (map.containsKey(str) == false) {
                map.put(str, 1);
            } else {
                int value = map.get(str);
                value++;
                map.replace(str, value);
            }
        }
        Set<String> keys = map.keySet();
        for (String key : keys) {
            System.out.print(key + " = ");
            int value = map.get(key);
            System.out.println(value);
        }
    }

    public static void printCharsValues(String s) {
        TreeMap<Character,Integer> map = new TreeMap<>();
        for (int i = 0; i < s.length(); i++) {
            char sym = s.charAt(i);
            if (map.containsKey(sym) == false) {
                map.put(sym, 1);
            } else {
                int value = map.get(sym);
                value++;
                map.replace(sym, value);
            }
        }
        Set<Character> keys = map.keySet();
        for (char key : keys) {
            System.out.print(key + "->");
            int value = map.get(key);
            System.out.println(value);
        }
    }
}