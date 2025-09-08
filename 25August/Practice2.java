import java.util.Arrays;

public class Practice2{

    static int sum(int ...a){
        return Arrays.stream(a).sum();
    }

    public static void main(String[] args) {
        System.out.println(sum(10,20));
        System.out.println(sum(12,22,42,53));
        System.out.println(sum(new int[]{10,20,30,40}));
    }
}