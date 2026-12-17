
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.util.ArrayList;

public class SalonApp extends JFrame {

    Color pink = new Color(235, 150, 180);
    Color darkPink = new Color(190, 90, 130);
    Color lightPink = new Color(255, 239, 245);
    Color cream = new Color(255, 250, 247);
    Color purple = new Color(145, 115, 170);
    Color gold = new Color(205, 165, 95);
    Color textColor = new Color(75, 55, 65);

    Font headingFont = new Font("Serif", Font.BOLD, 30);
    Font subHeadingFont = new Font("SansSerif", Font.BOLD, 19);
    Font normalFont = new Font("SansSerif", Font.PLAIN, 14);

    JPanel mainPanel;
    CardLayout cardLayout;

    ArrayList<String[]> customers = new ArrayList<>();
    ArrayList<String[]> appointments = new ArrayList<>();

    String[] services = {
        "Hair Styling",
        "Facial Treatment",
        "Manicure",
        "Makeup",
        "Hair Spa",
        "Bridal Makeup"
    };

    int[] prices = {2500, 3000, 1500, 5000, 3500, 15000};

    public SalonApp() {
        setTitle("VELORA BEAUTY LOUNGE");
        setSize(1200, 750);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(cream);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(cream);

        mainPanel.add(homePage(), "Home");
        mainPanel.add(servicesPage(), "Services");
        mainPanel.add(customersPage(), "Customers");
        mainPanel.add(appointmentsPage(), "Appointments");
        mainPanel.add(reportsPage(), "Reports");

        add(mainPanel);
        cardLayout.show(mainPanel, "Home");
        setVisible(true);
    }

    JPanel createPage() {
        JPanel panel = new JPanel();
        panel.setBackground(cream);
        panel.setLayout(new BorderLayout());
        return panel;
    }

    JLabel heading(String text) {
        JLabel label = new JLabel(text);
        label.setFont(headingFont);
        label.setForeground(darkPink);
        return label;
    }

    JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(darkPink);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 22, 12, 22));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    JPanel topBar() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Color.WHITE);
        top.setBorder(new EmptyBorder(18, 25, 18, 25));

        JLabel logo = new JLabel("VELORA  BEAUTY LOUNGE");
        logo.setFont(new Font("Serif", Font.BOLD, 25));
        logo.setForeground(darkPink);

        JLabel tagline = new JLabel("Elegance • Beauty • Confidence");
        tagline.setFont(new Font("Serif", Font.ITALIC, 15));
        tagline.setForeground(purple);

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.add(logo);
        titles.add(Box.createVerticalStrut(5));
        titles.add(tagline);

        top.add(titles, BorderLayout.WEST);
        return top;
    }

    JPanel sideBar() {
        JPanel side = new JPanel();
        side.setPreferredSize(new Dimension(210, 0));
        side.setBackground(new Color(250, 224, 235));
        side.setLayout(new GridLayout(7, 1, 8, 8));
        side.setBorder(new EmptyBorder(25, 15, 25, 15));

        String[] menu = {
            "HOME",
            "SERVICES",
            "CUSTOMERS",
            "APPOINTMENTS",
            "REPORTS"
        };

        String[] pages = {
            "Home",
            "Services",
            "Customers",
            "Appointments",
            "Reports"
        };

        for (int i = 0; i < menu.length; i++) {
            JButton button = createButton(menu[i]);
            button.setBackground(i == 0 ? darkPink : purple);

            String page = pages[i];
            button.addActionListener(e -> {
                cardLayout.show(mainPanel, page);
            });

            side.add(button);
        }

        JLabel footer = new JLabel(
            "<html><center>Made with elegance<br>VELORA © 2026</center></html>",
            SwingConstants.CENTER
        );
        footer.setForeground(darkPink);
        footer.setFont(new Font("Serif", Font.ITALIC, 13));
        side.add(footer);

        return side;
    }

    JPanel pageLayout(String title) {
        JPanel page = createPage();
        page.add(topBar(), BorderLayout.NORTH);
        page.add(sideBar(), BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(cream);
        content.setBorder(new EmptyBorder(25, 30, 25, 30));

        content.add(heading(title), BorderLayout.NORTH);
        page.add(content, BorderLayout.CENTER);

        return page;
    }

    JLabel loadImage(String url, int width, int height) {
        JLabel label = new JLabel();
        label.setPreferredSize(new Dimension(width, height));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setOpaque(true);
        label.setBackground(lightPink);

        try {
            ImageIcon icon = new ImageIcon(new URL(url));
            Image image = icon.getImage().getScaledInstance(
                width, height, Image.SCALE_SMOOTH
            );
            label.setIcon(new ImageIcon(image));
        } catch (Exception e) {
            label.setText("VELORA BEAUTY");
            label.setForeground(darkPink);
            label.setFont(subHeadingFont);
        }

        return label;
    }

    JPanel homePage() {
        JPanel page = pageLayout("Welcome to Velora");

        JPanel content = new JPanel();
        content.setBackground(cream);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JPanel banner = new JPanel(new BorderLayout(20, 10));
        banner.setBackground(new Color(255, 230, 240));
        banner.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel welcome = new JPanel();
        welcome.setOpaque(false);
        welcome.setLayout(new BoxLayout(welcome, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Discover Your Beauty");
        title.setFont(new Font("Serif", Font.BOLD, 32));
        title.setForeground(darkPink);

        JLabel line1 = new JLabel("Luxury Beauty & Salon Experience");
        line1.setFont(new Font("SansSerif", Font.PLAIN, 17));
        line1.setForeground(textColor);

        JLabel line2 = new JLabel("Feel Beautiful. Feel Confident.");
        line2.setFont(new Font("Serif", Font.ITALIC, 19));
        line2.setForeground(purple);

        JButton bookButton = createButton("BOOK APPOINTMENT");
        bookButton.addActionListener(e ->
            cardLayout.show(mainPanel, "Appointments")
        );

        welcome.add(title);
        welcome.add(Box.createVerticalStrut(15));
        welcome.add(line1);
        welcome.add(Box.createVerticalStrut(8));
        welcome.add(line2);
        welcome.add(Box.createVerticalStrut(20));
        welcome.add(bookButton);

        JLabel bannerImage = loadImage(
            "https://images.unsplash.com/photo-1560066984-138dadb4c035?w=700",
            390, 230
        );

        banner.add(welcome, BorderLayout.CENTER);
        banner.add(bannerImage, BorderLayout.EAST);

        content.add(banner);
        content.add(Box.createVerticalStrut(25));

        JLabel galleryTitle = new JLabel("Our Beauty Gallery");
        galleryTitle.setFont(subHeadingFont);
        galleryTitle.setForeground(darkPink);
        galleryTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(galleryTitle);
        content.add(Box.createVerticalStrut(15));

        JPanel gallery = new JPanel(new GridLayout(1, 3, 15, 15));
        gallery.setBackground(cream);

        String[] images = {
            "https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?w=500",
            "https://images.unsplash.com/photo-1487412947147-5cebf100ffc2?w=500",
            "https://images.unsplash.com/photo-1521590832167-7bcbfaa6381f?w=500"
        };

        String[] captions = {
            "Hair Styling",
            "Makeup",
            "Salon Experience"
        };

        for (int i = 0; i < images.length; i++) {
            JPanel card = new JPanel(new BorderLayout(5, 8));
            card.setBackground(Color.WHITE);
            card.setBorder(new EmptyBorder(10, 10, 10, 10));

            JLabel photo = loadImage(images[i], 220, 145);

            JLabel caption = new JLabel(captions[i], SwingConstants.CENTER);
            caption.setFont(subHeadingFont);
            caption.setForeground(darkPink);

            card.add(photo, BorderLayout.CENTER);
            card.add(caption, BorderLayout.SOUTH);

            gallery.add(card);
        }

        content.add(gallery);
        content.add(Box.createVerticalStrut(25));

        JPanel stats = new JPanel(new GridLayout(1, 3, 15, 15));
        stats.setBackground(cream);

        stats.add(statCard("06+", "Premium Services"));
        stats.add(statCard("100%", "Beauty Care"));
        stats.add(statCard("Luxury", "Salon Experience"));

        content.add(stats);

        page.add(new JScrollPane(content), BorderLayout.CENTER);

        return page;
    }

    JPanel statCard(String number, String description) {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(18, 15, 18, 15));

        JLabel value = new JLabel(number);
        value.setFont(new Font("Serif", Font.BOLD, 27));
        value.setForeground(darkPink);
        value.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel name = new JLabel(description);
        name.setFont(normalFont);
        name.setForeground(textColor);
        name.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(value);
        card.add(Box.createVerticalStrut(7));
        card.add(name);

        return card;
    }

    JPanel servicesPage() {
        JPanel page = pageLayout("Our Premium Services");

        JPanel content = new JPanel(new GridLayout(2, 3, 18, 18));
        content.setBackground(cream);
        content.setBorder(new EmptyBorder(25, 25, 25, 25));

        String[] imageUrls = {
            "https://images.unsplash.com/photo-1560869713-da86a9ec6e9d?w=500",
            "https://images.unsplash.com/photo-1516975080664-ed2fc6a32937?w=500",
            "https://images.unsplash.com/photo-1604654894610-df63bc536371?w=500",
            "https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?w=500",
            "https://images.unsplash.com/photo-1600948836101-f9ffda59d250?w=500",
            "https://images.unsplash.com/photo-1487412947147-5cebf100ffc2?w=500"
        };

        for (int i = 0; i < services.length; i++) {
            JPanel card = new JPanel(new BorderLayout(8, 8));
            card.setBackground(Color.WHITE);
            card.setBorder(new CompoundBorder(
                new LineBorder(new Color(245, 205, 220), 1),
                new EmptyBorder(12, 12, 12, 12)
            ));

            JLabel photo = loadImage(imageUrls[i], 250, 145);

            JLabel name = new JLabel(services[i], SwingConstants.CENTER);
            name.setFont(subHeadingFont);
            name.setForeground(darkPink);

            JLabel price = new JLabel(
                "Rs. " + prices[i],
                SwingConstants.CENTER
            );
            price.setFont(new Font("SansSerif", Font.BOLD, 15));
            price.setForeground(purple);

            JPanel details = new JPanel(new GridLayout(2, 1, 5, 5));
            details.setBackground(Color.WHITE);
            details.add(name);
            details.add(price);

            card.add(photo, BorderLayout.CENTER);
            card.add(details, BorderLayout.SOUTH);

            content.add(card);
        }

        page.add(new JScrollPane(content), BorderLayout.CENTER);
        return page;
    }

    JPanel customersPage() {
        JPanel page = pageLayout("Customer Management");

        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(cream);
        content.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel info = new JLabel("Add and manage your salon customers");
        info.setFont(new Font("SansSerif", Font.PLAIN, 16));
        info.setForeground(textColor);

        String[] columns = {"Customer Name", "Phone Number"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        table.setFont(normalFont);
        table.setRowHeight(30);
        table.getTableHeader().setFont(subHeadingFont);
        table.getTableHeader().setBackground(new Color(250, 224, 235));
        table.setSelectionBackground(new Color(255, 220, 235));

        JPanel form = new JPanel(new GridLayout(1, 3, 12, 12));
        form.setBackground(cream);

        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();

        nameField.setFont(normalFont);
        phoneField.setFont(normalFont);

        nameField.setBorder(BorderFactory.createTitledBorder("Customer Name"));
        phoneField.setBorder(BorderFactory.createTitledBorder("Phone Number"));

        JButton addButton = createButton("ADD CUSTOMER");
        JButton deleteButton = createButton("DELETE SELECTED");

        addButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Please enter customer name and phone number."
                );
                return;
            }

            model.addRow(new Object[]{name, phone});
            customers.add(new String[]{name, phone});

            nameField.setText("");
            phoneField.setText("");

            JOptionPane.showMessageDialog(
                this, "Customer added successfully!"
            );
        });

        deleteButton.addActionListener(e -> {
            int selected = table.getSelectedRow();

            if (selected == -1) {
                JOptionPane.showMessageDialog(
                    this, "Please select a customer first."
                );
                return;
            }

            String customerName = model.getValueAt(selected, 0).toString();

            model.removeRow(selected);

            for (int i = 0; i < customers.size(); i++) {
                if (customers.get(i)[0].equals(customerName)) {
                    customers.remove(i);
                    break;
                }
            }

            JOptionPane.showMessageDialog(
                this, "Customer deleted successfully!"
            );
        });

        form.add(nameField);
        form.add(phoneField);
        form.add(addButton);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(cream);
        bottom.add(deleteButton);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(cream);
        top.add(info, BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);

        content.add(top, BorderLayout.NORTH);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        content.add(bottom, BorderLayout.SOUTH);

        page.add(content, BorderLayout.CENTER);

        return page;
    }

    JPanel appointmentsPage() {
        JPanel page = pageLayout("Appointment Management");

        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(cream);
        content.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel info = new JLabel("Book and manage salon appointments");
        info.setFont(new Font("SansSerif", Font.PLAIN, 16));
        info.setForeground(textColor);

        String[] columns = {
            "Customer", "Service", "Price", "Date", "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setFont(normalFont);
        table.setRowHeight(30);
        table.getTableHeader().setFont(subHeadingFont);
        table.getTableHeader().setBackground(new Color(250, 224, 235));

        JPanel form = new JPanel(new GridLayout(1, 4, 10, 10));
        form.setBackground(cream);

        JTextField customerField = new JTextField();
        JTextField dateField = new JTextField();

        customerField.setBorder(
            BorderFactory.createTitledBorder("Customer Name")
        );

        dateField.setBorder(
            BorderFactory.createTitledBorder("Date (DD-MM-YYYY)")
        );

        String[] serviceOptions = services.clone();
        JComboBox<String> serviceBox = new JComboBox<>(serviceOptions);
        serviceBox.setBorder(
            BorderFactory.createTitledBorder("Select Service")
        );

        JButton bookButton = createButton("BOOK NOW");

        bookButton.addActionListener(e -> {
            String customer = customerField.getText().trim();
            String date = dateField.getText().trim();
            String service = serviceBox.getSelectedItem().toString();

            if (customer.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Please enter customer name and date."
                );
                return;
            }

            int price = 0;

            for (int i = 0; i < services.length; i++) {
                if (services[i].equals(service)) {
                    price = prices[i];
                    break;
                }
            }

            String[] appointment = {
                customer,
                service,
                String.valueOf(price),
                date,
                "Pending"
            };

            appointments.add(appointment);
            model.addRow(appointment);

            customerField.setText("");
            dateField.setText("");

            JOptionPane.showMessageDialog(
                this, "Appointment booked successfully!"
            );
        });

        form.add(customerField);
        form.add(serviceBox);
        form.add(dateField);
        form.add(bookButton);

        JButton completeButton = createButton("MARK COMPLETED");
        JButton cancelButton = createButton("CANCEL APPOINTMENT");

        completeButton.addActionListener(e -> {
            int selected = table.getSelectedRow();

            if (selected == -1) {
                JOptionPane.showMessageDialog(
                    this, "Please select an appointment."
                );
                return;
            }

            model.setValueAt("Completed", selected, 4);
            appointments.get(selected)[4] = "Completed";

            JOptionPane.showMessageDialog(
                this, "Appointment completed!"
            );
        });

        cancelButton.addActionListener(e -> {
            int selected = table.getSelectedRow();

            if (selected == -1) {
                JOptionPane.showMessageDialog(
                    this, "Please select an appointment."
                );
                return;
            }

            model.setValueAt("Cancelled", selected, 4);
            appointments.get(selected)[4] = "Cancelled";

            JOptionPane.showMessageDialog(
                this, "Appointment cancelled!"
            );
        });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setBackground(cream);
        actions.add(completeButton);
        actions.add(cancelButton);

        JPanel top = new JPanel(new BorderLayout(5, 15));
        top.setBackground(cream);
        top.add(info, BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);

        content.add(top, BorderLayout.NORTH);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        content.add(actions, BorderLayout.SOUTH);

        page.add(content, BorderLayout.CENTER);

        return page;
    }

    JPanel reportsPage() {
        JPanel page = pageLayout("Salon Reports");

        JPanel content = new JPanel();
        content.setBackground(cream);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel info = new JLabel("Your Salon Business Overview");
        info.setFont(new Font("Serif", Font.BOLD, 25));
        info.setForeground(darkPink);
        info.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(info);
        content.add(Box.createVerticalStrut(25));

        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));
        cards.setBackground(cream);

        JLabel customerCount = new JLabel();
        JLabel appointmentCount = new JLabel();
        JLabel revenueCount = new JLabel();

        cards.add(reportCard("Total Customers", customerCount));
        cards.add(reportCard("Total Appointments", appointmentCount));
        cards.add(reportCard("Total Revenue", revenueCount));

        JButton refreshButton = createButton("REFRESH REPORTS");
        refreshButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        refreshButton.addActionListener(e -> {
            int totalRevenue = 0;
            int completed = 0;

            for (String[] appointment : appointments) {
                if (appointment[4].equals("Completed")) {
                    totalRevenue += Integer.parseInt(appointment[2]);
                    completed++;
                }
            }

            customerCount.setText(String.valueOf(customers.size()));
            appointmentCount.setText(String.valueOf(appointments.size()));
            revenueCount.setText("Rs. " + totalRevenue);

            JOptionPane.showMessageDialog(
                this, "Reports updated successfully!"
            );
        });

        content.add(cards);
        content.add(Box.createVerticalStrut(25));
        content.add(refreshButton);

        page.add(new JScrollPane(content), BorderLayout.CENTER);

        return page;
    }

    JPanel reportCard(String title, JLabel value) {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(25, 15, 25, 15));

        JLabel heading = new JLabel(title);
        heading.setFont(subHeadingFont);
        heading.setForeground(purple);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        value.setText("0");
        value.setFont(new Font("Serif", Font.BOLD, 25));
        value.setForeground(darkPink);
        value.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(15));
        card.add(value);

        return card;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SalonApp();
        });
    }
}