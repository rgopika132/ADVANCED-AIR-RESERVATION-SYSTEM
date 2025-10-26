import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

/**
 * A complete Flight Reservation System GUI built using Java Swing.
 * Uses CardLayout and a modern color palette for enhanced usability and appeal.
 */
public class FlightReservationSystem extends JFrame implements ActionListener {

    // Card identifiers for CardLayout
    private static final String HOME = "HomeCard";
    private static final String REGISTER = "RegisterCard";
    private static final String LOGIN = "LoginCard";
    private static final String SEARCH_FLIGHTS = "SearchFlightsCard";
    private static final String BOOK_TICKET = "BookTicketCard";
    private static final String CANCEL_TICKET = "CancelTicketCard";
    private static final String VIEW_ETICKETS = "ViewEticketsCard";

    // --- Modern Color Palette and Fonts ---
    private static final Color PRIMARY_COLOR = new Color(49, 46, 129); // Deep Indigo
    private static final Color PRIMARY_HOVER = new Color(67, 56, 202); // Brighter Indigo (No longer used, but kept for clarity)
    private static final Color SECONDARY_COLOR = new Color(209, 237, 248); // Soft Sky Blue
    private static final Color TEXT_COLOR = new Color(30, 41, 59); // Dark Slate
    private static final Color SUCCESS_COLOR = new Color(16, 185, 129); // Emerald Green
    private static final Color DANGER_COLOR = new Color(239, 68, 68); // Red

    private static final Font HEADER_FONT = new Font("SansSerif", Font.BOLD, 36);
    private static final Font SUB_HEADER_FONT = new Font("SansSerif", Font.BOLD, 24);
    private static final Font BODY_FONT = new Font("SansSerif", Font.PLAIN, 14);

    private JPanel cards; // A panel that uses CardLayout
    private CardLayout cardLayout;

    // --- Components for Data Simulation (Placeholder) ---
    private Map<String, String> userDatabase = new HashMap<>();

    public FlightReservationSystem() {
        // Set system look and feel for a more native/cleaner look
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fails gracefully if L&F is unavailable
        }

        setTitle("Flight Reservation System (Java Swing)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700); // Increased size
        setLocationRelativeTo(null); // Center the window

        // Initialize CardLayout and the cards panel
        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        // Add all main views to the card panel
        cards.add(createHomePage(), HOME);
        cards.add(createRegistrationPage(), REGISTER);
        cards.add(createLoginPage(), LOGIN);
        cards.add(createSearchFlightsPage(), SEARCH_FLIGHTS);
        cards.add(createSimplePlaceholderPage("Book Ticket", "Proceed to booking details and payment..."), BOOK_TICKET);
        cards.add(createCancelTicketPage(), CANCEL_TICKET);
        cards.add(createViewEticketsPage(), VIEW_ETICKETS);

        // Add the navigation bar and the main content cards to the frame
        add(createNavigationBar(), BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);

        // Start on the home page
        cardLayout.show(cards, HOME);
        setVisible(true);
    }

    // --- 1. Navigation Bar Creation (Interactive) ---

    private JPanel createNavigationBar() {
        JPanel navPanel = new JPanel();
        navPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15)); // Increased spacing
        navPanel.setBackground(PRIMARY_COLOR);

        // Button names and card identifiers
        Map<String, String> navItems = new HashMap<>();
        navItems.put("Home", HOME);
        navItems.put("Register", REGISTER);
        navItems.put("Login", LOGIN);
        navItems.put("Search Flights", SEARCH_FLIGHTS);
        navItems.put("Book Ticket", BOOK_TICKET);
        navItems.put("Cancel Ticket", CANCEL_TICKET);
        navItems.put("View E-Tickets", VIEW_ETICKETS);

        for (Map.Entry<String, String> entry : navItems.entrySet()) {
            JButton button = new JButton(entry.getKey());
            button.setActionCommand(entry.getValue());
            button.addActionListener(this);
            // CHANGED: Set background to light color (SECONDARY_COLOR)
            button.setBackground(SECONDARY_COLOR); 
            // CHANGED: Set foreground to Black for high contrast
            button.setForeground(Color.BLACK); 
            button.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
            button.setFocusPainted(false);
            button.setFont(new Font("SansSerif", Font.BOLD, 15)); 

            navPanel.add(button);
        }

        return navPanel;
    }

    // --- 2. View/Page Implementations ---

    private JPanel createHomePage() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(SECONDARY_COLOR);

        JLabel title = new JLabel("Fly High: Reservation Portal");
        title.setFont(HEADER_FONT);
        title.setForeground(PRIMARY_COLOR);

        JLabel subtitle = new JLabel("Securely manage your flights. Use the navigation above to get started.");
        subtitle.setFont(BODY_FONT.deriveFont(Font.ITALIC, 18f));
        subtitle.setForeground(TEXT_COLOR.brighter());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);

        panel.add(title, gbc);
        gbc.gridy = 1;
        panel.add(subtitle, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(40, 10, 10, 10);
        panel.add(new JLabel(new ImageIcon("https://placehold.co/400x200/4c4681/ffffff?text=FLIGHT+SYSTEM")), gbc); // Placeholder image for visual appeal

        return panel;
    }

    // --- Registration Page ---
    private JTextField regUsernameField;
    private JPasswordField regPasswordField;

    private JPanel createRegistrationPage() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 1), // Light gray border
            new EmptyBorder(30, 40, 30, 40) // Inner padding
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel header = new JLabel("Create Your Account");
        header.setFont(SUB_HEADER_FONT);
        header.setForeground(PRIMARY_COLOR);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; formPanel.add(header, gbc);

        regUsernameField = new JTextField(25);
        regUsernameField.setToolTipText("Enter a unique username for your account.");
        regUsernameField.setFont(BODY_FONT);

        regPasswordField = new JPasswordField(25);
        regPasswordField.setToolTipText("Password must be at least 6 characters long.");
        regPasswordField.setFont(BODY_FONT);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; formPanel.add(regUsernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; formPanel.add(regPasswordField, gbc);

        JButton registerButton = new JButton("Register Now");
        registerButton.setBackground(SUCCESS_COLOR);
        registerButton.setForeground(Color.WHITE);
        // Font size 16 for form buttons remains the same
        registerButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        registerButton.setFocusPainted(false);
        registerButton.addActionListener(e -> handleRegistration());

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 10, 10, 10);
        formPanel.add(registerButton, gbc);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(SECONDARY_COLOR);
        panel.add(formPanel);
        return panel;
    }

    private void handleRegistration() {
        String username = regUsernameField.getText();
        String password = new String(regPasswordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and Password cannot be empty.", "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (userDatabase.containsKey(username)) {
            JOptionPane.showMessageDialog(this, "Username already exists. Please choose another.", "Registration Error", JOptionPane.ERROR_MESSAGE);
        } else {
            userDatabase.put(username, password);
            JOptionPane.showMessageDialog(this, "Registration successful! You can now log in.", "Success", JOptionPane.INFORMATION_MESSAGE);
            regUsernameField.setText("");
            regPasswordField.setText("");
            cardLayout.show(cards, LOGIN); // Redirect to login
        }
    }

    // --- Login Page ---
    private JTextField loginUsernameField;
    private JPasswordField loginPasswordField;

    private JPanel createLoginPage() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
            new EmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel header = new JLabel("Sign In");
        header.setFont(SUB_HEADER_FONT);
        header.setForeground(PRIMARY_COLOR);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; formPanel.add(header, gbc);


        loginUsernameField = new JTextField(25);
        loginUsernameField.setToolTipText("Enter your registered username.");
        loginUsernameField.setFont(BODY_FONT);

        loginPasswordField = new JPasswordField(25);
        loginPasswordField.setToolTipText("Enter your password.");
        loginPasswordField.setFont(BODY_FONT);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; formPanel.add(loginUsernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; formPanel.add(loginPasswordField, gbc);

        JButton loginButton = new JButton("Login");
        loginButton.setBackground(PRIMARY_COLOR);
        loginButton.setForeground(Color.WHITE);
        // Font size 16 for form buttons remains the same
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(e -> handleLogin());

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 10, 10, 10);
        formPanel.add(loginButton, gbc);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(SECONDARY_COLOR);
        panel.add(formPanel);
        return panel;
    }

    private void handleLogin() {
        String username = loginUsernameField.getText();
        String password = new String(loginPasswordField.getPassword());

        if (userDatabase.containsKey(username) && userDatabase.get(username).equals(password)) {
            JOptionPane.showMessageDialog(this, "Login successful!", "Welcome", JOptionPane.INFORMATION_MESSAGE);
            loginUsernameField.setText("");
            loginPasswordField.setText("");
            cardLayout.show(cards, HOME); // Redirect to home
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    // --- Search Flights Page ---
    private JPanel createSearchFlightsPage() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
            new EmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel header = new JLabel("Find Your Flight");
        header.setFont(SUB_HEADER_FONT);
        header.setForeground(PRIMARY_COLOR);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; formPanel.add(header, gbc);


        JTextField originField = new JTextField(20);
        originField.setToolTipText("Enter the departure city or airport code (e.g., NYC).");
        JTextField destinationField = new JTextField(20);
        destinationField.setToolTipText("Enter the arrival city or airport code (e.g., LHR).");
        JTextField departureDateField = new JTextField(20);
        departureDateField.setToolTipText("Format: YYYY-MM-DD.");
        JTextField returnDateField = new JTextField(20);
        returnDateField.setToolTipText("Optional. Leave blank for one-way flight. Format: YYYY-MM-DD.");

        // Row 1
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Origin City/Airport:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; formPanel.add(originField, gbc);
        // Row 2
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(new JLabel("Destination City/Airport:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; formPanel.add(destinationField, gbc);
        // Row 3
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(new JLabel("Departure Date:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; formPanel.add(departureDateField, gbc);
        // Row 4
        gbc.gridx = 0; gbc.gridy = 4; formPanel.add(new JLabel("Return Date (Optional):"), gbc);
        gbc.gridx = 1; gbc.gridy = 4; formPanel.add(returnDateField, gbc);

        JButton searchButton = new JButton("Search Flights");
        searchButton.setBackground(SUCCESS_COLOR);
        searchButton.setForeground(Color.WHITE);
        // Font size 16 for form buttons remains the same
        searchButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        searchButton.setFocusPainted(false);
        searchButton.addActionListener(e -> {
            // Placeholder search action
            String msg = String.format("Searching for flights from %s to %s on %s...",
                                      originField.getText(), destinationField.getText(), departureDateField.getText());
            JOptionPane.showMessageDialog(this, msg, "Search Initiated", JOptionPane.INFORMATION_MESSAGE);
        });

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 10, 10, 10);
        formPanel.add(searchButton, gbc);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(SECONDARY_COLOR);
        panel.add(formPanel);
        return panel;
    }

    // --- Cancel Ticket Page ---
    private JTextField cancelBookingRefField;

    private JPanel createCancelTicketPage() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
            new EmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel header = new JLabel("Cancel a Ticket");
        header.setFont(SUB_HEADER_FONT);
        header.setForeground(PRIMARY_COLOR);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; formPanel.add(header, gbc);

        cancelBookingRefField = new JTextField(25);
        cancelBookingRefField.setToolTipText("Enter the 5-7 character alphanumeric booking reference (PNR).");
        cancelBookingRefField.setFont(BODY_FONT);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Booking Reference:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; formPanel.add(cancelBookingRefField, gbc);

        JButton cancelButton = new JButton("Cancel Booking");
        cancelButton.setBackground(DANGER_COLOR);
        cancelButton.setForeground(Color.WHITE);
        // Font size 16 for form buttons remains the same
        cancelButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        cancelButton.setFocusPainted(false);
        cancelButton.addActionListener(e -> handleCancellation());

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 10, 10, 10);
        formPanel.add(cancelButton, gbc);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(SECONDARY_COLOR);
        panel.add(formPanel);
        return panel;
    }

    private void handleCancellation() {
        String bookingRef = cancelBookingRefField.getText();
        if (bookingRef.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid booking reference.", "Cancellation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        // Placeholder cancellation logic
        JOptionPane.showMessageDialog(this,
            "Booking " + bookingRef + " has been submitted for cancellation. Refund process will be initiated.",
            "Cancellation Confirmed", JOptionPane.WARNING_MESSAGE);
        cancelBookingRefField.setText("");
    }

    // --- View E-Tickets Page (Attractive Table) ---
    private JPanel createViewEticketsPage() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(SECONDARY_COLOR);

        JLabel title = new JLabel("Your Current E-Tickets", SwingConstants.CENTER);
        title.setFont(SUB_HEADER_FONT.deriveFont(Font.BOLD));
        title.setForeground(PRIMARY_COLOR);
        panel.add(title, BorderLayout.NORTH);

        // Sample ticket data (hardcoded for Swing example)
        String[] columnNames = {"ID", "Flight Route", "Date", "Status"};
        Object[][] data = {
            {"FL12345", "New York (NYC) to London (LHR)", "2024-12-25", "Confirmed"},
            {"FL67890", "LAX to SYD", "2024-01-15", "Confirmed"},
            {"FL11223", "Paris (CDG) to Dubai (DXB)", "2024-03-01", "Pending"},
            {"FL98765", "Tokyo (HND) to Seoul (ICN)", "2024-04-10", "Confirmed"}
        };

        JTable table = new JTable(data, columnNames);
        table.setFillsViewportHeight(true);
        table.setRowHeight(40); // Taller rows
        table.setFont(BODY_FONT.deriveFont(15f));
        table.setGridColor(new Color(229, 231, 235)); // Light grid lines
        table.setShowGrid(true);
        table.setSelectionBackground(PRIMARY_COLOR.brighter());
        table.setSelectionForeground(Color.WHITE);

        // Custom renderer to center text
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for(int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        // Stylized header
        JTableHeader header = table.getTableHeader();
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setFont(BODY_FONT.deriveFont(Font.BOLD, 16f));
        header.setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }


    // --- Generic Placeholder Page for simplicity ---
    private JPanel createSimplePlaceholderPage(String title, String message) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(SECONDARY_COLOR);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(HEADER_FONT);
        titleLabel.setForeground(PRIMARY_COLOR);

        JLabel messageLabel = new JLabel(message);
        messageLabel.setFont(BODY_FONT.deriveFont(Font.ITALIC, 18f));
        messageLabel.setForeground(TEXT_COLOR.brighter());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);

        panel.add(titleLabel, gbc);
        gbc.gridy = 1;
        panel.add(messageLabel, gbc);
        return panel;
    }

    // --- Action Listener for Navigation Buttons ---

    @Override
    public void actionPerformed(ActionEvent e) {
        // Use the action command (which is the card name) to switch views
        String cardName = e.getActionCommand();
        cardLayout.show(cards, cardName);
    }

    // --- Main Method to Run the Application ---

    public static void main(String[] args) {
        // SwingUtilities.invokeLater ensures the GUI is created and updated on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> new FlightReservationSystem());
    }
}
