package com.reservation;


import javax.swing.*;
import java.sql.*;

public class CancelForm extends JFrame {
    private JTextField txtReservationId;
    private JButton btnCancel;

    public CancelForm() {
        setTitle("Cancel Reservation");
        setSize(350, 150);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblId = new JLabel("Enter Reservation ID:");
        lblId.setBounds(20, 20, 150, 25);
        add(lblId);

        txtReservationId = new JTextField();
        txtReservationId.setBounds(170, 20, 150, 25);
        add(txtReservationId);

        btnCancel = new JButton("Cancel Reservation");
        btnCancel.setBounds(80, 60, 180, 30);
        add(btnCancel);

        btnCancel.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtReservationId.getText());
                try (Connection con = DBConnection.getConnection()) {
                    String query = "DELETE FROM reservations WHERE id=?";
                    PreparedStatement pst = con.prepareStatement(query);
                    pst.setInt(1, id);
                    int rows = pst.executeUpdate();
                    if (rows > 0) JOptionPane.showMessageDialog(this, "Reservation Cancelled!");
                    else JOptionPane.showMessageDialog(this, "Reservation ID Not Found!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }
}
