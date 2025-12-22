package LLD.SPLIT_WISE.USER;
import LLD.SPLIT_WISE.BALANCE.BalancesheetController;

public class Main {

    public static void main(String[] args) {

        BalancesheetController balanceController = new BalancesheetController();

        balanceController.addTransaction("f1", "kaviyarasu", 500);
        balanceController.addTransaction("f2", "kaviyarasu", 500);
        balanceController.addTransaction("kaviyarasu", "f3", 300);
        balanceController.showUserBalance("kaviyarasu");
    }
}
