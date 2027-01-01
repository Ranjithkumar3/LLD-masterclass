package designpatterns.strategypattern.numstore.withoutstrategy;

import java.util.ArrayList;
import java.util.List;

public class NumberStore {
    List<Integer> numbers;

    public NumberStore() {
        this.numbers = new ArrayList<>();
    }

    public void insert(int x, String type) {
        if("ORDERED".equalsIgnoreCase(type)) {
            orderedInsert(x);
        } else if ("UNORDERED".equalsIgnoreCase(type)) {
            unorderedInsert(x);
        }
    }

    public int search(int x, String type) {
        if("LINEAR".equalsIgnoreCase(type)) {
            return linearSearch(x);
        } else if ("BINARY".equalsIgnoreCase(type)) {
            //Binary search
            return binarySearch(x);
        }

        return -1;
    }

    private void orderedInsert(int x) {

    }

    private void unorderedInsert(int x) {

    }

    private int linearSearch(int x) {
        return 0;
    }

    private int binarySearch(int x) {
        return 0;
    }
}

//Negatives:
//OCP violation
//SRP violation Big bloated class
//Tight coupling - This class knows impl details of every sort and search methods

