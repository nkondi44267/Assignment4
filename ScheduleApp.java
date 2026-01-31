import java.util.*;

public class ScheduleApp {

    static String[] days = {"Mon","Tue","Wed","Thu","Fri","Sat","Sun"};
    static String[] shifts = {"Morning","Afternoon","Evening"};

    public static void main(String[] args) {

        Map<String, String> employees = new HashMap<>();
        employees.put("Alice", "Morning");
        employees.put("Bob", "Afternoon");
        employees.put("Charlie", "Evening");
        employees.put("Diana", "Morning");
        employees.put("Ethan", "Afternoon");
        employees.put("Fiona", "Evening");
        employees.put("George", "Morning");
        employees.put("Hannah", "Afternoon");

        Map<String, Integer> workCount = new HashMap<>();
        for (String e : employees.keySet()) workCount.put(e, 0);

        Map<String, Map<String, List<String>>> schedule = new HashMap<>();

        Random rand = new Random();

        for (String day : days) {
            schedule.put(day, new HashMap<>());
            for (String shift : shifts) {
                schedule.get(day).put(shift, new ArrayList<>());
            }

            Set<String> assignedToday = new HashSet<>();

            for (String emp : employees.keySet()) {
                if (workCount.get(emp) >= 5) continue;

                String pref = employees.get(emp);

                if (!assignedToday.contains(emp) &&
                        schedule.get(day).get(pref).size() < 2) {

                    schedule.get(day).get(pref).add(emp);
                    workCount.put(emp, workCount.get(emp) + 1);
                    assignedToday.add(emp);
                }
            }

            for (String shift : shifts) {
                while (schedule.get(day).get(shift).size() < 2) {
                    List<String> available = new ArrayList<>();
                    for (String e : employees.keySet()) {
                        if (workCount.get(e) < 5) available.add(e);
                    }

                    if (available.isEmpty()) break;

                    String chosen = available.get(rand.nextInt(available.size()));
                    schedule.get(day).get(shift).add(chosen);
                    workCount.put(chosen, workCount.get(chosen) + 1);
                }
            }
        }

        System.out.println("\nFINAL WEEKLY SCHEDULE\n");

        for (String day : days) {
            System.out.println(day + ":");
            for (String shift : shifts) {
                System.out.println("  " + shift + ": " + schedule.get(day).get(shift));
            }
            System.out.println();
        }
    }
}
