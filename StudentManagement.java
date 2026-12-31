import java.util.*;
public class StudentManagement {
    public static void main(String[] args) {

        // 1. ArrayList - Store Student Name
        ArrayList<String> students = new ArrayList<>();
        students.add("Arun");
        students.add("Priya");
        students.add("Karthik");
        students.add("Priya"); 
        students.add("Divya");

        System.out.println("ArrayList - All Students:");
        System.out.println(students);

        // 2. Set - Remove Duplicate Names
        HashSet<String> uniqueStudents = new HashSet<>(students);

        System.out.println("\nHashSet - Unique Students:");
        System.out.println(uniqueStudents);

        // 3. TreeSet - Sort Student Names
        TreeSet<String> sortedStudents = new TreeSet<>(uniqueStudents);

        System.out.println("\nTreeSet - Sorted Students:");
        System.out.println(sortedStudents);

        // 4. Map - Store Student Marks
        Map<String, Integer> marks = new HashMap<>();
        marks.put("Arun", 85);
        marks.put("Priya", 92);
        marks.put("Karthik", 78);
        marks.put("Divya", 88);

        // Update marks of a particular student
        marks.put("Karthik", 82);

        System.out.println("\nHashMap - Student Marks:");
        for (Map.Entry<String, Integer> entry : marks.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}