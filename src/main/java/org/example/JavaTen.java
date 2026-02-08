package org.example;


import java.util.*;
import java.util.stream.Collectors;

public class JavaTen {

    public static void main(String[] args) {
        //var
        //Map<String, Map<String, List<String>>> result = someMap();
        //the same as below line
        var result = someMap();
        var a = 1;
        var b = 2.5;
        var c = '3';
        var d = "String";
        var e = false;

        //Collection
        List<String> fruits = new ArrayList<>();
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("Orange");
        System.out.println("Orginal List of fruits: " + fruits);
        List<String> fruitsCopied = List.copyOf(fruits);
        System.out.println("Copied List of fruits: " + fruitsCopied);
       // cannot be done -> fruitsCopied.add("Pineapple");
/*
        Optional.ofNullable(null)
                .orElseThrow(() -> new RuntimeException("Value is null"));

  */
        Set<String> collect = fruits.stream().collect(Collectors.toUnmodifiableSet());
        //collect.add("Cannot be added");
    }

    private static Map<String, Map<String, List<String>>> someMap(){
        return null;
    }
}
