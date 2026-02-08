package org.example;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JavaEleven {
    public static void main(String[] args) throws IOException {
        //Java 11 - LTS
        System.out.println("".isBlank());
        System.out.println(" ".isBlank());
        System.out.println("  ".isBlank());
        System.out.println("-".isBlank());
        System.out.println("test".isBlank());
        System.out.println("    ".isBlank());

        String line = "A\nA\nA\nA\nA\nA\nA\nA\nA\nA\nA\nA\nA\n";
        System.out.println(line.lines().count());
        String repeat = "test".repeat(100);
        System.out.println(repeat);

        //metoda strip na Stringach - usuwanie wiekszosc bialych znakow lepiej niz trim
        char char1 = '\u0020';
        char char2 = '\u2000';
        String data1 = char1 + "test" + char1;
        String data2 = char2 + "test" + char2;

        System.out.println("data1.trim()#:" +data1.trim() + "#");
        System.out.println("data1.strip()#:" +data1.strip() + "#");

        System.out.println("data2.trim()#:" +data2.trim() + "#");
        System.out.println("data2.strip()#:" +data2.strip() + "#");

        Files.writeString(Paths.get("test.txt"), "someText");
        String result = Files.readString(Paths.get("test.txt"));
        System.out.println(result);
    }
}
