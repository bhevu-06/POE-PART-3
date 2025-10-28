/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.poe_part_2;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;
import java.awt.image.BufferedImage;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

/**
 *
 * @author RC_Student_Lab
 */
public class POE_PART_2 {

    private static boolean exit;
    private static int Total_messages;
    private static int messageCounter = 0;
    private static final JSONArray sentMessages = new JSONArray();
    
    // Main frame that will be resizable
    private static JFrame mainFrame;
    private static CardLayout cardLayout;
    private static JPanel cardPanel;
    
    // Animation timer - using javax.swing.Timer specifically
    private static javax.swing.Timer animationTimer;
    private static int animationFrame = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }

    // --------------------- GUI SETUP ---------------------
    
    static void createAndShowGUI() {
        // Create main frame with flexible size
        mainFrame = new JFrame("Vibe Chat Application 💬");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setPreferredSize(new Dimension(700, 500)); // Slightly larger for better visuals
        mainFrame.setMinimumSize(new Dimension(500, 400));
        
        // Set application icon
        mainFrame.setIconImage(createDefaultIcon());
        
        // Make window resizable
        mainFrame.setResizable(true);

        // Create card layout for different screens
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBackground(new Color(240, 245, 255)); // Light blue background
        
        // Create different panels
        cardPanel.add(createLoginPanel(), "LOGIN");
        cardPanel.add(createMainMenuPanel(), "MAIN_MENU");
        cardPanel.add(createMessagePanel(), "MESSAGE");
        cardPanel.add(createViewMessagesPanel(), "VIEW_MESSAGES");
        
        mainFrame.add(cardPanel);
        mainFrame.pack();
        mainFrame.setLocationRelativeTo(null); // Center on screen
        mainFrame.setVisible(true);
        
        // Start animation timer
        startBackgroundAnimation();
        
        // Start with login screen
        cardLayout.show(cardPanel, "LOGIN");
    }

    // --------------------- ANIMATION METHODS ---------------------
    
    private static void startBackgroundAnimation() {
        animationTimer = new javax.swing.Timer(500, e -> {
            animationFrame = (animationFrame + 1) % 4;
            // Update any components that use animated icons
            SwingUtilities.invokeLater(() -> {
                mainFrame.repaint();
            });
        });
        animationTimer.start();
    }
    
    private static Image createDefaultIcon() {
        // Create a simple chat icon
        BufferedImage icon = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = icon.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw chat bubble
        g2d.setColor(new Color(70, 130, 255));
        g2d.fillRoundRect(4, 4, 24, 20, 10, 10);
        g2d.setColor(Color.WHITE);
        g2d.fillRoundRect(8, 8, 16, 12, 5, 5);
        
        g2d.dispose();
        return icon;
    }
    
    private static String getAnimatedIcon() {
        String[] icons = {"💬", "✨", "🌟", "💫"};
        return icons[animationFrame % icons.length];
    }

    // --------------------- PANEL CREATION METHODS ---------------------

    static JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.setBackground(new Color(240, 245, 255));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Animated title
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel titleLabel = new JLabel("Vibe Chat Login " + getAnimatedIcon(), JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(70, 130, 255));
        panel.add(titleLabel, gbc);
        
        // Subtitle
        gbc.gridy = 1;
        JLabel subtitleLabel = new JLabel("Connect and communicate with style", JLabel.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(100, 100, 100));
        panel.add(subtitleLabel, gbc);
        
        // Spacer
        gbc.gridy = 2;
        panel.add(Box.createVerticalStrut(20), gbc);
        
        // Username
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        JLabel userLabel = new JLabel("👤 Username:");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(userLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 3;
        JTextField usernameField = createStyledTextField();
        usernameField.setPreferredSize(new Dimension(200, 35));
        panel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 4;
        JLabel passLabel = new JLabel("🔒 Password:");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(passLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 4;
        JPasswordField passwordField = createStyledPasswordField();
        passwordField.setPreferredSize(new Dimension(200, 35));
        panel.add(passwordField, gbc);
        
        // Login button with animation
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        JButton loginButton = createPrimaryButton("🚀 Login to Vibe Chat");
        loginButton.setPreferredSize(new Dimension(250, 40));
        panel.add(loginButton, gbc);
        
        // Login action with loading animation
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            
            // Show loading state
            loginButton.setText("⏳ Authenticating...");
            loginButton.setEnabled(false);
            
            // Simulate loading delay for better UX - using Swing Timer
            javax.swing.Timer loginTimer = new javax.swing.Timer(1000, ev -> {
                if (login(username, password)) {
                    usernameField.setText("");
                    passwordField.setText("");
                    cardLayout.show(cardPanel, "MAIN_MENU");
                }
                loginButton.setText("🚀 Login to Vibe Chat");
                loginButton.setEnabled(true);
                ((javax.swing.Timer)ev.getSource()).stop();
            });
            loginTimer.setRepeats(false);
            loginTimer.start();
        });
        
        // Enter key support
        passwordField.addActionListener(e -> loginButton.doClick());
        
        return panel;
    }

    static JPanel createMainMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 245, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Header with animation
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(240, 245, 255));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JLabel titleLabel = new JLabel("Vibe Chat Dashboard " + getAnimatedIcon(), JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(70, 130, 255));
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        // Stats panel
        JPanel statsPanel = new JPanel(new FlowLayout());
        statsPanel.setBackground(new Color(240, 245, 255));
        
        JLabel statsLabel = new JLabel("📊 Total Messages: " + sentMessages.size());
        statsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statsLabel.setForeground(new Color(100, 100, 100));
        statsPanel.add(statsLabel);
        
        headerPanel.add(statsPanel, BorderLayout.SOUTH);
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Menu buttons panel
        JPanel menuPanel = new JPanel(new GridLayout(0, 2, 15, 15));
        menuPanel.setBackground(new Color(240, 245, 255));
        
        // Menu buttons with icons
        String[][] buttonData = {
            {"📝 Draft A Message", "Draft"},
            {"📨 Show Recently Sent Messages", "Recently"},
            {"👥 Display Sender/Recipient", "Sender/Recipient"},
            {"📏 Display Longest Message", "Longest"},
            {"🔍 Search Messages by Recipient", "Search"},
            {"🗑️ Delete Message Using Hash", "Delete"},
            {"📊 Display Full Message Report", "Full Report"},
            {"🚪 Exit Application", "Exit"}
        };
        
        for (String[] data : buttonData) {
            JButton button = createMenuButton(data[0]);
            button.setPreferredSize(new Dimension(280, 60));
            
            // Add actions based on button text
            if (data[1].contains("Draft")) {
                button.addActionListener(e -> cardLayout.show(cardPanel, "MESSAGE"));
            } else if (data[1].contains("Recently")) {
                button.addActionListener(e -> showRecentlySentMessages());
            } else if (data[1].contains("Sender/Recipient")) {
                button.addActionListener(e -> displaySenderAndRecipients());
            } else if (data[1].contains("Longest")) {
                button.addActionListener(e -> displayLongestMessage());
            } else if (data[1].contains("Search")) {
                button.addActionListener(e -> searchRecipient());
            } else if (data[1].contains("Delete")) {
                button.addActionListener(e -> deleteUsingHash());
            } else if (data[1].contains("Full Report")) {
                button.addActionListener(e -> reportWithFullDetails());
            } else if (data[1].contains("Exit")) {
                button.addActionListener(e -> exitApplication());
            }
            
            menuPanel.add(button);
        }
        
        JScrollPane scrollPane = new JScrollPane(menuPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(new Color(240, 245, 255));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    static JPanel createMessagePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        panel.setBackground(new Color(240, 245, 255));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Title with animation
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel titleLabel = new JLabel("✍️ Compose Your Message " + getAnimatedIcon(), JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(70, 130, 255));
        panel.add(titleLabel, gbc);
        
        // Recipient field
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        JLabel recipientLabel = new JLabel("📞 Recipient:");
        recipientLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(recipientLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        JTextField recipientField = createStyledTextField();
        recipientField.setPreferredSize(new Dimension(250, 35));
        panel.add(recipientField, gbc);
        
        // Message area with scroll
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        JLabel messageLabel = new JLabel("💭 Message:");
        messageLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(messageLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        JTextArea messageArea = new JTextArea(10, 40);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        JScrollPane scrollPane = new JScrollPane(messageArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        panel.add(scrollPane, gbc);
        
        // Character counter with progress animation
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0.0;
        JPanel counterPanel = new JPanel(new BorderLayout());
        counterPanel.setBackground(new Color(240, 245, 255));
        
        JProgressBar progressBar = new JProgressBar(0, 250);
        progressBar.setPreferredSize(new Dimension(100, 6));
        progressBar.setStringPainted(false);
        
        JLabel charCountLabel = new JLabel("📊 Characters: 0/250", JLabel.CENTER);
        charCountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        
        counterPanel.add(progressBar, BorderLayout.CENTER);
        counterPanel.add(charCountLabel, BorderLayout.SOUTH);
        panel.add(counterPanel, gbc);
        
        // Update character count with animation
        messageArea.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { updateCount(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { updateCount(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updateCount(); }
            
            private void updateCount() {
                int length = messageArea.getText().length();
                charCountLabel.setText("📊 Characters: " + length + "/250");
                progressBar.setValue(length);
                
                if (length > 250) {
                    charCountLabel.setForeground(Color.RED);
                    progressBar.setForeground(Color.RED);
                } else if (length > 200) {
                    charCountLabel.setForeground(Color.ORANGE);
                    progressBar.setForeground(Color.ORANGE);
                } else {
                    charCountLabel.setForeground(new Color(70, 130, 255));
                    progressBar.setForeground(new Color(70, 130, 255));
                }
            }
        });
        
        // Button panel
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(new Color(240, 245, 255));
        
        JButton sendButton = createSuccessButton("🚀 Send Message");
        JButton storeButton = createPrimaryButton("💾 Store Message");
        JButton discardButton = createDangerButton("🗑️ Discard");
        JButton backButton = createSecondaryButton("← Back to Menu");
        
        buttonPanel.add(sendButton);
        buttonPanel.add(storeButton);
        buttonPanel.add(discardButton);
        buttonPanel.add(backButton);
        
        panel.add(buttonPanel, gbc);
        
        // Button actions with animations
        sendButton.addActionListener(e -> {
            if (validateAndSendMessage(recipientField.getText(), messageArea.getText(), false)) {
                showAnimatedSuccess("Message sent successfully! ✨");
                recipientField.setText("");
                messageArea.setText("");
            }
        });
        
        storeButton.addActionListener(e -> {
            if (validateAndSendMessage(recipientField.getText(), messageArea.getText(), true)) {
                showAnimatedSuccess("Message stored securely! 💾");
                recipientField.setText("");
                messageArea.setText("");
            }
        });
        
        discardButton.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(mainFrame, 
                "Are you sure you want to discard this message?", "Confirm Discard", 
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            
            if (result == JOptionPane.YES_OPTION) {
                recipientField.setText("");
                messageArea.setText("");
                showAnimatedInfo("Message discarded. 🗑️");
            }
        });
        
        backButton.addActionListener(e -> cardLayout.show(cardPanel, "MAIN_MENU"));
        
        return panel;
    }

    static JPanel createViewMessagesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 245, 255));
        
        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        displayArea.setBackground(new Color(250, 250, 255));
        displayArea.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 220)), 
            "📋 Message Viewer " + getAnimatedIcon()
        ));
        
        JButton backButton = createSecondaryButton("← Back to Menu");
        backButton.addActionListener(e -> cardLayout.show(cardPanel, "MAIN_MENU"));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 245, 255));
        buttonPanel.add(backButton);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }

    // --------------------- STYLED COMPONENT FACTORIES ---------------------
    
    private static JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 220)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        field.setBackground(Color.WHITE);
        return field;
    }
    
    private static JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 220)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        field.setBackground(Color.WHITE);
        return field;
    }
    
    private static JButton createPrimaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(new Color(70, 130, 255));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(50, 110, 235)),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(50, 110, 235));
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(70, 130, 255));
            }
        });
        
        return button;
    }
    
    private static JButton createSuccessButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(new Color(46, 204, 113));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(39, 174, 96)),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(39, 174, 96));
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(46, 204, 113));
            }
        });
        
        return button;
    }
    
    private static JButton createDangerButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(new Color(231, 76, 60));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(192, 57, 43)),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(192, 57, 43));
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(231, 76, 60));
            }
        });
        
        return button;
    }
    
    private static JButton createSecondaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        button.setBackground(new Color(200, 200, 200));
        button.setForeground(new Color(80, 80, 80));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(180, 180, 180));
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(200, 200, 200));
            }
        });
        
        return button;
    }
    
    private static JButton createMenuButton(String text) {
        JButton button = new JButton("<html><center>" + text.replace(" ", "<br>") + "</center></html>");
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(70, 130, 255));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        
        // Hover effect with shadow
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(245, 248, 255));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(70, 130, 255)),
                    BorderFactory.createEmptyBorder(15, 10, 15, 10)
                ));
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(Color.WHITE);
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 220, 220)),
                    BorderFactory.createEmptyBorder(15, 10, 15, 10)
                ));
            }
        });
        
        return button;
    }

    // --------------------- ANIMATED DIALOG METHODS ---------------------
    
    private static void showAnimatedSuccess(String message) {
        JOptionPane.showMessageDialog(mainFrame, message, "Success ✅", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void showAnimatedInfo(String message) {
        JOptionPane.showMessageDialog(mainFrame, message, "Information ℹ️", JOptionPane.INFORMATION_MESSAGE);
    }

    // --------------------- MESSAGE FUNCTIONS ---------------------

    static boolean validateAndSendMessage(String recipient, String message, boolean storeOnly) {
        // Validate recipient
        recipient = checkRecipient(recipient);
        if (recipient == null) return false;
        
        // Validate message
        if (message == null || message.trim().isEmpty()) {
            showErrorDialog("Please enter a message. 💭");
            return false;
        }
        if (message.length() > 250) {
            showErrorDialog("Message exceeds 250 characters. Current length: " + message.length() + " 📏");
            return false;
        }
        
        // Create message object
        long messageId = 10000000000L + new Random().nextInt(900000000);
        messageCounter++;
        String hash = createHash((int) (messageId % 10000), messageCounter, message);

        JSONObject jsonMessage = new JSONObject();
        jsonMessage.put("MessageID", messageId);
        jsonMessage.put("MessageHash", hash);
        jsonMessage.put("Recipient", recipient);
        jsonMessage.put("Message", message);
        jsonMessage.put("Sender", "Administrator");

        if (storeOnly) {
            sentMessages.add(jsonMessage);
            showInfoDialog("Message stored successfully! 💾");
        } else {
            sentMessages.add(jsonMessage);
            Total_messages++;
            showInfoDialog("Message sent successfully! ✨\n\n" +
                "🆔 Message ID: " + messageId + "\n" +
                "🔑 Message Hash: " + hash + "\n" +
                "📞 Recipient: " + recipient);
        }
        
        return true;
    }

    // --------------------- BUSINESS LOGIC ---------------------

    static boolean login(String username, String password) {
        if ("administrator".equals(username) && "5678".equals(password)) {
            showInfoDialog("Login successful! 🎉");
            return true;
        } else {
            showErrorDialog("Login failed. Please check your credentials. 🔒");
            return false;
        }
    }

    static String createHash(int messageId, int counter, String msg) {
        String[] words = msg.trim().split("\\s+");
        String first = words.length > 0 ? words[0].toUpperCase() : "";
        String last = words.length > 1 ? words[words.length - 1].toUpperCase() : "";
        return String.format("%02d%04d%s%s", messageId % 100, counter, first, last);
    }

    static void showRecentlySentMessages() {
        if (sentMessages.isEmpty()) {
            showInfoDialog("No recent messages found. 📭");
            return;
        }

        StringBuilder sb = new StringBuilder("📨 Recently Sent Messages:\n\n");
        for (Object obj : sentMessages) {
            JSONObject msg = (JSONObject) obj;
            sb.append("📞 To: ").append(msg.get("Recipient"))
              .append("\n💭 Message: ").append(msg.get("Message"))
              .append("\n────────────────────────────\n");
        }
        showScrollableDialog("Recent Messages " + getAnimatedIcon(), sb.toString());
    }

    static void displaySenderAndRecipients() {
        if (sentMessages.isEmpty()) {
            showInfoDialog("No messages available. 📭");
            return;
        }

        StringBuilder sb = new StringBuilder("👥 Senders and Recipients:\n\n");
        for (Object obj : sentMessages) {
            JSONObject msg = (JSONObject) obj;
            sb.append("👤 Sender: ").append(msg.get("Sender"))
              .append(" → 📞 Recipient: ").append(msg.get("Recipient")).append("\n");
        }
        showScrollableDialog("Senders and Recipients " + getAnimatedIcon(), sb.toString());
    }

    static void displayLongestMessage() {
        if (sentMessages.isEmpty()) {
            showInfoDialog("No messages found. 📭");
            return;
        }

        JSONObject longest = null;
        for (Object obj : sentMessages) {
            JSONObject msg = (JSONObject) obj;
            if (longest == null || msg.get("Message").toString().length() > longest.get("Message").toString().length()) {
                longest = msg;
            }
        }

        showInfoDialog("📏 Longest Message:\n\n" +
            "👤 Sender: " + longest.get("Sender") +
            "\n📞 Recipient: " + longest.get("Recipient") +
            "\n💭 Message: " + longest.get("Message") +
            "\n📐 Length: " + longest.get("Message").toString().length() + " characters");
    }

    static void searchRecipient() {
        String input = JOptionPane.showInputDialog(mainFrame, "🔍 Enter recipient number to search:");
        if (input == null || input.isBlank()) return;

        StringBuilder sb = new StringBuilder("📨 Messages for " + input + ":\n\n");
        boolean found = false;

        for (Object obj : sentMessages) {
            JSONObject msg = (JSONObject) obj;
            if (msg.get("Recipient").toString().equals(input)) {
                found = true;
                sb.append("🆔 ID: ").append(msg.get("MessageID"))
                  .append("\n💭 Message: ").append(msg.get("Message"))
                  .append("\n────────────────────────────\n");
            }
        }

        if (found) {
            showScrollableDialog("🔍 Messages for " + input, sb.toString());
        } else {
            showInfoDialog("❌ No messages found for recipient: " + input);
        }
    }

    static void deleteUsingHash() {
        String input = JOptionPane.showInputDialog(mainFrame, "🗑️ Enter message hash to delete:");
        if (input == null || input.isBlank()) return;

        Iterator<Object> iterator = sentMessages.iterator();
        while (iterator.hasNext()) {
            JSONObject msg = (JSONObject) iterator.next();
            if (msg.get("MessageHash").equals(input)) {
                iterator.remove();
                Total_messages--;
                showInfoDialog("✅ Message deleted successfully!");
                return;
            }
        }

        showErrorDialog("❌ Message not found with hash: " + input);
    }

    static void reportWithFullDetails() {
        if (sentMessages.isEmpty()) {
            showInfoDialog("No messages available for report. 📭");
            return;
        }

        // Create an animated loading dialog
        JDialog loadingDialog = new JDialog(mainFrame, "Generating Report 📊", true);
        loadingDialog.setLayout(new BorderLayout());
        loadingDialog.setPreferredSize(new Dimension(300, 120));
        
        JPanel loadingPanel = new JPanel(new BorderLayout());
        loadingPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel loadingLabel = new JLabel("Compiling your message report...", JLabel.CENTER);
        JLabel animatedLabel = new JLabel(getAnimatedIcon(), JLabel.CENTER);
        animatedLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        
        loadingPanel.add(animatedLabel, BorderLayout.NORTH);
        loadingPanel.add(loadingLabel, BorderLayout.CENTER);
        loadingDialog.add(loadingPanel);
        loadingDialog.pack();
        loadingDialog.setLocationRelativeTo(mainFrame);
        
        // Show loading for a short time
        javax.swing.Timer loadingTimer = new javax.swing.Timer(800, e -> {
            loadingDialog.dispose();
            
            // Now show the actual report
            StringBuilder sb = new StringBuilder();
            sb.append("FULL MESSAGE REPORT ").append(getAnimatedIcon()).append("\n");
            sb.append("===================\n\n");
            sb.append("📈 Total Messages: ").append(sentMessages.size()).append("\n\n");
            
            int messageNumber = 1;
            for (Object obj : sentMessages) {
                JSONObject msg = (JSONObject) obj;
                sb.append("📨 Message #").append(messageNumber++).append("\n");
                sb.append("────────────\n");
                sb.append("🆔 Message ID: ").append(msg.get("MessageID")).append("\n");
                sb.append("🔑 Hash: ").append(msg.get("MessageHash")).append("\n");
                sb.append("👤 Sender: ").append(msg.get("Sender")).append("\n");
                sb.append("📞 Recipient: ").append(msg.get("Recipient")).append("\n");
                sb.append("💭 Message: ").append(msg.get("Message")).append("\n");
                sb.append("📏 Length: ").append(msg.get("Message").toString().length()).append(" characters\n");
                sb.append("\n────────────────────────────────────────\n\n");
            }

            showScrollableDialog("📊 Full Message Report - Total: " + sentMessages.size(), sb.toString());
        });
        loadingTimer.setRepeats(false);
        loadingTimer.start();
        
        loadingDialog.setVisible(true);
    }

    static void exitApplication() {
        int result = JOptionPane.showConfirmDialog(mainFrame, 
            "Are you sure you want to exit Vibe Chat? 🚪", "Confirm Exit", 
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (result == JOptionPane.YES_OPTION) {
            saveMessagesToJSON();
            mainFrame.dispose();
            System.exit(0);
        }
    }

    // --------------------- HELPER METHODS ---------------------

    private static String checkRecipient(String recipient) {
        if (recipient == null || !recipient.matches("\\+\\d{9,12}")) {
            showErrorDialog("❌ Invalid number format. Must be: +[country code][9-12 digits]\nExample: +27123456789");
            return null;
        }
        return recipient;
    }

    private static void showInfoDialog(String message) {
        JOptionPane.showMessageDialog(mainFrame, message, "Information ℹ️", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(mainFrame, message, "Error ❌", JOptionPane.ERROR_MESSAGE);
    }

    private static void showScrollableDialog(String title, String content) {
        JTextArea textArea = new JTextArea(content);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        
        JOptionPane.showMessageDialog(mainFrame, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }

    // --------------------- STORAGE ---------------------

    static void saveMessagesToJSON() {
        try (FileWriter file = new FileWriter("storedMessages.json")) {
            file.write(sentMessages.toJSONString());
            file.flush();
        } catch (IOException e) {
            showErrorDialog("Error saving messages: " + e.getMessage());
        }
    }
}