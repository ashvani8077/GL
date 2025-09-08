import java.util.Arrays;
import java.util.List;

public class Practice {
    public static void main(String[] args) {
        List<Integer> list=Arrays.asList(10,20,30,40,50);

        list.stream()
        .filter(val->val%2==0)
        .toList()
        .forEach(System.out::println);



        System.out.println(list);
    }
}
