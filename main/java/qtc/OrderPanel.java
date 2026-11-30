package qtc;

import java.awt.Font;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class OrderPanel extends javax.swing.JPanel {

    // Menu data used for the order. If you change a name or price here,
   
    private final String[] coffees = {"Americano", "Cappuccino", "Cafe Latte", "lemon", "mango", "strawberry"};
    private final int[] prices = {90, 120, 130, 140, 80, 150}; 

    private final Map<Integer, Integer> cart = new LinkedHashMap<>(); // coffee number -> quantity
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"Item", "Qty", "Amount"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final String username;

    public OrderPanel() {
        this(""); 
    }

    public OrderPanel(String username) {
        this.username = username;
        initComponents();
        tblOrder.setModel(model);
        tblOrder.setRowHeight(26);
        tblOrder.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblOrder.getTableHeader().setReorderingAllowed(false);
        tblOrder.getColumnModel().getColumn(0).setPreferredWidth(170);
        tblOrder.getColumnModel().getColumn(1).setPreferredWidth(40);
        tblOrder.getColumnModel().getColumn(2).setPreferredWidth(70);
        txtCash.addActionListener(e -> pay()); // Enter key pays
    }

    private void changeQuantity(int number, int change) {
        int qty = Math.min(99, cart.getOrDefault(number, 0) + change);
        if (qty <= 0) {
            cart.remove(number);
        } else {
            cart.put(number, qty);
        }
        refreshTable(number);
    }

    private void editSelected(int change) {
        int row = tblOrder.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an item in your order first.");
            return;
        }
        changeQuantity((Integer) cart.keySet().toArray()[row], change);
    }

    // Redraws the table and keeps the changed item selected
    private void refreshTable(int selected) {
        model.setRowCount(0);
        for (Map.Entry<Integer, Integer> item : cart.entrySet()) {
            int i = item.getKey();
            model.addRow(new Object[]{coffees[i], item.getValue(), item.getValue() * prices[i]});
            if (i == selected) {
                int row = model.getRowCount() - 1;
                tblOrder.setRowSelectionInterval(row, row);
            }
        }
        lblTotal.setText("TOTAL: PHP " + getTotal());
    }

    private int getTotal() {
        int total = 0;
        for (Map.Entry<Integer, Integer> item : cart.entrySet()) {
            total += item.getValue() * prices[item.getKey()];
        }
        return total;
    }

    private void pay() {
        int total = getTotal();
        if (total == 0) {
            JOptionPane.showMessageDialog(this, "Please add at least one coffee.");
            return;
        }
        int cash;
        try {
            cash = Integer.parseInt(txtCash.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter the cash as a whole number.");
            return;
        }
        if (cash < total) {
            JOptionPane.showMessageDialog(this, "Not enough cash. You need PHP " + (total - cash) + " more.");
            return;
        }

        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        String type = (String) cmbType.getSelectedItem();
        StringBuilder lines = new StringBuilder();
        StringBuilder items = new StringBuilder();
        for (Map.Entry<Integer, Integer> item : cart.entrySet()) {
            int i = item.getKey();
            int qty = item.getValue();
            lines.append(String.format("%-18s x%-2d %6d%n", coffees[i], qty, qty * prices[i]));
            items.append(items.length() > 0 ? "; " : "").append(qty).append("x ").append(coffees[i]);
        }
        try {
            SalesStore.save(date, username, type, items.toString(), total);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Sale was not saved: " + ex.getMessage());
            return;
        }
        
         //resibo ngani 
        JTextArea receipt = new JTextArea("          COFFEE SHOP\n"
                + "Date: " + date + "\n"
                + "Cashier: " + username + "\n"
                + "Order type: " + type + "\n"
                + "------------------------------\n"
                + lines
                + "------------------------------\n"
                + "Total:  PHP " + total + "\n"
                + "Cash:   PHP " + cash + "\n"
                + "Change: PHP " + (cash - total) + "\n\n"
                + "     Thank you! Come again.");
        receipt.setEditable(false);
        receipt.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JOptionPane.showMessageDialog(this, receipt, "Receipt", JOptionPane.PLAIN_MESSAGE);
        clearOrder();
    }

    private void clearOrder() {
        cart.clear();
        txtCash.setText("");
        cmbType.setSelectedIndex(0);
        refreshTable(-1);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlAmericano = new javax.swing.JPanel();
        picAmericano = new javax.swing.JLabel();
        lblAmericano = new javax.swing.JLabel();
        lblInfoAmericano = new javax.swing.JLabel();
        lblPriceAmericano = new javax.swing.JLabel();
        btnAddAmericano = new javax.swing.JButton();
        pnlCappuccino = new javax.swing.JPanel();
        picCappuccino = new javax.swing.JLabel();
        lblCappuccino = new javax.swing.JLabel();
        lblInfoCappuccino = new javax.swing.JLabel();
        lblPriceCappuccino = new javax.swing.JLabel();
        btnAddCappuccino = new javax.swing.JButton();
        pnlLatte = new javax.swing.JPanel();
        picLatte = new javax.swing.JLabel();
        lblLatte = new javax.swing.JLabel();
        lblInfoLatte = new javax.swing.JLabel();
        lblPriceLatte = new javax.swing.JLabel();
        btnAddLatte = new javax.swing.JButton();
        pnlMocha = new javax.swing.JPanel();
        picMocha = new javax.swing.JLabel();
        lblMocha = new javax.swing.JLabel();
        lblInfoMocha = new javax.swing.JLabel();
        lblPriceMocha = new javax.swing.JLabel();
        btnAddMocha = new javax.swing.JButton();
        pnlEspresso = new javax.swing.JPanel();
        picEspresso = new javax.swing.JLabel();
        lblEspresso = new javax.swing.JLabel();
        lblInfoEspresso = new javax.swing.JLabel();
        lblPriceEspresso = new javax.swing.JLabel();
        btnAddEspresso = new javax.swing.JButton();
        pnlMacchiato = new javax.swing.JPanel();
        picMacchiato = new javax.swing.JLabel();
        lblMacchiato = new javax.swing.JLabel();
        lblInfoMacchiato = new javax.swing.JLabel();
        lblPriceMacchiato = new javax.swing.JLabel();
        btnAddMacchiato = new javax.swing.JButton();
        pnlCart = new javax.swing.JPanel();
        lblCurrent = new javax.swing.JLabel();
        scrOrder = new javax.swing.JScrollPane();
        tblOrder = new javax.swing.JTable();
        btnMinus = new javax.swing.JButton();
        btnPlus = new javax.swing.JButton();
        btnRemove = new javax.swing.JButton();
        lblTotal = new javax.swing.JLabel();
        cmbType = new javax.swing.JComboBox<>();
        lblCash = new javax.swing.JLabel();
        txtCash = new javax.swing.JTextField();
        btnPay = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(250, 243, 232));
        setPreferredSize(new java.awt.Dimension(1000, 700));
        setLayout(null);

        pnlAmericano.setBackground(new java.awt.Color(255, 255, 255));
        pnlAmericano.setLayout(null);

        picAmericano.setIcon(new javax.swing.ImageIcon(getClass().getResource("/QTC/images/americano.jpg"))); // NOI18N
        pnlAmericano.add(picAmericano);
        picAmericano.setBounds(20, 0, 190, 170);

        lblAmericano.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblAmericano.setForeground(new java.awt.Color(78, 52, 46));
        lblAmericano.setText("Americano");
        pnlAmericano.add(lblAmericano);
        lblAmericano.setBounds(10, 182, 190, 22);

        lblInfoAmericano.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        lblInfoAmericano.setForeground(new java.awt.Color(110, 110, 110));
        lblInfoAmericano.setText("Espresso with hot water");
        pnlAmericano.add(lblInfoAmericano);
        lblInfoAmericano.setBounds(10, 212, 190, 20);

        lblPriceAmericano.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblPriceAmericano.setForeground(new java.awt.Color(176, 112, 55));
        lblPriceAmericano.setText("PHP 90");
        pnlAmericano.add(lblPriceAmericano);
        lblPriceAmericano.setBounds(10, 244, 190, 22);

        btnAddAmericano.setBackground(new java.awt.Color(176, 112, 55));
        btnAddAmericano.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnAddAmericano.setForeground(new java.awt.Color(255, 255, 255));
        btnAddAmericano.setText("Add to Order");
        btnAddAmericano.setBorderPainted(false);
        btnAddAmericano.setFocusPainted(false);
        btnAddAmericano.setOpaque(true);
        btnAddAmericano.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddAmericanoActionPerformed(evt);
            }
        });
        pnlAmericano.add(btnAddAmericano);
        btnAddAmericano.setBounds(10, 282, 186, 38);

        add(pnlAmericano);
        pnlAmericano.setBounds(12, 12, 206, 332);

        pnlCappuccino.setBackground(new java.awt.Color(255, 255, 255));
        pnlCappuccino.setLayout(null);

        picCappuccino.setIcon(new javax.swing.ImageIcon(getClass().getResource("/QTC/images/capuccino.jpg"))); // NOI18N
        pnlCappuccino.add(picCappuccino);
        picCappuccino.setBounds(20, 0, 206, 170);

        lblCappuccino.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblCappuccino.setForeground(new java.awt.Color(78, 52, 46));
        lblCappuccino.setText("Cappuccino");
        pnlCappuccino.add(lblCappuccino);
        lblCappuccino.setBounds(10, 182, 190, 22);

        lblInfoCappuccino.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        lblInfoCappuccino.setForeground(new java.awt.Color(110, 110, 110));
        lblInfoCappuccino.setText("Espresso, milk and foam");
        pnlCappuccino.add(lblInfoCappuccino);
        lblInfoCappuccino.setBounds(10, 212, 190, 20);

        lblPriceCappuccino.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblPriceCappuccino.setForeground(new java.awt.Color(176, 112, 55));
        lblPriceCappuccino.setText("PHP 120");
        pnlCappuccino.add(lblPriceCappuccino);
        lblPriceCappuccino.setBounds(10, 244, 190, 22);

        btnAddCappuccino.setBackground(new java.awt.Color(176, 112, 55));
        btnAddCappuccino.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnAddCappuccino.setForeground(new java.awt.Color(255, 255, 255));
        btnAddCappuccino.setText("Add to Order");
        btnAddCappuccino.setBorderPainted(false);
        btnAddCappuccino.setFocusPainted(false);
        btnAddCappuccino.setOpaque(true);
        btnAddCappuccino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddCappuccinoActionPerformed(evt);
            }
        });
        pnlCappuccino.add(btnAddCappuccino);
        btnAddCappuccino.setBounds(10, 282, 186, 38);

        add(pnlCappuccino);
        pnlCappuccino.setBounds(228, 12, 206, 332);

        pnlLatte.setBackground(new java.awt.Color(255, 255, 255));
        pnlLatte.setLayout(null);

        picLatte.setIcon(new javax.swing.ImageIcon(getClass().getResource("/QTC/images/Latte (1).jpg"))); // NOI18N
        pnlLatte.add(picLatte);
        picLatte.setBounds(20, 0, 206, 170);

        lblLatte.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblLatte.setForeground(new java.awt.Color(78, 52, 46));
        lblLatte.setText("Cafe Latte");
        pnlLatte.add(lblLatte);
        lblLatte.setBounds(10, 182, 190, 22);

        lblInfoLatte.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        lblInfoLatte.setForeground(new java.awt.Color(110, 110, 110));
        lblInfoLatte.setText("Smooth and milky");
        pnlLatte.add(lblInfoLatte);
        lblInfoLatte.setBounds(10, 212, 190, 20);

        lblPriceLatte.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblPriceLatte.setForeground(new java.awt.Color(176, 112, 55));
        lblPriceLatte.setText("PHP 130");
        pnlLatte.add(lblPriceLatte);
        lblPriceLatte.setBounds(10, 244, 190, 22);

        btnAddLatte.setBackground(new java.awt.Color(176, 112, 55));
        btnAddLatte.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnAddLatte.setForeground(new java.awt.Color(255, 255, 255));
        btnAddLatte.setText("Add to Order");
        btnAddLatte.setBorderPainted(false);
        btnAddLatte.setFocusPainted(false);
        btnAddLatte.setOpaque(true);
        btnAddLatte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddLatteActionPerformed(evt);
            }
        });
        pnlLatte.add(btnAddLatte);
        btnAddLatte.setBounds(10, 282, 186, 38);

        add(pnlLatte);
        pnlLatte.setBounds(444, 12, 206, 332);

        pnlMocha.setBackground(new java.awt.Color(255, 255, 255));
        pnlMocha.setLayout(null);

        picMocha.setIcon(new javax.swing.ImageIcon(getClass().getResource("/QTC/images/lemon.jpg"))); // NOI18N
        pnlMocha.add(picMocha);
        picMocha.setBounds(20, 0, 206, 170);

        lblMocha.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblMocha.setForeground(new java.awt.Color(78, 52, 46));
        lblMocha.setText(" Lemon Fruit Tea");
        pnlMocha.add(lblMocha);
        lblMocha.setBounds(10, 182, 190, 22);

        lblInfoMocha.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        lblInfoMocha.setForeground(new java.awt.Color(110, 110, 110));
        lblInfoMocha.setText("Coffee with chocolate");
        pnlMocha.add(lblInfoMocha);
        lblInfoMocha.setBounds(10, 212, 190, 20);

        lblPriceMocha.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblPriceMocha.setForeground(new java.awt.Color(176, 112, 55));
        lblPriceMocha.setText("PHP 140");
        pnlMocha.add(lblPriceMocha);
        lblPriceMocha.setBounds(10, 244, 190, 22);

        btnAddMocha.setBackground(new java.awt.Color(176, 112, 55));
        btnAddMocha.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnAddMocha.setForeground(new java.awt.Color(255, 255, 255));
        btnAddMocha.setText("Add to Order");
        btnAddMocha.setBorderPainted(false);
        btnAddMocha.setFocusPainted(false);
        btnAddMocha.setOpaque(true);
        btnAddMocha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddMochaActionPerformed(evt);
            }
        });
        pnlMocha.add(btnAddMocha);
        btnAddMocha.setBounds(10, 282, 186, 38);

        add(pnlMocha);
        pnlMocha.setBounds(12, 356, 206, 332);

        pnlEspresso.setBackground(new java.awt.Color(255, 255, 255));
        pnlEspresso.setLayout(null);

        picEspresso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/QTC/images/mango.jpg"))); // NOI18N
        pnlEspresso.add(picEspresso);
        picEspresso.setBounds(20, 0, 206, 170);

        lblEspresso.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblEspresso.setForeground(new java.awt.Color(78, 52, 46));
        lblEspresso.setText("Mango Fruit Tea");
        pnlEspresso.add(lblEspresso);
        lblEspresso.setBounds(10, 182, 190, 22);

        lblInfoEspresso.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        lblInfoEspresso.setForeground(new java.awt.Color(110, 110, 110));
        lblInfoEspresso.setText("Strong and bold");
        pnlEspresso.add(lblInfoEspresso);
        lblInfoEspresso.setBounds(10, 212, 190, 20);

        lblPriceEspresso.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblPriceEspresso.setForeground(new java.awt.Color(176, 112, 55));
        lblPriceEspresso.setText("PHP 80");
        pnlEspresso.add(lblPriceEspresso);
        lblPriceEspresso.setBounds(10, 244, 190, 22);

        btnAddEspresso.setBackground(new java.awt.Color(176, 112, 55));
        btnAddEspresso.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnAddEspresso.setForeground(new java.awt.Color(255, 255, 255));
        btnAddEspresso.setText("Add to Order");
        btnAddEspresso.setBorderPainted(false);
        btnAddEspresso.setFocusPainted(false);
        btnAddEspresso.setOpaque(true);
        btnAddEspresso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddEspressoActionPerformed(evt);
            }
        });
        pnlEspresso.add(btnAddEspresso);
        btnAddEspresso.setBounds(10, 282, 186, 38);

        add(pnlEspresso);
        pnlEspresso.setBounds(228, 356, 206, 332);

        pnlMacchiato.setBackground(new java.awt.Color(255, 255, 255));
        pnlMacchiato.setLayout(null);

        picMacchiato.setIcon(new javax.swing.ImageIcon(getClass().getResource("/QTC/images/berry.jpg"))); // NOI18N
        pnlMacchiato.add(picMacchiato);
        picMacchiato.setBounds(10, 0, 206, 170);

        lblMacchiato.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblMacchiato.setForeground(new java.awt.Color(78, 52, 46));
        lblMacchiato.setText("Strawberry Fruit Tea");
        pnlMacchiato.add(lblMacchiato);
        lblMacchiato.setBounds(10, 182, 190, 22);

        lblInfoMacchiato.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        lblInfoMacchiato.setForeground(new java.awt.Color(110, 110, 110));
        lblInfoMacchiato.setText("Milk, espresso, caramel");
        pnlMacchiato.add(lblInfoMacchiato);
        lblInfoMacchiato.setBounds(10, 212, 190, 20);

        lblPriceMacchiato.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblPriceMacchiato.setForeground(new java.awt.Color(176, 112, 55));
        lblPriceMacchiato.setText("PHP 150");
        pnlMacchiato.add(lblPriceMacchiato);
        lblPriceMacchiato.setBounds(10, 244, 190, 22);

        btnAddMacchiato.setBackground(new java.awt.Color(176, 112, 55));
        btnAddMacchiato.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnAddMacchiato.setForeground(new java.awt.Color(255, 255, 255));
        btnAddMacchiato.setText("Add to Order");
        btnAddMacchiato.setBorderPainted(false);
        btnAddMacchiato.setFocusPainted(false);
        btnAddMacchiato.setOpaque(true);
        btnAddMacchiato.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddMacchiatoActionPerformed(evt);
            }
        });
        pnlMacchiato.add(btnAddMacchiato);
        btnAddMacchiato.setBounds(10, 282, 186, 38);

        add(pnlMacchiato);
        pnlMacchiato.setBounds(444, 356, 206, 332);

        pnlCart.setBackground(new java.awt.Color(255, 255, 255));
        pnlCart.setLayout(null);

        lblCurrent.setFont(new java.awt.Font("SansSerif", 1, 22)); // NOI18N
        lblCurrent.setForeground(new java.awt.Color(78, 52, 46));
        lblCurrent.setText("Current Order");
        pnlCart.add(lblCurrent);
        lblCurrent.setBounds(12, 10, 300, 32);

        scrOrder.setViewportView(tblOrder);

        pnlCart.add(scrOrder);
        scrOrder.setBounds(12, 52, 300, 310);

        btnMinus.setBackground(new java.awt.Color(215, 195, 170));
        btnMinus.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnMinus.setForeground(new java.awt.Color(78, 52, 46));
        btnMinus.setText("- 1");
        btnMinus.setBorderPainted(false);
        btnMinus.setFocusPainted(false);
        btnMinus.setOpaque(true);
        btnMinus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMinusActionPerformed(evt);
            }
        });
        pnlCart.add(btnMinus);
        btnMinus.setBounds(12, 372, 94, 36);

        btnPlus.setBackground(new java.awt.Color(215, 195, 170));
        btnPlus.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnPlus.setForeground(new java.awt.Color(78, 52, 46));
        btnPlus.setText("+ 1");
        btnPlus.setBorderPainted(false);
        btnPlus.setFocusPainted(false);
        btnPlus.setOpaque(true);
        btnPlus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlusActionPerformed(evt);
            }
        });
        pnlCart.add(btnPlus);
        btnPlus.setBounds(115, 372, 94, 36);

        btnRemove.setBackground(new java.awt.Color(215, 195, 170));
        btnRemove.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnRemove.setForeground(new java.awt.Color(78, 52, 46));
        btnRemove.setText("Remove");
        btnRemove.setBorderPainted(false);
        btnRemove.setFocusPainted(false);
        btnRemove.setOpaque(true);
        btnRemove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveActionPerformed(evt);
            }
        });
        pnlCart.add(btnRemove);
        btnRemove.setBounds(218, 372, 94, 36);

        lblTotal.setFont(new java.awt.Font("SansSerif", 1, 22)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(78, 52, 46));
        lblTotal.setText("TOTAL: PHP 0");
        pnlCart.add(lblTotal);
        lblTotal.setBounds(12, 420, 300, 34);

        cmbType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Dine In", "Take Out" }));
        pnlCart.add(cmbType);
        cmbType.setBounds(12, 466, 300, 34);

        lblCash.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblCash.setForeground(new java.awt.Color(78, 52, 46));
        lblCash.setText("Cash (PHP):");
        pnlCart.add(lblCash);
        lblCash.setBounds(12, 508, 300, 22);

        txtCash.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        pnlCart.add(txtCash);
        txtCash.setBounds(12, 534, 300, 34);

        btnPay.setBackground(new java.awt.Color(176, 112, 55));
        btnPay.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnPay.setForeground(new java.awt.Color(255, 255, 255));
        btnPay.setText("Pay Now");
        btnPay.setBorderPainted(false);
        btnPay.setFocusPainted(false);
        btnPay.setOpaque(true);
        btnPay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPayActionPerformed(evt);
            }
        });
        pnlCart.add(btnPay);
        btnPay.setBounds(12, 580, 300, 38);

        btnClear.setBackground(new java.awt.Color(78, 52, 46));
        btnClear.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnClear.setForeground(new java.awt.Color(250, 243, 232));
        btnClear.setText("Cancel Order");
        btnClear.setBorderPainted(false);
        btnClear.setFocusPainted(false);
        btnClear.setOpaque(true);
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });
        pnlCart.add(btnClear);
        btnClear.setBounds(12, 626, 300, 38);

        add(pnlCart);
        pnlCart.setBounds(664, 12, 324, 676);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/QTC/images/Home bf.jpg"))); // NOI18N
        jLabel1.setText("jLabel1");
        add(jLabel1);
        jLabel1.setBounds(-3, 0, 730, 710);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/QTC/images/Home bf.jpg"))); // NOI18N
        jLabel2.setText("jLabel2");
        add(jLabel2);
        jLabel2.setBounds(657, 0, 420, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddAmericanoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddAmericanoActionPerformed
        changeQuantity(0, 1);
    }//GEN-LAST:event_btnAddAmericanoActionPerformed

    private void btnAddCappuccinoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddCappuccinoActionPerformed
        changeQuantity(1, 1);
    }//GEN-LAST:event_btnAddCappuccinoActionPerformed

    private void btnAddLatteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddLatteActionPerformed
        changeQuantity(2, 1);
    }//GEN-LAST:event_btnAddLatteActionPerformed

    private void btnAddMochaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddMochaActionPerformed
        changeQuantity(3, 1);
    }//GEN-LAST:event_btnAddMochaActionPerformed

    private void btnAddEspressoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddEspressoActionPerformed
        changeQuantity(4, 1);
    }//GEN-LAST:event_btnAddEspressoActionPerformed

    private void btnAddMacchiatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddMacchiatoActionPerformed
        changeQuantity(5, 1);
    }//GEN-LAST:event_btnAddMacchiatoActionPerformed

    private void btnMinusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMinusActionPerformed
        editSelected(-1);
    }//GEN-LAST:event_btnMinusActionPerformed

    private void btnPlusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlusActionPerformed
        editSelected(1);
    }//GEN-LAST:event_btnPlusActionPerformed

    private void btnRemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveActionPerformed
        editSelected(-1000);
    }//GEN-LAST:event_btnRemoveActionPerformed

    private void btnPayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPayActionPerformed
        pay();
    }//GEN-LAST:event_btnPayActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clearOrder();
    }//GEN-LAST:event_btnClearActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddAmericano;
    private javax.swing.JButton btnAddCappuccino;
    private javax.swing.JButton btnAddEspresso;
    private javax.swing.JButton btnAddLatte;
    private javax.swing.JButton btnAddMacchiato;
    private javax.swing.JButton btnAddMocha;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnMinus;
    private javax.swing.JButton btnPay;
    private javax.swing.JButton btnPlus;
    private javax.swing.JButton btnRemove;
    private javax.swing.JComboBox<String> cmbType;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lblAmericano;
    private javax.swing.JLabel lblCappuccino;
    private javax.swing.JLabel lblCash;
    private javax.swing.JLabel lblCurrent;
    private javax.swing.JLabel lblEspresso;
    private javax.swing.JLabel lblInfoAmericano;
    private javax.swing.JLabel lblInfoCappuccino;
    private javax.swing.JLabel lblInfoEspresso;
    private javax.swing.JLabel lblInfoLatte;
    private javax.swing.JLabel lblInfoMacchiato;
    private javax.swing.JLabel lblInfoMocha;
    private javax.swing.JLabel lblLatte;
    private javax.swing.JLabel lblMacchiato;
    private javax.swing.JLabel lblMocha;
    private javax.swing.JLabel lblPriceAmericano;
    private javax.swing.JLabel lblPriceCappuccino;
    private javax.swing.JLabel lblPriceEspresso;
    private javax.swing.JLabel lblPriceLatte;
    private javax.swing.JLabel lblPriceMacchiato;
    private javax.swing.JLabel lblPriceMocha;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel picAmericano;
    private javax.swing.JLabel picCappuccino;
    private javax.swing.JLabel picEspresso;
    private javax.swing.JLabel picLatte;
    private javax.swing.JLabel picMacchiato;
    private javax.swing.JLabel picMocha;
    private javax.swing.JPanel pnlAmericano;
    private javax.swing.JPanel pnlCappuccino;
    private javax.swing.JPanel pnlCart;
    private javax.swing.JPanel pnlEspresso;
    private javax.swing.JPanel pnlLatte;
    private javax.swing.JPanel pnlMacchiato;
    private javax.swing.JPanel pnlMocha;
    private javax.swing.JScrollPane scrOrder;
    private javax.swing.JTable tblOrder;
    private javax.swing.JTextField txtCash;
    // End of variables declaration//GEN-END:variables
}
