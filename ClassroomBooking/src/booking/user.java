package booking;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.tree.*;

public class user extends JFrame {

    
    user() {

        setTitle("Do Book Here");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel(" Classroom & Lab Booking Portal ", JLabel.CENTER);
        heading.setFont(new Font("Verdana", Font.BOLD, 22));
        heading.setOpaque(true);
        heading.setBackground(new Color(50, 150, 250));
        heading.setForeground(Color.WHITE);
        add(heading, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(new Color(245, 245, 245));

        JLabel lb1 = new JLabel("👤 Username:");
        JTextField txt1 = new JTextField(20);
        lb1.setAlignmentX(Component.CENTER_ALIGNMENT);
        txt1.setMaximumSize(new Dimension(250, 30));

        JLabel lb2 = new JLabel("🆔 Roll No:");
        JTextField txt2 = new JTextField(20);
        lb2.setAlignmentX(Component.CENTER_ALIGNMENT);
        txt2.setMaximumSize(new Dimension(250, 30));

        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        centerPanel.add(lb1);
        centerPanel.add(txt1);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(lb2);
        centerPanel.add(txt2);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));

      
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Booking Options");
        DefaultMutableTreeNode classrooms = new DefaultMutableTreeNode(" Classrooms");

        DefaultMutableTreeNode groundFloor = new DefaultMutableTreeNode("Ground Floor");
        groundFloor.add(new DefaultMutableTreeNode("Room 01"));
        groundFloor.add(new DefaultMutableTreeNode("Room 02"));
        groundFloor.add(new DefaultMutableTreeNode("Room 03"));

        DefaultMutableTreeNode firstFloor = new DefaultMutableTreeNode("1st Floor");
        firstFloor.add(new DefaultMutableTreeNode("Room 101"));
        firstFloor.add(new DefaultMutableTreeNode("Room 102"));
        firstFloor.add(new DefaultMutableTreeNode("Room 103"));

        DefaultMutableTreeNode secondFloor = new DefaultMutableTreeNode("2nd Floor");
        secondFloor.add(new DefaultMutableTreeNode("Room 201"));
        secondFloor.add(new DefaultMutableTreeNode("Room 202"));
        secondFloor.add(new DefaultMutableTreeNode("Room 203"));

        classrooms.add(groundFloor);
        classrooms.add(firstFloor);
        classrooms.add(secondFloor);

        DefaultMutableTreeNode labs = new DefaultMutableTreeNode(" Labs");
        labs.add(new DefaultMutableTreeNode("Computer Lab - 1st Floor"));
        labs.add(new DefaultMutableTreeNode("Electronics Lab - 2nd Floor"));
        labs.add(new DefaultMutableTreeNode("Mechanical Lab - 3rd Floor"));

        root.add(classrooms);
        root.add(labs);

        JTree tree = new JTree(root);
        tree.setBackground(new Color(220, 250, 220));
        tree.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane treeScroll = new JScrollPane(tree);
        treeScroll.setPreferredSize(new Dimension(300, 200));
        treeScroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(treeScroll);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JButton bookNow = new JButton(" Book Now ");
        bookNow.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        bookNow.setBackground(new Color(255, 140, 0));
        bookNow.setForeground(Color.WHITE);
        bookNow.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(bookNow);

        add(centerPanel, BorderLayout.CENTER);

        
        bookNow.addActionListener(e -> {
            String username = txt1.getText().trim();
            String rollno = txt2.getText().trim();
            Object selected = tree.getLastSelectedPathComponent();

            if (username.isEmpty() || rollno.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter Username and Roll No!",
                        "Missing Info",
                        JOptionPane.WARNING_MESSAGE);
            } else if (selected == null) {
                JOptionPane.showMessageDialog(this,
                        "Please select a Classroom or Lab from the options!",
                        "No Selection",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                String roomType = selected.toString().contains("Lab") ? "Lab" : "Classroom";
                String roomName = selected.toString();

                try (Connection conn = DBConnection.getConnection()) {
                    String table = roomType.equals("Lab") ? "labs" : "classrooms";
                    String insertBooking = "INSERT INTO bookings(username, rollno, room_type, room_name) VALUES (?, ?, ?, ?)";                    try (PreparedStatement pst = conn.prepareStatement(insertBooking)) {
                        pst.setString(1, username);
                        pst.setString(2, rollno);
                        pst.setString(3, roomType);
                        pst.setString(4, roomName);
                        pst.executeUpdate();
                    }
                    JOptionPane.showMessageDialog(this,
                            "Booking Confirmed 🎉\n" +
                                    "User: " + username +
                                    " (Roll No: " + rollno + ")\n" +
                                    "Choice: " + roomName,
                            "Booking Successful",
                            JOptionPane.INFORMATION_MESSAGE);
                }catch (SQLException ex) {
                        ex.printStackTrace();
                    JOptionPane.showMessageDialog(this,
                            "Booking Error! \n" + ex.getMessage(),
                             "Database Error",
                             JOptionPane.ERROR_MESSAGE);
}

            }
        });

        setVisible(true);
    }

    public static void main(String args[]) {
        new user();
    }
}
