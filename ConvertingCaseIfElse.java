import java.util.*;
import java.util.stream.Collectors;
class Main{
    public static void main(String[] args) {
        List<String> fruits=Arrays.asList("Apple","Mango","Guava","Jamun","Apricot");
        List<String> filteredFruits=fruits.stream()
                                     .map(f->f.startsWith("A")?f.toUpperCase():f.toLowerCase())
                                     .collect(Collectors.toList());
        for(String x: filteredFruits){
            System.out.println(x);
        }
    }
}
