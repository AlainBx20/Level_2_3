package edu.esprit.game.levels;

import edu.esprit.game.models.Employee;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map;
import java.util.stream.Collectors;
import edu.esprit.game.utils.Data;

public class Level3 {
    public static void main(String[] args) {
        List<Employee> employees = Data.employees();

        /* TO DO 1: Retourner une chaine de caract�re qui contient tous les noms des employ�s */    
        String names = employees.stream()
                                .map(Employee::getName)
                                .reduce("", (a, b) -> a + b);
        System.out.println(names);

        /* TO DO 2: Retourner une chaine de caract�re qui contient tous les noms des employ�s en majuscule separ�s par # */    
        String namesMajSplit = employees.stream()
                                        .map(e -> e.getName().toUpperCase())
                                        .collect(Collectors.joining("#"));
        System.out.println(namesMajSplit);

        /* TO DO 3: Retourner une set d'employ�s */
        Set<Employee> emps = employees.stream()
                                      .collect(Collectors.toSet());
        System.out.println(emps);

        /* TO DO 4: Retourner une TreeSet d'employ�s (tri par nom) */
        TreeSet<Employee> emps2 = employees.stream()
                                           .collect(Collectors.toCollection(() -> new TreeSet<>(
                                               (e1, e2) -> e1.getName().compareTo(e2.getName())
                                           )));
        System.out.println(emps2);

        /* TO DO 5: Retourner une Map qui regroupe les employ�s par salaire */
        Map<Integer, List<Employee>> map = employees.stream()
                                                    .collect(Collectors.groupingBy(Employee::getSalary));
        System.out.println(map);

        /* TO DO 6: Retourner une Map qui regroupe les nom des employ�s par salaire */
        Map<Integer, String> mm = employees.stream()
                                           .collect(Collectors.groupingBy(
                                               Employee::getSalary,
                                               Collectors.mapping(Employee::getName, Collectors.joining(", "))
                                           ));
        System.out.println(mm);

        /* TO DO 7: Retourner le min, max, average, sum, count des salaires */
        int sum = employees.stream().mapToInt(Employee::getSalary).sum();
        int min = employees.stream().mapToInt(Employee::getSalary).min().orElse(0);
        int max = employees.stream().mapToInt(Employee::getSalary).max().orElse(0);
        double avg = employees.stream().mapToInt(Employee::getSalary).average().orElse(0);
        long count = employees.stream().count();

        String s = "Min: " + min + ", Max: " + max + ", Average: " + avg + ", Sum: " + sum + ", Count: " + count;
        System.out.println(s);
    }
}
