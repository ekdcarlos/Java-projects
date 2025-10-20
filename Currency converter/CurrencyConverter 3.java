import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.util.HashMap;

public class CurrencyConverter extends JFrame {
    private JTextField amountField;
    private JComboBox<String> fromCurrencyCombo;
    private JComboBox<String> toCurrencyCombo;
    private JLabel resultLabel;
    private JButton convertButton, clearButton, swapButton;

    private HashMap<String, Double> exchangeRates;

    public CurrencyConverter() {
        setTitle("Currency Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        initializeExchangeRates();
        initializeComponents();
        setVisible(true);
    }

    private void initializeExchangeRates() {
        exchangeRates = new HashMap<>();
        exchangeRates.put("USD", 1.0);
        exchangeRates.put("EUR", 0.85);
        exchangeRates.put("GBP", 0.73);
        exchangeRates.put("JPY", 110.5);
        exchangeRates.put("INR", 74.5);
        exchangeRates.put("KES", 110.0);
    }

    private void initializeComponents() {
        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(6, 2, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Amount input
        mainPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        mainPanel.add(amountField);

        // From currency
        mainPanel.add(new JLabel("From Currency:"));
        String[] currencies = {"USD", "EUR", "GBP", "JPY", "INR", "KES"};
        fromCurrencyCombo = new JComboBox<>(currencies);
        mainPanel.add(fromCurrencyCombo);

        // To currency
        mainPanel.add(new JLabel("To Currency:"));
        toCurrencyCombo = new JComboBox<>(currencies);
        toCurrencyCombo.setSelectedIndex(1);
        mainPanel.add(toCurrencyCombo);

        // Buttons
        convertButton = new JButton("Convert");
        swapButton = new JButton("Swap");
        clearButton = new JButton("Clear");

        mainPanel.add(convertButton);
        mainPanel.add(swapButton);
        mainPanel.add(clearButton);

        // Result
        mainPanel.add(new JLabel("Result:"));
        resultLabel = new JLabel("0.00");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        resultLabel.setForeground(Color.BLUE);
        mainPanel.add(resultLabel);

        add(mainPanel);
        addEventListeners();
    }

    private void addEventListeners() {
        convertButton.addActionListener(e -> convertCurrency());
        clearButton.addActionListener(e -> clearFields());
        swapButton.addActionListener(e -> swapCurrencies());
        amountField.addActionListener(e -> convertCurrency());
    }

    private void convertCurrency() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String fromCurrency = (String) fromCurrencyCombo.getSelectedItem();
            String toCurrency = (String) toCurrencyCombo.getSelectedItem();

            if (amount < 0) {
                showError("Please enter a positive amount!");
                return;
            }

            double result = convert(amount, fromCurrency, toCurrency);
            DecimalFormat df = new DecimalFormat("#,##0.00");
            resultLabel.setText(df.format(result) + " " + toCurrency);

        } catch (NumberFormatException ex) {
            showError("Please enter a valid number!");
        }
    }

    private double convert(double amount, String fromCurrency, String toCurrency) {
        if (fromCurrency.equals(toCurrency)) {
            return amount;
        }

        double amountInUSD = amount / exchangeRates.get(fromCurrency);
        return amountInUSD * exchangeRates.get(toCurrency);
    }

    private void swapCurrencies() {
        String from = (String) fromCurrencyCombo.getSelectedItem();
        String to = (String) toCurrencyCombo.getSelectedItem();

        fromCurrencyCombo.setSelectedItem(to);
        toCurrencyCombo.setSelectedItem(from);

        if (!amountField.getText().isEmpty()) {
            convertCurrency();
        }
    }

    private void clearFields() {
        amountField.setText("");
        resultLabel.setText("0.00");
        amountField.requestFocus();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CurrencyConverter());
    }
}