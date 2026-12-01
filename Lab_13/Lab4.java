package Lab_13;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

class Stack<T> {
    private List<T> items = new ArrayList<T>();

    void push(T item) {
        items.add(item);
    }

    T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return items.remove(items.size() - 1);
    }

    boolean isEmpty() {
        return items.isEmpty();
    }

    int size() {
        return items.size();
    }
}

public class Lab4 {
    public static void main(String[] args) {
        Stack<Integer> numbers = new Stack<Integer>();
        numbers.push(1);
        numbers.push(2);
        numbers.push(3);
        while (!numbers.isEmpty()) {
            System.out.println(numbers.pop());
        }

        Stack<String> words = new Stack<String>();
        words.push("one");
        words.push("two");
        System.out.println(words.pop());
        System.out.println(words.size());
    }
}