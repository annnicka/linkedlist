import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        MujSpojovySeznam seznam = new MujSpojovySeznam();
        seznam.addFirst(3);
        seznam.addFirst(4);
        seznam.addFirst(1);
        seznam.addFirst(2);

        System.out.println(seznam);
        System.out.println(seznam.indexOf(2));


    }
}
