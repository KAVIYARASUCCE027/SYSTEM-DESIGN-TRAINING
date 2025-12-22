package LLD.SPLIT_WISE.EXPENSE;

import java.util.List;

import LLD.SPLIT_WISE.BALANCE.BalancesheetController;
import LLD.SPLIT_WISE.EXPENSE.SPLIT.Split;
import LLD.SPLIT_WISE.EXPENSE.SPLIT.SplitStrategy;
import LLD.SPLIT_WISE.USER.User;

public class ExpenseController {

    private final BalancesheetController balancesheetController;

    public ExpenseController(BalancesheetController balancesheetController) {
        this.balancesheetController = balancesheetController;
    }

    public void addExpense(
            double amount,
            User paidBy,
            List<Split> splits,
            SplitStrategy strategy
    ) {
        strategy.calculate(splits,amount);

        for (Split split : splits) {
            if (!split.getUserId().equals(paidBy.getId())) {

                balancesheetController.addTransaction(
                        split.getUserId(),
                        paidBy.getId(),
                        split.getValue()
                );
            }
        }
    }
}
