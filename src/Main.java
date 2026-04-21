import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Main {

    // ===== THEME =====
    static Color bg1 = new Color(222,209,198);     // #DED1C6
    static Color bg2 = new Color(167,118,147);     // #A77693
    static Color bg3 = new Color(23,72,113);       // #174871
    static Color bg4 = new Color(15,45,77);        // #0F2D4D

    static Color card = new Color(255,255,255,220);
    static Color accent = new Color(244,236,228);
    static Color textDark = new Color(35,35,35);

    // ===== FONTS =====
    static Font titleFont = new Font("Segoe UI", Font.BOLD, 30);
    static Font subtitleFont = new Font("Segoe UI", Font.BOLD, 18);
    static Font normalFont = new Font("Segoe UI", Font.PLAIN, 15);
    static Font buttonFont = new Font("Segoe UI", Font.BOLD, 16);

    // ===== GRADIENT PANEL =====
    static class GradientPanel extends JPanel {
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            GradientPaint gp = new GradientPaint(
                    0, 0, bg1,
                    getWidth(), getHeight(), bg4
            );
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    // ===== CARD =====
    public static JPanel cardPanel() {
        JPanel p = new JPanel();
        p.setOpaque(true);
        p.setBackground(card);
        p.setBorder(new CompoundBorder(
                new LineBorder(new Color(255,255,255,100),1,true),
                new EmptyBorder(20,20,20,20)
        ));
        return p;
    }

    // ===== PRETTY BUTTON =====
    public static JButton prettyButton(String text) {
        JButton b = new JButton(text);
        b.setFont(buttonFont);
        b.setForeground(Color.WHITE);
        b.setBackground(bg3);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(12,20,12,20));

        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b.setBackground(bg2);
                b.setBounds(b.getX()-2, b.getY()-2, b.getWidth()+4, b.getHeight()+4);
            }

            public void mouseExited(MouseEvent e) {
                b.setBackground(bg3);
                b.setBounds(b.getX()+2, b.getY()+2, b.getWidth()-4, b.getHeight()-4);
            }
        });

        return b;
    }

    public static JLabel heading(String text){
        JLabel l = new JLabel(text);
        l.setFont(subtitleFont);
        l.setForeground(textDark);
        return l;
    }

    public static JTextField field(){
        JTextField f = new JTextField();
        f.setFont(normalFont);
        f.setBorder(new CompoundBorder(
                new LineBorder(bg2,2,true),
                new EmptyBorder(8,10,8,10)
        ));
        return f;
    }

    public static JPasswordField passwordField(){
        JPasswordField f = new JPasswordField();
        f.setFont(normalFont);
        f.setBorder(new CompoundBorder(
                new LineBorder(bg2,2,true),
                new EmptyBorder(8,10,8,10)
        ));
        return f;
    }

    // ===== MAIN =====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showLandingPage);
    }

    // ===== LANDING PAGE =====
    public static void showLandingPage() {

        JFrame frame = new JFrame("BidholiRide");
        frame.setSize(950, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setContentPane(new GradientPanel());
        frame.setLayout(null);

        JLabel logo = new JLabel("BidholiRide");
        logo.setFont(titleFont);
        logo.setForeground(Color.WHITE);
        logo.setBounds(60,40,300,50);
        frame.add(logo);

        JLabel line1 = new JLabel("Rent. Ride. Repeat.");
        line1.setFont(new Font("Segoe UI", Font.BOLD, 40));
        line1.setForeground(Color.WHITE);
        line1.setBounds(60,120,500,50);
        frame.add(line1);

        JLabel line2 = new JLabel("Scooters & bikes around Bidholi in minutes");
        line2.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        line2.setForeground(new Color(240,240,240));
        line2.setBounds(60,175,450,30);
        frame.add(line2);

        JButton login = prettyButton("[ LOGIN ]");
        login.setBounds(70,250,180,55);
        frame.add(login);

        JButton registerUser = prettyButton("{ RENT A VEHICLE }");
        registerUser.setBounds(270,250,220,55);
        frame.add(registerUser);

        JButton registerOwner = prettyButton("< PUT YOUR VEHICLE ON RENT >");
        registerOwner.setBounds(510,250,300,55);
        frame.add(registerOwner);

        JPanel reviewCard = cardPanel();
        reviewCard.setLayout(null);
        reviewCard.setBounds(550,380,320,170);

        JLabel r1 = new JLabel("{ 4.9/5 Student Reviews }");
        r1.setFont(subtitleFont);
        r1.setBounds(20,20,250,25);
        reviewCard.add(r1);

        JTextArea ta = new JTextArea("\"Booked a scooty in 2 mins before class. Super easy and affordable!\"\n\n— Riya, UPES");
        ta.setWrapStyleWord(true);
        ta.setLineWrap(true);
        ta.setEditable(false);
        ta.setOpaque(false);
        ta.setFont(normalFont);
        ta.setBounds(20,55,270,90);
        reviewCard.add(ta);

        frame.add(reviewCard);

        login.addActionListener(e -> openLogin());
        registerUser.addActionListener(e -> openRegister("user"));
        registerOwner.addActionListener(e -> openRegister("owner"));

        frame.setVisible(true);
    }

    // ===== LOGIN =====
    public static void openLogin() {
        JFrame f = new JFrame("Login");
        f.setSize(1200,900);
        f.setLocationRelativeTo(null);
        f.setContentPane(new GradientPanel());
        f.setLayout(null);

        JPanel card = cardPanel();
        card.setLayout(null);
        card.setBounds(180,80,800,620);

        JLabel t = new JLabel("Welcome Back {#}");
        t.setFont(titleFont);
        t.setBounds(180,40,500,50);
        card.add(t);

        JLabel eLabel = heading("Email");
        eLabel.setBounds(40,80,100,25);
        card.add(eLabel);

        JTextField email = field();
        email.setBounds(40,110,280,40);
        card.add(email);

        JLabel pLabel = heading("Password");
        pLabel.setBounds(40,160,100,25);
        card.add(pLabel);

        JPasswordField pass = passwordField();
        pass.setBounds(40,190,280,40);
        card.add(pass);

        JButton login = prettyButton("Enter BidholiRide");
        login.setBounds(250,320,300,55);
        card.add(login);

        f.add(card);

        login.addActionListener(e -> {
            try {
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(
                        "SELECT * FROM users WHERE email=? AND password=?"
                );

                ps.setString(1, email.getText());
                ps.setString(2, new String(pass.getPassword()));

                ResultSet rs = ps.executeQuery();

                if(rs.next()) {
                    f.dispose();
                    if(rs.getString("role").equals("owner")) {
                        ownerDashboard();
                    } else {
                        userDashboard(rs.getInt("user_id"));
                    }
                } else {
                    JOptionPane.showMessageDialog(f, "Wrong email or password");
                }

            } catch(Exception ex){
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        });

        f.setVisible(true);
    }

    // ===== REGISTER =====
    public static void openRegister(String role) {
        JFrame f = new JFrame("Register");
        f.setSize(550,550);
        f.setLocationRelativeTo(null);
        f.setContentPane(new GradientPanel());
        f.setLayout(null);

        JPanel card = cardPanel();
        card.setLayout(null);
        card.setBounds(70,40,390,430);

        JLabel title = new JLabel(role.equals("owner") ? "Become an Owner" : "Create Your Rider Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(20,20,350,35);
        card.add(title);

        JLabel n = heading("Full Name");
        n.setBounds(20,75,100,25);
        card.add(n);

        JTextField name = field();
        name.setBounds(20,100,340,40);
        card.add(name);

        JLabel e = heading("Email");
        e.setBounds(20,150,100,25);
        card.add(e);

        JTextField email = field();
        email.setBounds(20,175,340,40);
        card.add(email);

        JLabel p = heading("Password");
        p.setBounds(20,225,100,25);
        card.add(p);

        JPasswordField pass = passwordField();
        pass.setBounds(20,250,340,40);
        card.add(pass);

        JLabel ph = heading("Phone Number");
        ph.setBounds(20,300,150,25);
        card.add(ph);

        JTextField phone = field();
        phone.setBounds(20,325,340,40);
        card.add(phone);

        JButton submit = prettyButton("Join BidholiRide");
        submit.setBounds(90,380,200,45);
        card.add(submit);

        f.add(card);

        submit.addActionListener(ev -> {
            try {
                Connection conn = DBConnection.getConnection();

                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO users(name,email,password,role,phone) VALUES(?,?,?,?,?)"
                );

                ps.setString(1, name.getText());
                ps.setString(2, email.getText());
                ps.setString(3, new String(pass.getPassword()));
                ps.setString(4, role);
                ps.setString(5, phone.getText());

                ps.executeUpdate();
                JOptionPane.showMessageDialog(f, "Account created successfully");
                f.dispose();

            } catch(Exception ex){
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        });

        f.setVisible(true);
    }

    // ===== USER DASHBOARD =====
    public static void userDashboard(int userId){

        JFrame f = new JFrame("User Dashboard");
        f.setSize(1000,700);
        f.setLocationRelativeTo(null);
        f.setContentPane(new GradientPanel());
        f.setLayout(null);

        JPanel tableCard = cardPanel();
        tableCard.setBounds(40,40,900,260);
        tableCard.setLayout(null);

        JLabel title = new JLabel("Available Vehicles //");
        title.setFont(subtitleFont);
        title.setBounds(20,15,250,30);
        tableCard.add(title);

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Vehicle ID","Vehicle","Price / Hour"},0
        );

        JTable table = new JTable(model);
        table.setFont(normalFont);
        table.setRowHeight(28);
        table.getTableHeader().setFont(buttonFont);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20,60,850,170);
        tableCard.add(scroll);

        try {
            Connection conn = DBConnection.getConnection();
            ResultSet rs = conn.prepareStatement(
                    "SELECT vehicle_id,type,price_per_hour FROM vehicles"
            ).executeQuery();

            while(rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("vehicle_id"),
                        rs.getString("type"),
                        "₹" + rs.getDouble("price_per_hour")
                });
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(f, ex.getMessage());
        }

        f.add(tableCard);

        JPanel bookingCard = cardPanel();
        bookingCard.setBounds(220,330,520,300);
        bookingCard.setLayout(null);

        JLabel bTitle = new JLabel("Book Your Ride >>");
        bTitle.setFont(subtitleFont);
        bTitle.setBounds(20,15,250,30);
        bookingCard.add(bTitle);

        JLabel v = heading("Vehicle ID");
        v.setBounds(20,60,100,25);
        bookingCard.add(v);

        JTextField vid = field();
        vid.setBounds(20,90,180,40);
        bookingCard.add(vid);

        JLabel st = heading("Start Time");
        st.setBounds(260,60,100,25);
        bookingCard.add(st);

        JComboBox<String> start = new JComboBox<>();
        for(int i=0;i<24;i++) start.addItem(i + ":00");
        start.setBounds(260,90,180,40);
        bookingCard.add(start);

        JLabel en = heading("End Time");
        en.setBounds(20,140,100,25);
        bookingCard.add(en);

        JComboBox<String> end = new JComboBox<>();
        for(int i=0;i<24;i++) end.addItem(i + ":00");
        end.setBounds(20,170,180,40);
        bookingCard.add(end);

        JButton book = prettyButton("+ BOOK RIDE +");
        book.setBounds(150, 230, 220, 45);
        bookingCard.add(book);

        f.add(bookingCard);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                vid.setText(table.getValueAt(row,0).toString());
            }
        });

        book.addActionListener(e -> {
            try {
                if(vid.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Please select a vehicle first.");
                    return;
                }
                int vehicleId = Integer.parseInt(vid.getText());
                int s = Integer.parseInt(start.getSelectedItem().toString().split(":")[0]);
                int enTime = Integer.parseInt(end.getSelectedItem().toString().split(":")[0]);

                if (enTime <= s) {
                    JOptionPane.showMessageDialog(f, "End time must be after start time.");
                    return;
                }

                Connection conn = DBConnection.getConnection();

                PreparedStatement pricePS = conn.prepareStatement(
                        "SELECT price_per_hour FROM vehicles WHERE vehicle_id=?"
                );
                pricePS.setInt(1, vehicleId);
                ResultSet rs = pricePS.executeQuery();

                if(rs.next()) {
                    double price = rs.getDouble(1);
                    double total = (enTime - s) * price;

                    // Step 1: DL Verification
                    int dlChoice = JOptionPane.showConfirmDialog(f, 
                            "Upload your Driving License to continue booking.\nClick OK to select file.", 
                            "DL Verification", JOptionPane.OK_CANCEL_OPTION);
                    
                    if (dlChoice != JOptionPane.OK_OPTION) return;

                    JFileChooser fileChooser = new JFileChooser();
                    fileChooser.setDialogTitle("Select Driving License Document");
                    int result = fileChooser.showOpenDialog(f);

                    if (result != JFileChooser.APPROVE_OPTION) {
                        JOptionPane.showMessageDialog(f, "DL Verification required to book.");
                        return;
                    }
                    
                    String fileName = fileChooser.getSelectedFile().getName();
                    JOptionPane.showMessageDialog(f, "Successfully uploaded: " + fileName + "\nDL Verified! ✅");

                    // Step 2: Payment
                    int payChoice = JOptionPane.showConfirmDialog(f, 
                            "Total Amount due: ₹" + total + "\nProceed to payment?", 
                            "Payment Gateway", JOptionPane.YES_NO_OPTION);

                    if (payChoice != JOptionPane.YES_OPTION) {
                        JOptionPane.showMessageDialog(f, "Payment cancelled. Booking failed.");
                        return;
                    }
                    
                    String upi = JOptionPane.showInputDialog(f, "Enter your UPI ID or Card Number:");
                    if (upi == null || upi.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(f, "Payment details required.");
                        return;
                    }

                    PreparedStatement insert = conn.prepareStatement(
                            "INSERT INTO bookings(user_id,vehicle_id,start_time,end_time,total_cost,status) VALUES(?,?,?,?,?, 'Booked')"
                    );

                    insert.setInt(1,userId);
                    insert.setInt(2,vehicleId);
                    insert.setInt(3,s);
                    insert.setInt(4,enTime);
                    insert.setDouble(5,total);
                    insert.executeUpdate();

                    JOptionPane.showMessageDialog(f,
                            "Payment Successful: ₹" + total + "\n\nRide booked successfully 🎉");
                } else {
                     JOptionPane.showMessageDialog(f, "Invalid Vehicle ID.");
                }

            } catch(Exception ex){
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        });

        f.setVisible(true);
    }

    // ===== OWNER DASHBOARD =====
    public static void ownerDashboard(){
        JFrame f = new JFrame("Owner Dashboard");
        f.setSize(800,600);
        f.setLocationRelativeTo(null);
        f.setContentPane(new GradientPanel());
        f.setLayout(null);

        JPanel usersCard = cardPanel();
        usersCard.setBounds(40,40,700,450);
        usersCard.setLayout(new BorderLayout());

        JLabel title = new JLabel("Registered Customers //");
        title.setFont(subtitleFont);
        title.setBorder(new EmptyBorder(10,10,10,10));
        usersCard.add(title, BorderLayout.NORTH);

        JTextArea area = new JTextArea();
        area.setFont(normalFont);
        area.setEditable(false);

        try {
            Connection conn = DBConnection.getConnection();
            ResultSet rs = conn.prepareStatement("SELECT * FROM users").executeQuery();

            StringBuilder data = new StringBuilder();
            while(rs.next()) {
                data.append("[ USER ] ")
                        .append(rs.getString("name"))
                        .append("   |   ")
                        .append(rs.getString("email"))
                        .append("   |   ")
                        .append(rs.getString("role"))
                        .append("\n\n");
            }

            area.setText(data.toString());

        } catch(Exception ex){
            area.setText(ex.getMessage());
        }

        usersCard.add(new JScrollPane(area), BorderLayout.CENTER);
        f.add(usersCard);

        f.setVisible(true);
    }
}
