package LLD.SPLIT_WISE.EXPENSE.SPLIT;

import java.util.List;

public class PercentageSplitStrategy implements SplitStrategy {

    @Override
    public void validate(List<Split> splits, double totalAmount) {
        double sum = 0;
        for (Split split : splits) {
            sum += split.getValue();
        }
        if (sum != 100) {
            throw new RuntimeException("Total percentage must be 100");
        }
    }

    @Override
    public void calculate(List<Split> splits, double totalAmount) {
        for (Split split : splits) {
            double amount = (split.getValue() / 100) * totalAmount;
            split.setValue(amount);
        }
    }
}
