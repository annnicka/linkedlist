import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedListIterator implements Iterator<Integer> {

    private Node aktualni;

    public LinkedListIterator(Node aktualni) {
        this.aktualni = aktualni;
    }

    @Override
    public boolean hasNext() {
        System.out.println();
        return aktualni>0;
    }

    @Override
    public Integer next(int value) throws NoSuchElementException {
        try{
            aktualni--;
            System.out.println(aktualni+1);

        }catch (){
            throw NoSuchElementException;
        }
    }
}
