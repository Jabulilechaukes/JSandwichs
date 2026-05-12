/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jsandwichs;

/**
 *
 * @author 23023467
 */
import javax.swing.*;
import java.awt.event.*;

public class JSandwichs extends JFrame {

    // ===== RADIO BUTTONS =====
    JRadioButton chicken, steak, tuna;
    JRadioButton regular, large, deluxe;

    // ===== LIST =====
    JList<String> breadList;

    // ===== TEXTFIELDS =====
    JTextField txtIngredient;
    JTextField txtBread;
    JTextField txtPrice;
    JTextField txtTotal;

    // ===== TEXT AREA =====
    JTextArea txtMessage;

    // ===== BUTTONS =====
    JButton btnCalculate, btnClear, btnExit;

    public JSandwichs() {

        // ===== FRAME =====
        setTitle("Sandwich Store");
        setSize(750, 550);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== TITLE =====
        JLabel lblTitle = new JLabel("SANDWICH STORE");
        lblTitle.setBounds(250, 20, 300, 30);
        add(lblTitle);

        // =================================================
        // PANEL 1 : MAIN INGREDIENT
        // =================================================

        JPanel panelIngredient = new JPanel();
        panelIngredient.setLayout(null);
        panelIngredient.setBorder(
                BorderFactory.createTitledBorder(
                        "1. Choose Your Main Ingredient"));
        panelIngredient.setBounds(30, 70, 280, 150);

        chicken = new JRadioButton("Chicken");
        chicken.setBounds(20, 30, 100, 25);

        steak = new JRadioButton("Steak");
        steak.setBounds(20, 60, 100, 25);

        tuna = new JRadioButton("Tuna");
        tuna.setBounds(20, 90, 100, 25);

        ButtonGroup ingredientGroup = new ButtonGroup();
        ingredientGroup.add(chicken);
        ingredientGroup.add(steak);
        ingredientGroup.add(tuna);

        panelIngredient.add(chicken);
        panelIngredient.add(steak);
        panelIngredient.add(tuna);

        add(panelIngredient);

        // =================================================
        // PANEL 2 : BREAD TYPE
        // =================================================

        JPanel panelBread = new JPanel();
        panelBread.setLayout(null);
        panelBread.setBorder(
                BorderFactory.createTitledBorder(
                        "2. Choose Your Bread Type"));
        panelBread.setBounds(30, 240, 280, 120);

        String breads[] = {"Rye", "Wheat", "Sourdough"};

        breadList = new JList<>(breads);

        JScrollPane scroll = new JScrollPane(breadList);
        scroll.setBounds(20, 30, 200, 60);

        panelBread.add(scroll);

        add(panelBread);

        // =================================================
        // PANEL 3 : PRICE OPTIONS
        // =================================================

        JPanel panelPrice = new JPanel();
        panelPrice.setLayout(null);
        panelPrice.setBorder(
                BorderFactory.createTitledBorder(
                        "3. Choose Your Price"));
        panelPrice.setBounds(30, 380, 280, 120);

        regular = new JRadioButton("Regular");
        regular.setBounds(20, 25, 100, 25);

        large = new JRadioButton("Large");
        large.setBounds(20, 55, 100, 25);

        deluxe = new JRadioButton("Deluxe");
        deluxe.setBounds(20, 85, 100, 25);

        ButtonGroup priceGroup = new ButtonGroup();
        priceGroup.add(regular);
        priceGroup.add(large);
        priceGroup.add(deluxe);

        panelPrice.add(regular);
        panelPrice.add(large);
        panelPrice.add(deluxe);

        add(panelPrice);

        // =================================================
        // RIGHT PANEL : ORDER SUMMARY
        // =================================================

        JPanel panelOrder = new JPanel();
        panelOrder.setLayout(null);
        panelOrder.setBorder(
                BorderFactory.createTitledBorder("Your Order"));
        panelOrder.setBounds(350, 70, 350, 280);

        JLabel lblIngredient = new JLabel("Main Ingredient:");
        lblIngredient.setBounds(20, 30, 120, 25);

        txtIngredient = new JTextField();
        txtIngredient.setBounds(150, 30, 150, 25);

        JLabel lblBread = new JLabel("Bread Type:");
        lblBread.setBounds(20, 70, 120, 25);

        txtBread = new JTextField();
        txtBread.setBounds(150, 70, 150, 25);

        JLabel lblPrice = new JLabel("Price Option:");
        lblPrice.setBounds(20, 110, 120, 25);

        txtPrice = new JTextField();
        txtPrice.setBounds(150, 110, 150, 25);

        JLabel lblTotal = new JLabel("Total Price:");
        lblTotal.setBounds(20, 150, 120, 25);

        txtTotal = new JTextField();
        txtTotal.setBounds(150, 150, 150, 25);

        txtMessage = new JTextArea();
        txtMessage.setBounds(20, 190, 300, 60);

        panelOrder.add(lblIngredient);
        panelOrder.add(txtIngredient);

        panelOrder.add(lblBread);
        panelOrder.add(txtBread);

        panelOrder.add(lblPrice);
        panelOrder.add(txtPrice);

        panelOrder.add(lblTotal);
        panelOrder.add(txtTotal);

        panelOrder.add(txtMessage);

        add(panelOrder);

        // =================================================
        // BUTTONS
        // =================================================

        btnCalculate = new JButton("Calculate Total");
        btnCalculate.setBounds(180, 470, 150, 30);

        btnClear = new JButton("Clear Order");
        btnClear.setBounds(350, 470, 120, 30);

        btnExit = new JButton("Exit");
        btnExit.setBounds(500, 470, 100, 30);

        add(btnCalculate);
        add(btnClear);
        add(btnExit);

        // =================================================
        // CALCULATE BUTTON EVENT
        // =================================================

        btnCalculate.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String ingredient = "";
                String bread = breadList.getSelectedValue();
                String size = "";
                double total = 0;

                // INGREDIENT
                if (chicken.isSelected())
                    ingredient = "Chicken";

                if (steak.isSelected())
                    ingredient = "Steak";

                if (tuna.isSelected())
                    ingredient = "Tuna";

                // PRICE OPTION
                if (regular.isSelected()) {
                    size = "Regular";
                    total = 6.49;
                }

                if (large.isSelected()) {
                    size = "Large";
                    total = 7.99;
                }

                if (deluxe.isSelected()) {
                    size = "Deluxe";
                    total = 9.49;
                }

                // DISPLAY
                txtIngredient.setText(ingredient);
                txtBread.setText(bread);
                txtPrice.setText(size);
                txtTotal.setText("$" + total);

                txtMessage.setText(
                        "Order completed successfully!");
            }
        });

        // =================================================
        // CLEAR BUTTON
        // =================================================

        btnClear.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                ingredientGroup.clearSelection();
                priceGroup.clearSelection();

                breadList.clearSelection();

                txtIngredient.setText("");
                txtBread.setText("");
                txtPrice.setText("");
                txtTotal.setText("");

                txtMessage.setText("");
            }
        });

        // =================================================
        // EXIT BUTTON
        // =================================================

        btnExit.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                System.exit(0);
            }
        });

        setVisible(true);
    }

    // =================================================
    // MAIN METHOD
    // =================================================

    public static void main(String[] args) {

        new JSandwichs();
    }
}
