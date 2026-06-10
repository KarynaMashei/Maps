import java.util.*;

public class MainMapsCollection {
    public static void main(String[] args) {
        HashMap<String,Integer> hmap = new HashMap<>();
        hmap.put("Berlin", 3000000);
        hmap.put("Tel-Aviv", 5000000);
        hmap.put("London", 9000000);
        hmap.put("Paris", 2200000);
        hmap.put("Tokyo", 14000000);
        printCitiesMap(hmap);

        LinkedHashMap<String,Integer> lmap = new LinkedHashMap<>();
        lmap.put("Berlin", 3000000);
        lmap.put("Tel-Aviv", 5000000);
        lmap.put("London", 9000000);
        lmap.put("Paris", 2200000);
        lmap.put("Tokyo", 14000000);
        printCitiesMap(lmap);

        TreeMap<String,Integer> tmap = new TreeMap<>();
        tmap.put("Berlin", 3000000);
        tmap.put("Tel-Aviv", 5000000);
        tmap.put("London", 9000000);
        tmap.put("Paris", 2200000);
        tmap.put("Tokyo", 14000000);
        printCitiesMap(tmap);
    }

    public static void printCitiesMap(Map<String,Integer> map) {
        Set<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println(key + " => " + map.get(key));
        }
        System.out.println("******************************");
    }
}