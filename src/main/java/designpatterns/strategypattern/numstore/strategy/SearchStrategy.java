package designpatterns.strategypattern.numstore.strategy;

import java.util.List;

public interface SearchStrategy {
    int search(int x, List<Integer> nums);
}
