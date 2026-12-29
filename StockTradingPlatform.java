import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Stock implements Serializable {
    private static final long serialVersionUID = 1L;

    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    String type;
    String stockName;
    int quantity;
    double amount;
    String date;

    Transaction(String type, String stockName,
                int quantity, double amount) {
        this.type = type;
        this.stockName = stockName;
        this.quantity = quantity;
        this.amount = amount;

        date = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );
    }

    public String toString() {
        return date + " | " + type + " | " + stockName
                + " | Quantity: " + quantity
                + " | Amount: Rs. " + amount;
    }
}

class PortfolioSnapshot implements Serializable {
    private static final long serialVersionUID = 1L;

    String date;
    double totalAssets;

    PortfolioSnapshot(double totalAssets) {
        this.totalAssets = totalAssets;

        date = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );
    }

    public String toString() {
        return date + " | Total Assets: Rs. " + totalAssets;
    }
}

class User implements Serializable {
    private static final long serialVersionUID = 1L;

    String name;
    double balance = 10000;

    HashMap<String, Integer> portfolio = new HashMap<>();

    User(String name) {
        this.name = name;
    }

    public void buyStock(String stockName, int quantity) {
        portfolio.put(
            stockName,
            portfolio.getOrDefault(stockName, 0) + quantity
        );
    }

    public void sellStock(String stockName, int quantity) {
        int remaining = portfolio.get(stockName) - quantity;

        if (remaining == 0) {
            portfolio.remove(stockName);
        } else {
            portfolio.put(stockName, remaining);
        }
    }
}

class AppData implements Serializable {
    private static final long serialVersionUID = 1L;

    User user;
    ArrayList<Transaction> transactions = new ArrayList<>();
    ArrayList<PortfolioSnapshot> history = new ArrayList<>();

    AppData(User user) {
        this.user = user;
    }
}

public class StockTradingPlatform extends JFrame {

    private static final String FILE_NAME = "stock_data.dat";
    private static final double INITIAL_BALANCE = 10000;

    User user;
    AppData data;

    LinkedHashMap<String, Stock> stocks = new LinkedHashMap<>();

    JLabel balanceLabel;

    public StockTradingPlatform() {

        setTitle("Stock Trading Platform");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadMarket();
        loadData();

        JLabel title = new JLabel("STOCK TRADING PLATFORM");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setHorizontalAlignment(JLabel.CENTER);

        JLabel welcome = new JLabel("Welcome, " + user.name);
        welcome.setHorizontalAlignment(JLabel.CENTER);
        welcome.setFont(new Font("Arial", Font.PLAIN, 16));

        balanceLabel = new JLabel();
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        balanceLabel.setHorizontalAlignment(JLabel.CENTER);
        updateBalance();
        JButton marketButton = new JButton("View Market");
        JButton buyButton = new JButton("Buy Stock");
        JButton sellButton = new JButton("Sell Stock");
        JButton portfolioButton = new JButton("My Portfolio");
        JButton historyButton = new JButton("Transaction History");
        JButton profitButton = new JButton("Profit / Loss");
        JButton performanceButton = new JButton("Performance History");

        marketButton.addActionListener(e -> viewMarket());
        buyButton.addActionListener(e -> buyStock());
        sellButton.addActionListener(e -> sellStock());
        portfolioButton.addActionListener(e -> viewPortfolio());
        historyButton.addActionListener(e -> viewHistory());
        profitButton.addActionListener(e -> viewProfitLoss());
        performanceButton.addActionListener(e -> viewPerformance());

        JPanel panel = new JPanel(new GridLayout(7, 1, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 80, 15, 80));

        panel.add(marketButton);
        panel.add(buyButton);
        panel.add(sellButton);
        panel.add(portfolioButton);
        panel.add(historyButton);
        panel.add(profitButton);
        panel.add(performanceButton);

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        topPanel.add(title);
        topPanel.add(welcome);

        add(topPanel, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
        add(balanceLabel, BorderLayout.SOUTH);

        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                saveData();
            }
        });

        setVisible(true);
    }

    // Stock Market Data

    void loadMarket() {

        stocks.put("TCS", new Stock("TCS", 3500));
        stocks.put("INFOSYS", new Stock("Infosys", 1500));
        stocks.put("RELIANCE", new Stock("Reliance", 2500));
        stocks.put("WIPRO", new Stock("Wipro", 500));
        stocks.put("HDFC BANK", new Stock("HDFC Bank", 1700));
    }

    // Load saved data

    void loadData() {

        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            data = (AppData) input.readObject();
            user = data.user;

            JOptionPane.showMessageDialog(
                this,
                "Previous account data loaded successfully!"
            );

        } catch (FileNotFoundException e) {

            String name = JOptionPane.showInputDialog(
                this, "Enter your name:"
            );

            if (name == null || name.trim().isEmpty()) {
                name = "User";
            }

            user = new User(name.trim());
            data = new AppData(user);

            saveData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Could not load saved data. Starting a new account."
            );

            user = new User("User");
            data = new AppData(user);
            saveData();
        }
if (data.history.isEmpty()) {
            recordPerformance();
        }
    }

    // Save data to file

    void saveData() {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            output.writeObject(data);

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error saving data: " + e.getMessage()
            );
        }
    }

    // Display market

    void viewMarket() {

        StringBuilder result = new StringBuilder();
        result.append("STOCK MARKET DATA\n\n");

        for (Stock stock : stocks.values()) {
            result.append(stock.getName())
                  .append(" - Rs. ")
                  .append(stock.getPrice())
                  .append("\n");
        }

        JOptionPane.showMessageDialog(this, result.toString());
    }

    // Get stock

    Stock getStock(String name) {
        if (name == null) {
            return null;
        }

        return stocks.get(name.trim().toUpperCase());
    }

    // Buy stock

    void buyStock() {

        String name = JOptionPane.showInputDialog(
            this, "Enter stock name (TCS, Infosys, Reliance, Wipro, HDFC Bank):"
        );

        if (name == null) return;

        Stock stock = getStock(name);

        if (stock == null) {
            JOptionPane.showMessageDialog(this, "Stock not found!");
            return;
        }

        String input = JOptionPane.showInputDialog(
            this, "Enter quantity:"
        );

        if (input == null) return;

        try {

            int quantity = Integer.parseInt(input);

            if (quantity <= 0) {
                JOptionPane.showMessageDialog(this, "Enter a valid quantity!");
                return;
            }

            double total = stock.getPrice() * quantity;

            if (total > user.balance) {
                JOptionPane.showMessageDialog(this, "Insufficient balance!");
                return;
            }

            user.balance -= total;
            user.buyStock(stock.getName(), quantity);

            data.transactions.add(
                new Transaction("BUY", stock.getName(), quantity, total)
            );

            recordPerformance();
            saveData();
            updateBalance();

            JOptionPane.showMessageDialog(
                this,
                "Stock purchased successfully!\n"
                + "Stock: " + stock.getName()
                + "\nQuantity: " + quantity
                + "\nTotal: Rs. " + total
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter a valid number!");
        }
    }

    // Sell stock

    void sellStock() {

        String name = JOptionPane.showInputDialog(
            this, "Enter stock name to sell:"
        );

        if (name == null) return;

        Stock stock = getStock(name);

        if (stock == null) {
            JOptionPane.showMessageDialog(this, "Stock not found!");
            return;
}

        String stockName = stock.getName();

        if (!user.portfolio.containsKey(stockName)) {
            JOptionPane.showMessageDialog(
                this, "You don't own this stock!"
            );
            return;
        }

        String input = JOptionPane.showInputDialog(
            this, "Enter quantity to sell:"
        );

        if (input == null) return;

        try {

            int quantity = Integer.parseInt(input);

            if (quantity <= 0) {
                JOptionPane.showMessageDialog(this, "Enter a valid quantity!");
                return;
            }

            int owned = user.portfolio.get(stockName);

            if (quantity > owned) {
                JOptionPane.showMessageDialog(
                    this, "You don't have enough shares!"
                );
                return;
            }

            double total = stock.getPrice() * quantity;

            user.balance += total;
            user.sellStock(stockName, quantity);

            data.transactions.add(
                new Transaction("SELL", stockName, quantity, total)
            );

            recordPerformance();
            saveData();
            updateBalance();

            JOptionPane.showMessageDialog(
                this,
                "Stock sold successfully!\n"
                + "Stock: " + stockName
                + "\nQuantity: " + quantity
                + "\nMoney received: Rs. " + total
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter a valid number!");
        }
    }

    // Display portfolio

    void viewPortfolio() {

        StringBuilder result = new StringBuilder();
        result.append("MY PORTFOLIO\n\n");

        double totalValue = 0;

        if (user.portfolio.isEmpty()) {
            result.append("No stocks purchased yet.\n");
        } else {

            for (String name : user.portfolio.keySet()) {

                int quantity = user.portfolio.get(name);
                double value = stocks.get(name).getPrice() * quantity;

                totalValue += value;

                result.append(name)
                      .append(" | Shares: ")
                      .append(quantity)
                      .append(" | Value: Rs. ")
                      .append(value)
                      .append("\n");
            }
        }

        result.append("\nTotal Stock Value: Rs. ").append(totalValue);
        result.append("\nAvailable Balance: Rs. ").append(user.balance);

        JOptionPane.showMessageDialog(this, result.toString());
    }

    // Transaction history

    void viewHistory() {

        StringBuilder result = new StringBuilder();
        result.append("TRANSACTION HISTORY\n\n");

        if (data.transactions.isEmpty()) {
            result.append("No transactions available.");
        } else {

            for (Transaction transaction : data.transactions) {
                result.append(transaction.toString()).append("\n\n");
            }
        }

        JTextArea area = new JTextArea(result.toString(), 18, 45);
        area.setEditable(false);

        JOptionPane.showMessageDialog(
            this, new JScrollPane(area), "Transaction History",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Calculate profit and loss

    void viewProfitLoss() {

        double investmentValue = calculateStockValue();

        double totalAssets = user.balance + investmentValue;

        double profitLoss = totalAssets - INITIAL_BALANCE;

        String status = profitLoss >= 0 ? "PROFIT" : "LOSS";

        String result =
            "PORTFOLIO PERFORMANCE\n\n"
            + "Initial Balance: Rs. " + INITIAL_BALANCE + "\n"
            + "Current Balance: Rs. " + user.balance + "\n"
            + "Stock Value: Rs. " + investmentValue + "\n"
            + "Total Assets: Rs. " + totalAssets + "\n"
            + status + ": Rs. " + Math.abs(profitLoss);

        JOptionPane.showMessageDialog(this, result);
    }

    // Calculate current stock value

    double calculateStockValue() {

        double total = 0;

        for (String name : user.portfolio.keySet()) {

            int quantity = user.portfolio.get(name);

            total += stocks.get(name).getPrice() * quantity;
        }

        return total;
    }

    // Record performance

    void recordPerformance() {

        double totalAssets = user.balance + calculateStockValue();

        data.history.add(new PortfolioSnapshot(totalAssets));
    }

    // View performance over time

    void viewPerformance() {

        StringBuilder result = new StringBuilder();
        result.append("PORTFOLIO PERFORMANCE HISTORY\n\n");

        if (data.history.isEmpty()) {
            result.append("No performance records available.");
        } else {

            for (PortfolioSnapshot snapshot : data.history) {
                result.append(snapshot.toString()).append("\n\n");
            }
        }

        JTextArea area = new JTextArea(result.toString(), 18, 45);
        area.setEditable(false);

        JOptionPane.showMessageDialog(
            this, new JScrollPane(area), "Performance History",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Update account balance

    void updateBalance() {

        balanceLabel.setText(
            "Account Balance: Rs. " + user.balance
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new StockTradingPlatform()
        );
    }
}
