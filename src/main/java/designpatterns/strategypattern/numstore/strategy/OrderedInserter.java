package designpatterns.strategypattern.numstore.strategy;

import java.util.List;

public class OrderedInserter implements InsertStrategy {
    @Override
    public void insert(int x, List<Integer> nums) {
        System.out.println("Ordered inserter");
    }
}
