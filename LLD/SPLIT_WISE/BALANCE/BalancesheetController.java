package LLD.SPLIT_WISE.BALANCE;

import java.util.HashMap;
import java.util.Map;

public class BalancesheetController {

    private final Map<String, Map<String, Balance>> sheet = new HashMap<>();

    public void addTransaction(String from, String to, double amount) {

        sheet.putIfAbsent(from, new HashMap<>());
        sheet.putIfAbsent(to, new HashMap<>());

        sheet.get(from).putIfAbsent(to, new Balance());
        sheet.get(to).putIfAbsent(from, new Balance());

        // from owes to
        sheet.get(from).get(to).owe += amount;

        // to gets back from
        sheet.get(to).get(from).getBack += amount;
    }

   public void showUserBalance(String userId) {
    if (!sheet.containsKey(userId)) return;

    Map<String, Balance> userBalances = sheet.get(userId);

    double totalOwe = 0;

    for (Balance b : userBalances.values()) {
        totalOwe += b.owe;
    }

    System.out.println(userId + " owes : " + totalOwe);

    for (Map.Entry<String, Balance> entry : userBalances.entrySet()) {
        String otherUser = entry.getKey();
        Balance b = entry.getValue();

        if (b.owe > 0) {
            System.out.println("- " + otherUser + " : " + b.owe);
        }
    }

    System.out.println("----------------");

    System.out.println(userId + " getBack :");

    for (Map.Entry<String, Balance> entry : userBalances.entrySet()) {
        String otherUser = entry.getKey();
        Balance b = entry.getValue();

        if (b.getBack > 0) {
            System.out.println("- " + otherUser + " : " + b.getBack);
        }
    }
}
}
