package Basiclooping.intermediatelooping.nestedloops.Analyticalandcomplexproblems.ArraySample.Array.ArrayList.Midtest.casetask;


    import java.util.LinkedList;

public class SampleLinkedList {

    public static void main(String[] args) {

        LinkedList<String> students = new LinkedList<String>();

        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        // Get a specific student by index
        System.out.println(students.get(2));

        // Display the size
        System.out.println(students.size());

        // Display all students
        for (String name : students) {
            System.out.println(name);
        }

        // Remove Joseph
        students.remove(3);

        // Display students after removal
        for (String name : students) {
            System.out.println(name);
        }

        // Replace Neva with Dalia
        students.set(3, "Dalia");

        // Display students after replacement
        for (String name : students) {
            System.out.println(name);
        }

        // Clear all students
        students.clear();

        // Display the final size
        System.out.println(students.size());
    }
}

