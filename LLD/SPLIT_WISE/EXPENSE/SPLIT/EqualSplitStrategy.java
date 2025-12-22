package LLD.SPLIT_WISE.EXPENSE.SPLIT;

import java.util.List;

public class EqualSplitStrategy implements SplitStrategy {

    @Override
    public void validate(List<Split> splits, double totalAmount) {
        if (splits == null || splits.isEmpty()) {
            throw new RuntimeException("No users to split");
        }
    }

    @Override
    public void calculate(List<Split> splits, double totalAmount) {
        double equalAmount = totalAmount / splits.size();
        for (Split split : splits) {
            split.setValue(equalAmount);
        }
    }
    
}
