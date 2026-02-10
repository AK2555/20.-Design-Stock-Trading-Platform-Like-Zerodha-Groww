package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        TradingService trade = new TradingService();

// add ACME@90
        trade.addStock("ACME", 90);

// create user U3 with 10,000 cash
        trade.addUser("U3", 10000);

// 1️⃣ check initial balance for U3, return 10000
        System.out.println("1 " + trade.getAccountBalance("U3"));

// 2️⃣ place MARKET BUY 50 ACME @ 90, return FILLED
        System.out.println("2 " + trade.submitOrder("U3", "ACME", "MARKET", "BUY", 50, 0));

// 3️⃣ balance after buy, return 5500
        System.out.println("3 " + trade.getAccountBalance("U3"));

// update ACME price to 120
        trade.addStock("ACME", 120);

// 4️⃣ show all stocks, return ["ACME 120"]
        System.out.println("4 " + trade.showStocks());

// 5️⃣ place LIMIT SELL 20 ACME @ 110, return FILLED
        System.out.println("5 " + trade.submitOrder("U3", "ACME", "LIMIT", "SELL", 20, 110));

// 6️⃣ balance after selling 20, return 7900
        System.out.println("6 " + trade.getAccountBalance("U3"));

// 7️⃣ attempt LIMIT SELL 40 ACME @ 150, return REJECTED
        System.out.println("7 " + trade.submitOrder("U3", "ACME", "LIMIT", "SELL", 40, 150));

// 8️⃣ balance unchanged after REJECTED, return 7900
        System.out.println("8 " + trade.getAccountBalance("U3"));

// 9️⃣ place LIMIT SELL 10 ACME @ 150, return OPEN
        System.out.println("9 " + trade.submitOrder("U3", "ACME", "LIMIT", "SELL", 10, 150));

// 🔟 balance unchanged for OPEN, return 7900
        System.out.println("10 " + trade.getAccountBalance("U3"));

// 1️⃣1️⃣ place MARKET SELL 5 ACME @ 120, return FILLED
        System.out.println("11 " + trade.submitOrder("U3", "ACME", "MARKET", "SELL", 5, 0));

// 1️⃣2️⃣ balance after market sell, return 8500
        System.out.println("12 " + trade.getAccountBalance("U3"));

// raise ACME price to 160 (auto-fill OPEN LIMIT SELL)
        trade.addStock("ACME", 160);

// 1️⃣3️⃣ balance after auto-fill, return 10100
        System.out.println("13 " + trade.getAccountBalance("U3"));

// 1️⃣4️⃣ show all stocks, return ["ACME 160"]
        System.out.println("14 " + trade.showStocks());

// 1️⃣5️⃣ view holdings for U3, return ["ACME 15"]
        System.out.println("15 " + trade.viewStockHoldings("U3"));

// 1️⃣6️⃣ view orders for U3
        System.out.println("16 " + trade.viewOrders("U3"));


    }
}
//1 10000
//        2 FILLED
//3 5500
//        4 [ACME 120]
//        5 FILLED
//6 7900
//        7 REJECTED
//8 7900
//        9 OPEN
//10 7900
//        11 FILLED
//12 8500
//        13 10100
//        14 [ACME 160]
//        15 [ACME 15]
//        16 [ACME BUY 50 MARKET FILLED,
//ACME SELL 20 LIMIT FILLED,
//ACME SELL 40 LIMIT REJECTED,
//ACME SELL 10 LIMIT FILLED,
//ACME SELL 5 MARKET FILLED]
