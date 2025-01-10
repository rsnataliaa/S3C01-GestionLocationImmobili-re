package tests;

import java.util.*;

public class rndm {
    public static void main(String[] args) {
        Map<String, List<String>> Equipements = new HashMap<String, List<String>>();
        List<String> list = new ArrayList<String>();
        list.add("equipement");
        List<String> list1 = new ArrayList<String>();
        list1.add("equipement1");
        list1.add("equipement1");
        list1.add("equipement1");

        Equipements.put("piece", list);
        Equipements.put("piece1", list1);
        System.out.println("Equipements : " + Equipements);

        // Conversion de la map en chaîne
        String serializedMap = mapToString(Equipements);
        System.out.println("Serialized Map: " + serializedMap);

        // Conversion de la chaîne en map
        Map<String, List<String>> restoredMap = stringToMap(serializedMap);
        System.out.println("Restored Map: " + restoredMap);

    }

    // Méthode pour convertir une Map en String
    public static String mapToString(Map<String, List<String>> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            sb.append(entry.getKey()).append("="); // Clé
            sb.append(String.join(",", entry.getValue())); // Valeurs
            sb.append(";"); // Séparateur d'entrée
        }
        return sb.toString();
    }

    // Méthode pour convertir une String en Map
    public static Map<String, List<String>> stringToMap(String str) {
        Map<String, List<String>> map = new HashMap<>();
        String[] entries = str.split(";"); // Séparer chaque entrée
        for (String entry : entries) {
            if (!entry.isEmpty()) {
                String[] keyValue = entry.split("=", 2); // Limiter à 2 parties pour éviter les erreurs
                String key = keyValue[0];
                List<String> values = new ArrayList<>();
                if (keyValue.length > 1 && !keyValue[1].isEmpty()) { // Vérifier si des valeurs existent
                    values = Arrays.asList(keyValue[1].split(",")); // Séparer les valeurs
                }
                map.put(key, values);
            }
        }
        return map;
    }

}
