package org.example;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class JavaNine {
    public static void main(String[] args) {
        //Ordered - List (Stream uporzadkowany)
        //takeWhile - dopoki jest predykat spelniony bierzemy elementy, kiedy przestaje byc spelniony przestajemy brac i zwracamy reszte elementow
        List<Integer> collect = List.of(1,3,5,7,8,10,12,13,15).stream()
                .takeWhile( element -> element % 2 != 0 )
                .collect(Collectors.toList());
        System.out.println(collect);

        //dropWhile - dopoki jest predykat spelniony dropujemy elementy , kiedy przestaje byc spelniony przestajemy dropowac i wracamy reszte elementow
        List<Integer> collect2 = List.of(1,3,5,7,8,10,12,13,15).stream()
                .dropWhile( element -> element % 2 != 0 )
                .collect(Collectors.toList());
        System.out.println(collect2);

        //Unordered - Set (Stream nieuporzadkowany. Wynik nie do przewidzenia
        Set<Integer> collect3 = Set.of(1,3,5,7,8,10,12,13,15).stream()
                .takeWhile( element -> element % 2 != 0 )
                .collect(Collectors.toSet());
        System.out.println(collect3);

        Set<Integer> collect4 = Set.of(1,3,5,7,8,10,12,13,15).stream()
                .dropWhile( element -> element % 2 != 0 )
                .collect(Collectors.toSet());
        System.out.println(collect4);

        System.out.println("#1");
        IntStream.iterate(2, element -> element * element)
                .limit(4)
                .forEach(System.out::println);
        System.out.println("#2");
        IntStream.iterate(2, element -> element <= 256, element -> element * element)
                .forEach(System.out::println);

        System.out.println(Stream.ofNullable(null).count());
        System.out.println(Stream.ofNullable("2").count());

        // <> Diamond operator ;)
        SomeAbstractClass<String> someAbstractClass = new SomeAbstractClass<>() {
            @Override
            void call(String p1, String p2) {
                System.out.println("Running: " + p1 + "," + p2);
            }
        };
        someAbstractClass.call("1","2");

        //Java modules
        //JShell
    }
}