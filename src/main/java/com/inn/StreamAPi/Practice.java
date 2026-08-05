package main.java.com.inn.StreamAPi;

import java.util.List;
import java.util.stream.Collectors;

public class Practice {

    static void main() {
        System.out.println("-".repeat(50)+"Java 12");

        String result = "hello"
                .transform(str -> str.toUpperCase())
                .transform(str -> "Prefix_" + str);
        System.out.println(result);

        System.out.println("-".repeat(50)+"Java 12");

        List<Integer> numbers = List.of(5, 10, 2, 8, 20, 3);
        var minMax=numbers.stream().collect(Collectors.teeing(Collectors.minBy(Integer::min),
                Collectors.maxBy(Integer::max),(min,max)->"Min"+min.get()+" Max"+max.get()));

        System.out.println(minMax);

        System.out.println("-".repeat(50)+"Java 14");

        var day=2;
        String dayName=switch (day){
            case  1,2,3,4,5-> "Weekdays";
            case 6,7 -> "Weekend";
            default -> throw new IllegalStateException("Unexpected value: " + day);
        };

        System.out.println(dayName);

        StringBuilder str=new StringBuilder("abc");
        StringBuilder str1=new StringBuilder("abc");
        System.out.println(str.equals(str1));
    }
}
