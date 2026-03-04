//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
import java.util.stream.Collectors;

class Student{
    private String name;
    private String group;
    private double gpa;

    public Student(String name, String group, double gpa){
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }

    public String getName(){
        return name;
    }

    public String getGroup() {
        return group;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString(){
        return name + "(" + group + ", GPA: " + gpa + ")";
    }
}



public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 10, 3, 8, 8, 10, 2, 8);

        //1.Filter even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n%2==0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);

        //2.Convert strings to uppercase
        List<String> words = Arrays.asList("apple", "banana", "avocado", "cherry");

        System.out.println();
        List<String> upperwords = words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Uppercase: " + upperwords);

        //3.Count strings that start with letter 'a'
        System.out.println();
        long counta = words.stream()
                .filter(w -> w.startsWith("a"))
                .count();
        System.out.println("Starts with 'a': " + counta);

        //4. Sort numbers in descending order
        System.out.println();
        List<Integer> sortdesc = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("Descending order: " + sortdesc);

        //5. Find max and min
        System.out.println();
        int max = numbers.stream().max(Integer::compare).get();
        int min = numbers.stream().min(Integer::compare).get();
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);

        //6. Remove duplicates
        System.out.println();
        List<Integer> noduplicates = numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Without duplicates: " + noduplicates);

        //7. Concatenate strings with comma
        System.out.println();
        String joined = words.stream()
                .collect(Collectors.joining(", "));
        System.out.println("Joined: " + joined);

        //Student List
        List<Student> students = Arrays.asList(
                new Student("Xaiden", "COMSE-25", 3.2),
                new Student("Ridok", "COMCEH-25", 2.8),
                new Student("Rianna", "EEAIR-25", 3.6),
                new Student("Liam", "COMCEH-25", 3.9),
                new Student("Violet", "COMSE-25", 3.8),
                new Student("Emodgen", "EEAIR-25", 3.0)
        );

        //8.Group students by group
        System.out.println();
        Map<String, List<Student>> grouped = students.stream()
                .collect(Collectors.groupingBy(Student::getGroup));
        System.out.println("Grouped by group: " + grouped);

        //9. Average GPA
        System.out.println();
        double averagegpa = students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .getAsDouble();
        System.out.println("Average GPA: " + averagegpa);

        //10.First three with gpa > 3.5
        System.out.println();
        List<Student> firstthree = students.stream()
                .filter(s -> s.getGpa() > 3.5)
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("First three with GPA > 3.5: " + firstthree);


        //11. Count students with gpa > 3.5
        System.out.println();
        long counthighgpa = students.stream()
                .filter(s-> s.getGpa() > 3.5)
                .count();
        System.out.println("Students with GPA > 3.5: " + counthighgpa);
    }
}