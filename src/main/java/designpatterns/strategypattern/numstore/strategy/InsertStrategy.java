package designpatterns.strategypattern.numstore.strategy;

import java.util.List;

public interface InsertStrategy {
    void insert(int x, List<Integer> nums);
}
