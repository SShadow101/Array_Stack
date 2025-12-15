import java.lang.reflect.Array;

public class ArrayStack <T>{
    private Object[] array;
    private int size;

    public ArrayStack(){
        this(8);
    }

    public ArrayStack(int capacity){
        if (capacity <= 0){
            System.out.println("Размер стэка должен быть больше 0");
            return;
        }
        array = new Object[capacity];
    }

    public void push(T value){
        if (size == array.length){
            increaseCapacity();
        }
        array[size] = value;
        size++;
    }

    public T pop(){
        if (isEmpty()){
            System.out.println("Стек пустой");
            return null;
        }
        if (shrinkIsNeeded()){
            decreaseCapacity();
        }
        size--;
        return (T) array[size];

    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public int getInitialCapacity(){
        return array.length;
    }

    public void clear(){
        for (int i = 0; i < size; i++) {
            array[i] = null;
        }
        size = 0;
    }

    public boolean shrinkIsNeeded(){
        return size > 0 && size < array.length/4;
    }

    public T peek(){
        if (isEmpty()){
            System.out.println("Стек пустой");
            return null;
        }
        return (T) array[size-1];
    }

    private void increaseCapacity() {
        Object[] newArray = new Object[array.length * 2];
        System.arraycopy(array, 0, newArray, 0, size);
        array = newArray;
    }

    private void decreaseCapacity() {
        Object[] newArray = new Object[array.length / 2];
        System.arraycopy(array, 0, newArray, 0, size);
        array = newArray;
    }

    @Override
    public String toString() {

        if (isEmpty()){
            return "[]";
        }
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            result.append(array[i]);
            if (i < size - 1) {
                result.append(", ");
            }
        }
        result.append("]");
        return result.toString();
    }
}
