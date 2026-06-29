import java.util.*;
public class Map {
    public static void main(String[] args) {
        List<Integer> list=Arrays.asList(33, 10, 7);

        list.stream()
            .map(n -> n * n)
            .forEach(System.out::println);
    }
}
