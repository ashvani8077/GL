import java.util.Arrays;

public class Filter {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50,11};
        Arrays.stream(arr)
        .filter(x->x%2==0)
        .forEach(System.out::println);
    }
}
