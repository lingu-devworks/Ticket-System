import java.util.*;

public class New {
    public static void main(String[] args) {
        List<Integer> list=Arrays.asList(10, 20, 30, 5);

        list.stream()
            .filter(n -> n > 15)
            .forEach(System.out::println);
    }
}
