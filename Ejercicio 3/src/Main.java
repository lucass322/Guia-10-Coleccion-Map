import java.util.*;

public class Main {
    public static void main(String[] args) {
        Set<PersonaBis> personasSet = new HashSet<>();

        personasSet.add(new PersonaBis("Juan", "45612378", 22));
        personasSet.add(new PersonaBis("Ana", "12345678", 30));
        personasSet.add(new PersonaBis("Luis", "40123456", 25));

        Map<String, PersonaBis> personasMap = new TreeMap<>();

        for (PersonaBis p : personasSet){
            personasMap.put(p.getDni(), p);
        }

        for (PersonaBis p : personasMap.values()){
            System.out.println(p);
        }
        
    }
}