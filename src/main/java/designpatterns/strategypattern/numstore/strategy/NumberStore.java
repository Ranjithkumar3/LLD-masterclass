package designpatterns.strategypattern.numstore.strategy;

import java.util.ArrayList;
import java.util.List;

public class NumberStore {
    List<Integer> numbers;
    SearchStrategy searchStrategy;
    InsertStrategy insertStrategy;

    public NumberStore(SearchStrategy searchStrategy, InsertStrategy insertStrategy) {
        this.numbers = new ArrayList<>();
        this.insertStrategy = insertStrategy;
        this.searchStrategy = searchStrategy;
    }

    public void insert(int x) {
        insertStrategy.insert(x, numbers);
    }

    public int search(int x, String type) {
        return searchStrategy.search(x, numbers);
    }
}
//Negatives:
//OCP violation
//SRP violation Big bloated class
//Tight coupling - This class knows impl details of every sort and search methods

