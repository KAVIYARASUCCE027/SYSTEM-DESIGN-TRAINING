package LLD.SPLIT_WISE.EXPENSE.SPLIT;

public class SplitStrategyFactory {

    public static SplitStrategy getStrategy(SplitType splitType) {

        switch (splitType) {
            case EQUAL:
                return new EqualSplitStrategy();

            case PERCENTAGE:
                return new PercentageSplitStrategy();

            case UNEQUAL:
            case EXACT:
                return new UnequalSplitStrategy();

            default:
                throw new RuntimeException("Invalid split type");
        }
    }
}
