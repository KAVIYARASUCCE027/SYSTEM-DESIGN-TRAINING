package LLD.SPLIT_WISE.EXPENSE.SPLIT;

import java.util.List;

public class UnequalSplitStrategy implements SplitStrategy {

    @Override
    public void validate(List<Split> splits, double totalAmount) {
        double sum = 0;
        for (Split split : splits) {
            sum += split.getValue();
        }
        if (sum != totalAmount) {
            throw new RuntimeException("Split amounts do not match total");
        }
    }

    @Override
    public void calculate(List<Split> splits, double totalAmount) {
        
    }
}
