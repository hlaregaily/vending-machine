package vendingmachine;

import vendingmachine.machine.*;
import vendingmachine.products.*;
import vendingmachine.users.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Locale;

// Run this class instead of the console Main. Both screens share one machine.
public class VendingGUI extends JPanel {
    private final VendingMachine machine = new VendingMachine(5);
    private final Customer customer = new Customer(machine);
    private final Operator operator = new Operator(machine);
    private final ArrayList<Integer> numbers = new ArrayList<>();
    private final String[] names = {"Chips", "Water", "Chicken Sandwich"};
    private int selected;
    private Product item;
    private static final Color NAVY = new Color(24,35,62), MINT = new Color(75,226,185),
        PAPER = new Color(244,246,250), INK = new Color(35,47,75);
    private final JPanel cards = new JPanel(new GridLayout(0,2,12,12));
    private final JLabel choice = label("Choose a product",18,Color.WHITE);
    private final JLabel price = label("",16,Color.WHITE);
    private final JLabel paid = label("",16,Color.WHITE);
    private final JLabel due = label("",20,MINT);
    private final JLabel message = label("",15,INK);
    private final JLabel sales = label("",18,INK);
    private final JLabel notice = label("",14,INK);
    private final JButton[] notes = new JButton[4];
    private final JButton cancel = button("Cancel & refund",Color.WHITE,this::refund);
    private final JButton buy = button("Confirm purchase",MINT,this::purchase);
    private final JComboBox<Integer> slotBox = new JComboBox<>();
    private final JComboBox<String> productBox = new JComboBox<>(names);
    private final JSpinner quantity = new JSpinner(new SpinnerNumberModel(1,1,10,1));
    private final JSpinner number = new JSpinner(new SpinnerNumberModel(6,1,9999,1));
    private final DefaultTableModel rows = new DefaultTableModel(
        new String[]{"Slot","Product","EGP","In stock","Available","Expired","Capacity"},0){
        public boolean isCellEditable(int r,int c){return false;}
    };

    public VendingGUI(){
        super(new BorderLayout(0,15));
        setBackground(PAPER);
        setBorder(BorderFactory.createEmptyBorder(20,24,20,24));
        for(int n=1;n<=5;n++) numbers.add(n);
        for(int n=1;n<=3;n++) operator.restock(n,create(n-1),5);
        JPanel header = panel(new BorderLayout(),PAPER);
        header.add(label("Snack Stop",30,NAVY),BorderLayout.WEST);
        header.add(label("VENDING MACHINE    /    EGP",12,INK),BorderLayout.EAST);
        add(header,BorderLayout.NORTH);
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(font(16));
        tabs.addTab("  Customer  ",shop());
        tabs.addTab("  Operator  ",inventory());
        tabs.addChangeListener(e -> {
            if(item != null) refund();
            refresh();
        });
        add(tabs);
        message.setText("Select a product to see the payment options.");
        refresh();
    }

    private Product create(int i){
        if(i==0) return new Snack(names[i],25);
        if(i==1) return new Drink(names[i],15);
        return new Sandwich(names[i],50);
    }
    private static Font font(int size){return new Font("SansSerif",Font.BOLD,size);}
    private static JLabel label(String s,int size,Color color){
        JLabel l=new JLabel(s); l.setFont(font(size)); l.setForeground(color); return l;
    }
    private static JPanel panel(LayoutManager layout,Color color){
        JPanel p=new JPanel(layout); p.setBackground(color); return p;
    }
    private static JButton button(String text,Color color,Runnable action){
        JButton b=new JButton(text);
        b.setFont(font(14)); b.setBackground(color); b.setForeground(NAVY);
        b.setBorder(BorderFactory.createEmptyBorder(12,14,12,14));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(e->action.run());
        return b;
    }
    private static String money(double value){
        return String.format(Locale.US,"%.2f EGP",value);
    }
    private JPanel page(){
        JPanel p=panel(new BorderLayout(16,14),PAPER);
        p.setBorder(BorderFactory.createEmptyBorder(16,12,12,12)); return p;
    }
    private JPanel shop(){
        JPanel p=page();
        cards.setBackground(PAPER);
        JPanel holder=panel(new BorderLayout(),PAPER);
        holder.add(cards,BorderLayout.NORTH);
        JScrollPane scroll=new JScrollPane(holder);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        p.add(scroll);
        JPanel pay=panel(new GridLayout(9,1,0,7),NAVY);
        pay.setPreferredSize(new Dimension(300,440));
        pay.setBorder(BorderFactory.createEmptyBorder(12,18,12,18));
        pay.add(label("CHECKOUT",13,MINT)); pay.add(choice); pay.add(price);
        pay.add(paid); pay.add(due); pay.add(label("Insert a banknote",14,Color.WHITE));
        JPanel bank=panel(new GridLayout(1,4,5,0),NAVY);
        int[] values={20,50,100,200};
        for(int i=0;i<values.length;i++){
            int value=values[i];
            notes[i]=button(""+value,Color.WHITE,()->{customer.insertMoney(value); updatePayment();});
            notes[i].setBorder(BorderFactory.createEmptyBorder(4,2,4,2));
            bank.add(notes[i]);
        }
        pay.add(bank); pay.add(buy); pay.add(cancel);
        p.add(pay,BorderLayout.EAST); p.add(message,BorderLayout.SOUTH);
        return p;
    }

    // Selecting an item never charges the customer.
    private void select(int n){
        selected=n;
        item=machine.findSlot(n).getNextAvailableProduct();
        message.setText("Insert banknotes, then confirm. Cancel to choose another item.");
        refresh();
    }
    private void updatePayment(){
        double balance=machine.getBalance();
        double left=item==null?0:item.calculatePrice()-balance;
        choice.setText(item==null?"Choose a product":item.getName());
        price.setText(item==null?"Price   —":"Price   "+money(item.calculatePrice()));
        paid.setText("Inserted   "+money(balance));
        due.setText(item==null?"Due   —":(left>0?"Due   ":"Change   ")+money(Math.abs(left)));
        for(JButton note:notes) note.setEnabled(item!=null && left>0);
        buy.setEnabled(item!=null && left<=0);
        cancel.setEnabled(item!=null);
    }
    private void reset(String text){
        item=null; selected=0; message.setText(text); refresh();
    }
    private void refund(){
        double balance=machine.getBalance();
        if(balance>0) customer.refund();
        reset(balance>0?"Refunded "+money(balance)+".":"Selection cancelled.");
    }
    private void purchase(){
        if(item==null || machine.getBalance() <item.calculatePrice()) return;
        // Check again in case an item expired during checkout.
        if(machine.findSlot(selected).getNextAvailableProduct()!=item){
            double balance=machine.getBalance();
            customer.refund();
            reset("Product unavailable. Refunded "+money(balance)+"."); return;
        }
        double change=machine.getBalance()-item.calculatePrice();
        String name=item.getName();
        customer.purchaseProduct(selected);
        reset("Dispensed "+name+"   /   Change returned   "+money(change));
    }

    private JPanel inventory(){
        JPanel p=page();
        JTable table=new JTable(rows);
        table.setRowHeight(34); table.setFont(font(13)); table.getTableHeader().setFont(font(13));
        table.getColumnModel().getColumn(1).setPreferredWidth(165);
        table.setShowVerticalLines(false); table.setGridColor(PAPER);
        p.add(sales,BorderLayout.NORTH); p.add(new JScrollPane(table));
        JPanel controls=panel(new GridLayout(3,1,0,6),PAPER);
        JPanel restock=panel(new FlowLayout(FlowLayout.LEFT,10,2),PAPER);
        restock.add(label("Slot",14,INK)); restock.add(slotBox); restock.add(productBox);
        restock.add(label("Units",14,INK)); restock.add(quantity);
        restock.add(button("Restock",MINT,()->{
            try{
                quantity.commitEdit();
                int n=(Integer)slotBox.getSelectedItem();
                operator.restock(n,create(productBox.getSelectedIndex()),(Integer)quantity.getValue());
                notice.setText("Restocked slot "+n+"."); refresh();
            }catch(java.text.ParseException | IllegalArgumentException ex){notice.setText(ex.getMessage());}
        }));
        JPanel manage=panel(new FlowLayout(FlowLayout.LEFT,10,2),PAPER);
        manage.add(label("Slot number",14,INK)); manage.add(number);
        manage.add(button("Add slot",MINT,()->{
            try{
                number.commitEdit();
                int n=(Integer)number.getValue();
                operator.addNewSlot(n); numbers.add(n);
                number.setValue(Math.min(n+1,9999)); refresh(); slotBox.setSelectedItem(n);
                notice.setText("Added slot "+n+".");
            }catch(java.text.ParseException | IllegalArgumentException ex){notice.setText(ex.getMessage());}
        }));
        manage.add(button("Remove expired products",Color.WHITE,()->{
            int removed=machine.removeAllExpiredProducts();
            notice.setText("Expired units removed   "+removed); refresh();
        }));
        controls.add(restock); controls.add(manage); controls.add(notice);
        p.add(controls,BorderLayout.SOUTH); return p;
    }

    // Rebuild both views from the same inventory after every change.
    private void refresh(){
        cards.removeAll(); rows.setRowCount(0);
        Object old=slotBox.getSelectedItem(); slotBox.removeAllItems();
        Color[] colors={new Color(255,231,183),new Color(201,231,255),new Color(255,213,206)};
        for(int n:numbers){
            ProductSlot slot=machine.findSlot(n);
            Product product=slot.getNextAvailableProduct();
            int count=slot.getAvailableQuantity();
            slotBox.addItem(n);
            String name=product==null?(slot.isEmpty()?"Empty":"Expired"):product.getName();
            String cost=product==null?"Unavailable":money(product.calculatePrice());
            Color tint=product==null?Color.WHITE:colors[product instanceof Snack?0:product instanceof Drink?1:2];
            String title="<html>SLOT "+n+" &nbsp; / &nbsp; "+count+" left<br><br><span style='font-size:14pt'>"+name+"</span><br>"+cost+"</html>";
            JButton card=button(title,tint,()->select(n));
            card.setPreferredSize(new Dimension(220,133));
            card.setHorizontalAlignment(SwingConstants.LEFT);
            card.setEnabled(product!=null && (item==null || n==selected));
            if(n==selected) card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(NAVY,3),BorderFactory.createEmptyBorder(9,11,9,11)));
            cards.add(card);
            rows.addRow(new Object[]{n,slot.isEmpty()?"Empty":slot.getStock().get(0).getName(),
                product==null?"—":product.calculatePrice(),slot.getQuantity(),count,slot.getQuantity()-count,slot.getCapacity()});
        }
        if(old!=null) slotBox.setSelectedItem(old);
        sales.setText("Total sales   "+money(machine.getTotalSales())+"     /     "+numbers.size()+" slots");
        cards.revalidate(); cards.repaint(); updatePayment();
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(()->{
            JFrame frame=new JFrame("Snack Stop");
            VendingGUI ui=new VendingGUI();
            frame.setContentPane(ui);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addWindowListener(new WindowAdapter(){
                public void windowClosing(WindowEvent e){
                    if(ui.machine.getBalance()>0){
                        ui.refund(); JOptionPane.showMessageDialog(frame,ui.message.getText());
                    }
                }
            });
            frame.setMinimumSize(new Dimension(900,620));
            frame.setSize(1020,680); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
