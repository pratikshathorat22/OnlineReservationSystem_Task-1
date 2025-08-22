package com.reservation;


import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;

public class ReservationForm extends JFrame {
    private JTextField txtName, txtSource, txtDestination, txtDate;
    private JButton btnBook, btnView, btnCancelForm;

    public ReservationForm() {
        setTitle("Reservation Form");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(30, 30, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(150, 30, 200, 25);
        add(txtName);

        JLabel lblSource = new JLabel("Source:");
        lblSource.setBounds(30, 70, 100, 25);
        add(lblSource);

        txtSource = new JTextField();
        txtSource.setBounds(150, 70, 200, 25);
        add(txtSource);

        JLabel lblDest = new JLabel("Destination:");
        lblDest.setBounds(30, 110, 100, 25);
        add(lblDest);

        txtDestination = new JTextField();
        txtDestination.setBounds(150, 110, 200, 25);
        add(txtDestination);

        JLabel lblDate = new JLabel("Date (YYYY-MM-DD):");
        lblDate.setBounds(30, 150, 150, 25);
        add(lblDate);

        txtDate = new JTextField();
        txtDate.setBounds(150, 150, 200, 25);
        add(txtDate);

        btnBook = new JButton("Book Ticket");
        btnBook.setBounds(50, 200, 120, 30);
        add(btnBook);

        btnView = new JButton("View Reservations");
        btnView.setBounds(200, 200, 150, 30);
        add(btnView);

        btnCancelForm = new JButton("Cancel Reservation");
        btnCancelForm.setBounds(100, 250, 180, 30);
        add(btnCancelForm);

        btnBook.addActionListener(e -> {
            String name = txtName.getText();
            String source = txtSource.getText();
            String dest = txtDestination.getText();
            String date = txtDate.getText();
            try (Connection con = DBConnection.getConnection()) {
                String query = "INSERT INTO reservations(user_id,name,date_of_journey,source,destination) VALUES(1,?,?,?,?)";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, name);
                pst.setString(2, date);
                pst.setString(3, source);
                pst.setString(4, dest);
                int rows = pst.executeUpdate();
                if (rows > 0) JOptionPane.showMessageDialog(this, "Ticket Booked!");
                else JOptionPane.showMessageDialog(this, "Booking Failed!");
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        btnView.addActionListener(e -> {
            try (Connection con = DBConnection.getConnection()) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM reservations");
                ArrayList<String> list = new ArrayList<>();
                while (rs.next()) {
                    list.add(rs.getInt("id") + " - " + rs.getString("name") + " - " 
                        + rs.getString("source") + " to " + rs.getString("destination") + " on "
                        + rs.getString("date_of_journey"));
                }
                JOptionPane.showMessageDialog(this, String.join("\n", list), "All Reservations", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        btnCancelForm.addActionListener(e -> {
            new CancelForm().setVisible(true);
        });
    }
}
