package org.example;
import java.util.*;
public class Main {
    public static void main() {
        List<String> li=List.of("java","kafka","spring");
        
        List<String> upper= li.stream().map(String::toUpperCase).toList();
        System.out.println(upper);

    }
}
