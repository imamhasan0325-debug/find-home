package roomfinder;
import java.util.List;

import javax.swing.*;
import java.awt.*;



public class RoomFinderApp extends JFrame {
    private RoomDatabase db = new RoomDatabase();
    private JComboBox<String> areaBox;
    private JTextArea resultArea;
    private JTextField areaField, exactAddressField, ownerField, phoneField, rentField, roomCountField;
    private JButton searchBtn, addBtn;

    public RoomFinderApp(){
        initUI();
    }

    private void initUI(){
        setTitle("🏠 Bangladesh Room Finder");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000,700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(20,20));

        JLabel title = new JLabel("🏠 Find Your Room in Bangladesh", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setOpaque(true);
        title.setBackground(new Color(52,152,219));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));
        add(title, BorderLayout.NORTH);

        // CENTER PANEL (Search + Results)
        JPanel center = new JPanel(new BorderLayout(20,20));
        center.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,15,15));
        searchPanel.setBorder(BorderFactory.createTitledBorder("🔍 Search Homes by Area"));

        areaBox = new JComboBox<>(db.getAllAreas().toArray(new String[0]));
        areaBox.setEditable(true);
        areaBox.setPreferredSize(new Dimension(250,30));
        searchBtn = new JButton("Search");

        searchPanel.add(new JLabel("Select Area:"));
        searchPanel.add(areaBox);
        searchPanel.add(searchBtn);

        resultArea = new JTextArea();
        resultArea.setFont(new Font("Consolas",Font.PLAIN,16));
        resultArea.setEditable(false);
        resultArea.setBorder(BorderFactory.createTitledBorder("🏘️ Available Homes"));
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setPreferredSize(new Dimension(900,400));

        center.add(searchPanel, BorderLayout.NORTH);
        center.add(scrollPane, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        // ADD ROOM PANEL
        JPanel addPanel = new JPanel(new GridLayout(7,2,10,10));
        addPanel.setBorder(BorderFactory.createTitledBorder("➕ Add New Home"));

        areaField = new JTextField();
        exactAddressField = new JTextField();
        ownerField = new JTextField();
        phoneField = new JTextField();
        rentField = new JTextField();
        roomCountField = new JTextField();

        addPanel.add(new JLabel("Area:")); addPanel.add(areaField);
        addPanel.add(new JLabel("Exact Address:")); addPanel.add(exactAddressField);
        addPanel.add(new JLabel("Owner Name:")); addPanel.add(ownerField);
        addPanel.add(new JLabel("Phone Number:")); addPanel.add(phoneField);
        addPanel.add(new JLabel("Rent (BDT):")); addPanel.add(rentField);
        addPanel.add(new JLabel("Room Count:")); addPanel.add(roomCountField);

        addBtn = new JButton("Add Home");
        addPanel.add(new JLabel("")); addPanel.add(addBtn);

        add(addPanel, BorderLayout.SOUTH);

        // BUTTON ACTIONS
        searchBtn.addActionListener(e -> searchRooms());
        addBtn.addActionListener(e -> addRoom());

        setVisible(true);
    }

    private void addRoom(){
        try{
            String area = areaField.getText().trim();
            String address = exactAddressField.getText().trim();
            String owner = ownerField.getText().trim();
            String phone = phoneField.getText().trim();
            double rent = Double.parseDouble(rentField.getText().trim());
            int count = Integer.parseInt(roomCountField.getText().trim());

            db.addRoom(new Room(area,address,owner,phone,rent,count));
            areaBox.addItem(area);

            JOptionPane.showMessageDialog(this,"✅ Room added successfully!");

            // Clear fields
            areaField.setText(""); exactAddressField.setText(""); ownerField.setText("");
            phoneField.setText(""); rentField.setText(""); roomCountField.setText("");
        }catch(Exception e){
            JOptionPane.showMessageDialog(this,"⚠️ Please enter valid data!");
        }
    }

    private void searchRooms(){
        String area = areaBox.getSelectedItem().toString().trim();
        List<Room> results = db.searchByArea(area);
        resultArea.setText("");
        if(results.isEmpty()){
            resultArea.append("❌ No rooms found in " + area + "\n");
            return;
        }
        for(Room r: results){
            resultArea.append("🏘️ Area: "+r.getArea()+"\n");
            resultArea.append("📍 Address: "+r.getExactAddress()+"\n");
            resultArea.append("👤 Owner: "+r.getOwnerName()+"\n");
            resultArea.append("📞 Phone: "+r.getPhoneNumber()+"\n");
            resultArea.append("💰 Rent: "+r.getRent()+" BDT\n");
            resultArea.append("🛏️ Rooms: "+r.getRoomCount()+"\n");
            resultArea.append("──────────────────────────────\n");
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new RoomFinderApp());
    }
}





