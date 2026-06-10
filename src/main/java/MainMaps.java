import java.util.*;

public class MainMaps {
    public static void main(String[] args) {
        HashMap<String,Integer> hmap = new HashMap<>();
        hmap.put("kiwi",50);
        hmap.put("apple",70);
        hmap.put("grape",20);
        hmap.put("orange",80);
        hmap.put("banana",70);
        System.out.println(hmap);

        LinkedHashMap<String,Integer> lmap = new LinkedHashMap<>();
        lmap.put("kiwi",50);
        lmap.put("apple",70);
        lmap.put("grape",20);
        lmap.put("orange",80);
        lmap.put("banana",70);
        System.out.println(lmap);

        TreeMap<String,Integer> tmap = new TreeMap<>();
        tmap.put("kiwi",50);
        tmap.put("apple",70);
        tmap.put("grape",20);
        tmap.put("orange",80);
        tmap.put("banana",70);
        System.out.println(tmap);

        printMap(hmap);
        printMap(lmap);
        printMap(tmap);
    }

    public static void printMap(Map<String, Integer> map) {
        Set<String> set = map.keySet();
        for (String key : set) {
            System.out.print(key + " : ");
            int value = map.get(key);
            System.out.println(value);
        }
        System.out.println("******************************");
    }
}
