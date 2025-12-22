package LLD.SPLIT_WISE.EXPENSE.SPLIT;

import java.util.List;

public interface SplitStrategy {
    void validate(List<Split> splits, double totalAmount);
    void calculate(List<Split> splits, double totalAmount);
}
