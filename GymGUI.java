/**
 * Write a description of class RegularMember here.
 *
 * @author (akisha bhujel)
 * Id: np05cp4a240184@iic.edu.np
 */
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.Color;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

public class GymGUI {
    private JFrame frame;
    private JLabel idlabel,planlabel,genderlabel, location, emaillabel, namelabel, contactlabel, mslabel, doblabel, rslabel, paidlabel,locationlabel,
    idlabel2,planlabel2,genderlabel2, location2, emaillabel2, namelabel2, contactlabel2, mslabel2, doblabel2, rslabel2, paidlabel2,locationlabel2,idlabel3,idlabel4,
    idlabel5,idlabel6,idlabel7,idlabel8,paidlabel8;

    private JTextField idfield, locationfield, emailfield, namefield, contactfield, rsfield,paidfield,
    idfield2, locationfield2, emailfield2, namefield2, contactfield2, rsfield2,paidfield2,idfield3,idfield4,
    idfield5,idfield6,idfield7,idfield8, paidfield8;

    private JComboBox msYearCombo,msMonthCombo, msDayCombo, dobYearCombo, dobMonthCombo,
    dobDayCombo,planbox, msYearCombo2,msMonthCombo2, msDayCombo2, dobYearCombo2, dobMonthCombo2, dobDayCombo2,planbox2,
    upgradeplanbox;

    private JRadioButton malebtn, femalebtn, malebtn2, femalebtn2;

    private JButton addRegular, displayregular,clearregular, addPremium, displaypremium,clearpremium,activestatus,deactive,attendance,revertregular,revertpremium,
    discount,upgrade,paidamount, SaveToFile, ReadToFile;
    

    private ArrayList<GymMember> members=new ArrayList<>();
    public static void main(String[] args){
        new GymGUI();
    }

    public GymGUI(){
        //create JFrame for coursework
        frame = new JFrame("gym management system");

        //JFrame settings 
        frame.setSize(700,750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLayout(null);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLocationRelativeTo(null);

        //create JPanel panel1 in JFrame
        JPanel panel1 = new JPanel();
        panel1.setBounds(70,70,450,580);
        panel1.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new
        Color(0x006400),4),"Regular Member"));
        panel1.setLayout(null);
        panel1.setBackground(new Color(0xBFD3C1));

        //create JPanel panel2 in JFrame
        JPanel panel2 = new JPanel();
        panel2.setBounds(570, 70, 450, 580);
        panel2.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new
        Color(0x006400),4),"Premium Member"));
        panel2.setLayout(null);
        panel2.setBackground(new Color(0xBFD3C1));

        
        //create JPanel panel3 in JFrame
        JPanel panel3 = new JPanel();
        panel3.setBounds(80,670,300,200);
        panel3.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new
        Color(0x006400),4),"Membership"));
        panel3.setLayout(null);
        panel3.setBackground(new Color(0xBFD3C1));

        JPanel panel4 = new JPanel();
        panel4.setBounds(395,670,300,200);
        panel4.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new
        Color(0x006400),4),"Attendance"));
        panel4.setLayout(null);
        panel4.setBackground(new Color(0xBFD3C1));

        
        JPanel panel5 = new JPanel();
        panel5.setBounds(720,670,300,200);
        panel5.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new
        Color(0x006400),4),"Revert Membership"));
        panel5.setLayout(null);
        panel5.setBackground(new Color(0xBFD3C1));
        
        JPanel panel6 = new JPanel();
        panel6.setBounds(1070,70,300,200);
        panel6.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new
        Color(0x006400),4),"Discount"));
        panel6.setLayout(null);
        panel6.setBackground(new Color(0xBFD3C1));
        
        JPanel panel7 = new JPanel();
        panel7.setBounds(1070,300,300,200);
        panel7.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new
        Color(0x006400),4),"Upgrade plan"));
        panel7.setLayout(null);
        panel7.setBackground(new Color(0xBFD3C1));

        JPanel panel8 = new JPanel();
        panel8.setBounds(1070,530,300,200);
        panel8.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new
        Color(0x006400),4),"pay amount"));
        panel8.setLayout(null);
        panel8.setBackground(new Color(0xBFD3C1));
        
        JPanel panel9 = new JPanel();
        panel9.setBounds(1070,760,300,100);
        panel9.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new
        Color(0x006400),4),"save file"));
        panel9.setLayout(null);
        panel9.setBackground(new Color(0xBFD3C1));
        
        //add JPanel in JFrame
        frame.add(panel1);
        frame.add(panel2);
        frame.add(panel3);
        frame.add(panel4);
        frame.add(panel5);
        frame.add(panel6);
        frame.add(panel7);
        frame.add(panel8);
        frame.add(panel9);

        // Common arrays for date combo boxes
        String[] years = new String[126]; // 1900-2025
        for (int i = 0; i < 126; i++) {
            years[i] = String.valueOf(1900 + i);
        }
        String[] months = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
        String[] days = new String[31];
        for (int i = 0; i < 31; i++) {
            days[i] = String.format("%02d", i + 1);
        }

        //create label for name
        namelabel = new JLabel ("Name");
        namelabel.setBounds (20,60,80,25);
        //create textfield for name
         namefield = new JTextField (50);
        namefield.setBounds (170,60,250,25);

        //create label of id
        idlabel = new JLabel ("ID");
        idlabel.setBounds (20,100,80,25);
        //create textfield of id
        idfield = new JTextField (50);
        idfield.setBounds (170,100,250,25);

        //create label of gender
        genderlabel = new JLabel ("Gender");
        genderlabel.setBounds(20, 140, 80, 25);

        //create button for male
        malebtn = new JRadioButton ("M");
        malebtn.setBounds (170, 140, 80, 25);
        //create button for female
        femalebtn = new JRadioButton ("F");
        femalebtn.setBounds (250, 140, 80, 25);

        //create label for location
        locationlabel = new JLabel("Location");
        locationlabel.setBounds(20,180,80,25);
        //create combobox of location
        locationfield = new JTextField (50);
        locationfield.setBounds (170, 180, 250, 25);

        //create label for email
        emaillabel = new JLabel ("Email");
        emaillabel.setBounds (20,220,80,25);
        //create textfield of email
        emailfield = new JTextField (50);
        emailfield.setBounds (170, 220, 250, 25);

        //create label for contact
        contactlabel = new JLabel ("Contact");
        contactlabel.setBounds (20,260,80,25);
        //create textfield for phone
        contactfield = new JTextField (50);
        contactfield.setBounds (170,260,250,25);

        doblabel = new JLabel("Date of Birth");
        doblabel.setBounds(20, 300, 80, 25);
        dobYearCombo = new JComboBox<>(years);
        dobYearCombo.setBounds(170, 300, 90, 25);
        dobMonthCombo = new JComboBox<>(months);
        dobMonthCombo.setBounds(250, 300, 90, 25);
        dobDayCombo = new JComboBox<>(days);
        dobDayCombo.setBounds(330, 300, 90, 25);

        //create label for membership
        mslabel = new JLabel ("Membershipday");
        mslabel.setBounds (20,340,100,25);
        msYearCombo = new JComboBox<>(years);
        msYearCombo.setBounds(170, 340, 90, 25);
        msYearCombo.setSelectedItem("2025"); // Default to current year
        msMonthCombo = new JComboBox<>(months);
        msMonthCombo.setBounds(250, 340, 90, 25);
        msDayCombo = new JComboBox<>(days);
        msDayCombo.setBounds(330, 340, 90, 25);

        //create label for referalsource
        rslabel = new JLabel ("Referal source");
        rslabel.setBounds (20,380,100,25);
        //create textfield for referalsource
        rsfield = new JTextField (50);
        rsfield.setBounds (170,380,250,25);

        //create label for paid amount
        paidlabel = new JLabel("Paid Amount");
        paidlabel.setBounds(20, 420, 100, 25);
        //create textfield for paid amount
        paidfield = new JTextField(50);
        paidfield.setBounds(170, 420, 250, 25);

        //create label for plan
        planlabel = new JLabel("plan");
        planlabel.setBounds(20,460,80,25);
        //create combobox of plan
        planbox = new JComboBox();
        planbox.addItem("basic");
        planbox.addItem("standard");
        planbox.addItem("deluxe");
        planbox.setBounds (170, 460, 250, 25);

        //create button for submit
        addRegular = new JButton("Add");
        addRegular.setBounds(30,500, 100, 40);
       
        //create button for display
        displayregular = new JButton("Display");
        displayregular.setBounds(170,500,100,40);
        //create button for clear
        clearregular = new JButton("Clear");
        clearregular.setBounds(310,500,100,40);

        //add component to panel1
        panel1.add(planlabel);
        panel1.add(planbox);
        panel1.add(idlabel);
        panel1.add(idfield);
        panel1.add(genderlabel);
        panel1.add(malebtn);
        panel1.add(femalebtn);
        panel1.add(locationlabel);
        panel1.add(locationfield);
        panel1.add(emaillabel);
        panel1.add(emailfield);
        panel1.add(namelabel);
        panel1.add(namefield);
        panel1.add(contactlabel);
        panel1.add(contactfield);
        panel1.add(mslabel);
        panel1.add(msYearCombo);
        panel1.add(msMonthCombo);
        panel1.add(msDayCombo);
        panel1.add(doblabel);
        panel1.add(dobYearCombo);
        panel1.add(dobMonthCombo);
        panel1.add(dobDayCombo);
        panel1.add(rslabel);
        panel1.add(rsfield);
        panel1.add(addRegular);
        panel1.add(displayregular);
        panel1.add(clearregular);
        panel1.add(paidlabel);
        panel1.add(paidfield);

        //create label for name
        namelabel2 = new JLabel ("Name");
        namelabel2.setBounds (20,60,80,25);
        //create textfield for name
        namefield2 = new JTextField (50);
        namefield2.setBounds (170,60,250,25);

        //create label of id
        idlabel2 = new JLabel ("ID");
        idlabel2.setBounds (20,100,80,25);
        //create textfield of id
        idfield2 = new JTextField (50);
        idfield2.setBounds (170,100,250,25);

        //create label of gender
        genderlabel2 = new JLabel ("Gender");
        genderlabel2.setBounds(20, 140, 80, 25);

        //create button for male
        malebtn2 = new JRadioButton ("M");
        malebtn2.setBounds (170, 140, 80, 25);
        //create button for female
        femalebtn2 = new JRadioButton ("F");
        femalebtn2.setBounds (250, 140, 80, 25);

        //gender combobox
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(malebtn);
        genderGroup.add(femalebtn);
        genderGroup.add(malebtn2);
        genderGroup.add(femalebtn2);

        //create label for location
        locationlabel2 = new JLabel("Location");
        locationlabel2.setBounds(20,180,80,25);
        //create combobox of location
        locationfield2 = new JTextField();
        locationfield2.setBounds (170, 180, 250, 25);

        //create label for email
        emaillabel2 = new JLabel ("Email");
        emaillabel2.setBounds (20,220,80,25);
        //create textfield of email
         emailfield2 = new JTextField (50);
        emailfield2.setBounds (170, 220, 250, 25);

        //create label for contact
         contactlabel2 = new JLabel ("Contact");
        contactlabel2.setBounds (20,260,80,25);
        //create textfield for phone
        contactfield2 = new JTextField (50);
        contactfield2.setBounds (170,260,250,25);

        //create label for dob
        doblabel2 = new JLabel ("Date of birth");
        doblabel2.setBounds (20,300,80,25);
        //create textfield for dob
        dobYearCombo2 = new JComboBox<>(years);
        dobYearCombo2.setBounds(170, 300, 90, 25);
        dobMonthCombo2 = new JComboBox<>(months);
        dobMonthCombo2.setBounds(250, 300, 90, 25);
        dobDayCombo2 = new JComboBox<>(days);
        dobDayCombo2.setBounds(330, 300, 90, 25);

        //create label for membership
        mslabel2 = new JLabel ("Membershipday");
        mslabel2.setBounds (20,340,100,25);
        //create combobox for membership
        msYearCombo2 = new JComboBox<>(years);
        msYearCombo2.setBounds(170, 340, 90, 25);
        msYearCombo2.setSelectedItem("2025"); // Default to current year
        msMonthCombo2 = new JComboBox<>(months);
        msMonthCombo2.setBounds(250, 340, 90, 25);
        msDayCombo2 = new JComboBox<>(days);
        msDayCombo2.setBounds(330, 340, 90, 25);

        //create label for personal trainer
        rslabel2 = new JLabel ("personal trainer");
        rslabel2.setBounds (20,380,100,25);
        //create textfield for referalsource
        rsfield2 = new JTextField (50);
        rsfield2.setBounds (170,380,250,25);

        //create label for paid amount
        paidlabel2 = new JLabel("Paid Amount");
        paidlabel2.setBounds(20, 420, 100, 25);
        //create textfield for paid amount
        paidfield2 = new JTextField(50);
        paidfield2.setBounds(170, 420, 250, 25);

        //create label for plan
         planlabel2 = new JLabel("plan");
        planlabel2.setBounds(20,460,80,25);
        //create combobox of plan
        planbox2 = new JComboBox();
        planbox2.addItem("basic");
        planbox2.addItem("standard");
        planbox2.addItem("deluxe");
        planbox2.setBounds(170, 460, 250, 25);

        //create button for submit
        addPremium = new JButton("Add");
        addPremium.setBounds(30,500, 100, 40);

        //create button for display
        displaypremium = new JButton("Display");
        displaypremium.setBounds(170,500,100,40);

        //create button for clear
   clearpremium = new JButton("Clear");
   clearpremium.setBounds(310,500,100,40);

   // Panel 1 labels
   namelabel.setFont(new Font("Verdana", Font.PLAIN, 12));
   idlabel.setFont(new Font("Verdana", Font.PLAIN, 12));
   genderlabel.setFont(new Font("Verdana", Font.PLAIN, 12));
   locationlabel.setFont(new Font("Verdana", Font.PLAIN, 12));
   emaillabel.setFont(new Font("Verdana", Font.PLAIN, 12));
   contactlabel.setFont(new Font("Verdana", Font.PLAIN, 12));
   doblabel.setFont(new Font("Verdana", Font.PLAIN, 12));
   mslabel.setFont(new Font("Verdana", Font.PLAIN, 12));
   rslabel.setFont(new Font("Verdana", Font.PLAIN, 12));
   paidlabel.setFont(new Font("Verdana", Font.PLAIN, 12));
   planlabel.setFont(new Font("Verdana", Font.PLAIN, 12));

   // Panel 2 labels
   namelabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
   idlabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
   genderlabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
   locationlabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
   emaillabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
   contactlabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
   doblabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
   mslabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
   rslabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
   paidlabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
   planlabel2.setFont(new Font("Verdana", Font.PLAIN, 12));
        
   //add component to panel1
    panel2.add(idlabel2);
    panel2.add(idfield2);
    panel2.add(genderlabel2);
    panel2.add(malebtn2);
    panel2.add(femalebtn2);
    panel2.add(locationlabel2);
    panel2.add(locationfield2);
    panel2.add(planbox2);
    panel2.add(emaillabel2);
    panel2.add(emailfield2);
    panel2.add(namelabel2);
    panel2.add(namefield2);
    panel2.add(contactlabel2);
    panel2.add(contactfield2);
    panel2.add(doblabel2);
    panel2.add(dobYearCombo2);
    panel2.add(dobMonthCombo2);
    panel2.add(dobDayCombo2);
    panel2.add(mslabel2);
    panel2.add(msYearCombo2);
    panel2.add(msMonthCombo2);
    panel2.add(msDayCombo2);
    panel2.add(rslabel2);
    panel2.add(rsfield2);
    panel2.add(addPremium);
    panel2.add(displaypremium);
    panel2.add(clearpremium);
    panel2.add(paidlabel2);
    panel2.add(paidfield2);
    panel2.add(planlabel2);
        
    //create label for name
    idlabel3 = new JLabel ("ID");
    idlabel3.setBounds (20,40,40,25);
    idlabel3.setFont(new Font("Verdana", Font.PLAIN, 12));
    //create textfield for name
    idfield3 = new JTextField (50);
    idfield3.setBounds (60,40,200,25);
        
    activestatus = new JButton("Active status");
    activestatus.setBounds(80,80,150,40);

        
    deactive = new JButton("Deactive status");
    deactive.setBounds(80,130,150,40);
        
        
    panel3.add(idlabel3);
    panel3.add(idfield3);
    panel3.add(activestatus);
    panel3.add(deactive);
        
    idlabel4 = new JLabel ("ID");
    idlabel4.setBounds (20,60,40,25);
    idlabel4.setFont(new Font("Verdana", Font.PLAIN, 12));
    idfield4 = new JTextField (50);
    idfield4.setBounds (60,60,200,25);
        
    attendance = new JButton("Mark Attendance");
    attendance.setBounds(80,100,150,40);
        
    panel4.add(idlabel4);
    panel4.add(idfield4);
    panel4.add(attendance);
        
    idlabel5 = new JLabel ("ID");
    idlabel5.setBounds (20,40,40,25);
    idlabel5.setFont(new Font("Verdana", Font.PLAIN, 12));
    idfield5 = new JTextField (50);
    idfield5.setBounds (60,40,200,25);
        
    revertregular = new JButton("Revert regular");
    revertregular.setBounds(80,80,150,40);
    revertpremium = new JButton("Revert premium");
    revertpremium.setBounds(80,130,150,40);

    panel5.add(idlabel5);
    panel5.add(idfield5);
    panel5.add(revertregular);
    panel5.add(revertpremium);
    
    idlabel6 = new JLabel ("ID");
    idlabel6.setBounds (20,60,40,25);
    idlabel6.setFont(new Font("Verdana", Font.PLAIN, 12));
    idfield6 = new JTextField (50);
    idfield6.setBounds (60,60,200,25);
        
    discount = new JButton("Discount");
    discount.setBounds(80,100,150,40);
    
    panel6.add(idlabel6);
    panel6.add(idfield6);
    panel6.add(discount);
    
    idlabel7 = new JLabel ("ID");
    idlabel7.setBounds (20,60,40,25);
    idlabel7.setFont(new Font("Verdana", Font.PLAIN, 12));
    idfield7 = new JTextField (50);
    idfield7.setBounds (60,60,200,25);
        
    upgrade = new JButton("Upgrade");
    upgrade.setBounds(80,100,150,40);
    
    panel7.add(idlabel7);
    panel7.add(idfield7);
    panel7.add(upgrade);
    
    idlabel8 = new JLabel ("ID");
    idlabel8.setBounds (20,60,40,25);
    idlabel8.setFont(new Font("Verdana", Font.PLAIN, 12));
    idfield8 = new JTextField (50);
    idfield8.setBounds (60,60,200,25);
        
     paidlabel8 = new JLabel("Paid ");
paidlabel8.setBounds(20, 100, 80, 25);
paidlabel8.setFont(new Font("Verdana", Font.PLAIN, 12));
paidfield8 = new JTextField(50); // Declare and initialize paidfield8
paidfield8.setBounds(60, 100, 200, 25);
    paidamount = new JButton("pay amount");
    paidamount.setBounds(80,140,150,40);
    
    panel8.add(idlabel8);
    panel8.add(idfield8);
    panel8.add(paidlabel8);
panel8.add(paidfield8);
    panel8.add(paidamount);
    
    SaveToFile = new JButton("Save");
    SaveToFile.setBounds(80, 30, 150, 40);
    panel9.add(SaveToFile);
    panel9.add(ReadToFile);
    clearpremium.addActionListener(new ActionListener()
   {
       public void actionPerformed(ActionEvent e){
           clearfields();
        }
   });  
   clearregular.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            clearFields();
        }
    });
    addRegular.addActionListener(new ActionListener(){
    @Override
    public void actionPerformed(ActionEvent e) {
        addRegular();
        }
    });     
    addPremium.addActionListener(new ActionListener(){
    @Override
    public void actionPerformed(ActionEvent e) {
        addPremium();
    }
    });
    activestatus.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        activestatus();
    }
    });
    deactive.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        deactive();
    }
    });
    attendance.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        attendance();
    }
    });
    revertregular.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        revertregular();
    }
    });
    revertpremium.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        revertpremium();
    }
    });
    displayregular.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        displayregular(); // Calls the method directly
    }
});
displaypremium.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        displaypremium(); // Calls the method we just created
    }
});
discount.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        discount(); // Calls the method we just created
    }
});
upgrade.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        upgrade(); // Calls the method we just created
    }
});
    paidamount.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        paidamount(); // Calls the method we just created
    }
});
    SaveToFile.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        SaveToFile(); // Calls the method we just created
    }
});
    

    }
    private boolean isIdDuplicate(int gymId) {
        for (GymMember member : members) {
            if (member.getgymId() == gymId) {
                return true;
            }
        }
        return false;
    }
    private void addRegular() {
        try {
            int gymId = Integer.parseInt(idfield.getText());
            String name = namefield.getText();
            String location = locationfield.getText();
            String contact = contactfield.getText();
            String email = emailfield.getText();
            String gender = malebtn.isSelected() ? "M" : femalebtn.isSelected() ? "F" : "";
            String dob = dobYearCombo.getSelectedItem() + "-" + dobMonthCombo.getSelectedItem() + "-" + dobDayCombo.getSelectedItem();
            String startDate = msYearCombo.getSelectedItem() + "-" + msMonthCombo.getSelectedItem() + "-" + msDayCombo.getSelectedItem();
            String referral = rsfield.getText();
            String plan = (String) planbox.getSelectedItem();
            
            System.out.println(name+location+contact);

            // Validation for empty fields
            if (name.isEmpty() || location.isEmpty() || contact.isEmpty() || 
            email.isEmpty() || dob.isEmpty() || startDate.isEmpty() || gender.isEmpty() || referral.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all required fields!");
                return;
            }

            RegularMember member = new RegularMember(
                    gymId, name, location, contact, email, gender, dob, startDate, referral
                );

            members.add(member);
            JOptionPane.showMessageDialog(frame, "Regular Member added successfully!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID!");
        }
    }
    public void clearFields() {
        idfield.setText("");
        namefield.setText("");
        locationfield.setText("");
        emailfield.setText("");
        contactfield.setText("");
        rsfield.setText("");
        paidfield.setText("");
        planbox.setSelectedIndex(0);
        malebtn.setSelected(false);
        femalebtn.setSelected(false);
        dobYearCombo.setSelectedIndex(0);
        dobMonthCombo.setSelectedIndex(0);
        dobDayCombo.setSelectedIndex(0);
        msYearCombo.setSelectedIndex(0);
        msMonthCombo.setSelectedIndex(0);
        msDayCombo.setSelectedIndex(0);
    }
    private void addPremium() {
        try {
            int gymId2 = Integer.parseInt(idfield2.getText());
            String name2 = namefield2.getText();
            String location2 = locationfield2.getText();
            String contact2 = contactfield2.getText();
            String email2 = emailfield2.getText();
            String gender2 = malebtn2.isSelected() ? "M" : femalebtn2.isSelected() ? "F" : "";
            String dob2 = dobYearCombo2.getSelectedItem() + "-" + dobMonthCombo2.getSelectedItem() + "-" + dobDayCombo2.getSelectedItem();
            String startDate2 = msYearCombo2.getSelectedItem() + "-" + msMonthCombo2.getSelectedItem() + "-" + msDayCombo2.getSelectedItem();
            String referral2 = rsfield2.getText();
            String plan2 = (String) planbox2.getSelectedItem();
            
            System.out.println(name2+location2+contact2);

            // Validation for empty fields
            if (name2.isEmpty() || location2.isEmpty() || contact2.isEmpty() || 
            email2.isEmpty() || dob2.isEmpty() || startDate2.isEmpty() || gender2.isEmpty() || referral2.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all required fields!");
                return;
            }

            PremiumMember member = new PremiumMember(
                    gymId2, name2, location2, contact2, email2, gender2, dob2, startDate2, referral2
                );

            members.add(member);
            JOptionPane.showMessageDialog(frame, "premium Member added successfully!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID!");
        }
    }
    public void clearfields() {
        idfield2.setText("");
        namefield2.setText("");
        locationfield2.setText("");
        emailfield2.setText("");
        contactfield2.setText("");
        rsfield2.setText("");
        paidfield2.setText("");
        planbox2.setSelectedIndex(0);
        malebtn2.setSelected(false);
        femalebtn2.setSelected(false);
        dobYearCombo2.setSelectedIndex(0);
        dobMonthCombo2.setSelectedIndex(0);
        dobDayCombo2.setSelectedIndex(0);
        msYearCombo2.setSelectedIndex(0);
        msMonthCombo2.setSelectedIndex(0);
        msDayCombo2.setSelectedIndex(0);
    }
    private void activestatus() {
        try {
            int id = Integer.parseInt(idfield3.getText());
            for (GymMember member : members) {
                if (member.getgymId() == id) {
                    member.activateMembership();
                    JOptionPane.showMessageDialog(frame, "Membership activated successfully!");
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Member not found!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID!");
        }
    }
    private void deactive() {
        try {
            int id = Integer.parseInt(idfield3.getText());
            for (GymMember member : members) {
                if (member.getgymId() == id) {
                    member.deactivateMembership();
                    JOptionPane.showMessageDialog(frame, "Membership deactivated successfully!");
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Member not found!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID!");
        }
    }
    private void attendance() {
        try {
            int id = Integer.parseInt(idfield4.getText());
            for (GymMember member : members) {
                if (member.getgymId() == id) {
                    if (member.getactivestatus()) {
                        member.markattendance();
                        JOptionPane.showMessageDialog(frame, "Attendance marked successfully!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Membership is not active!");
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Member not found!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID!");
        }
    }
     private void revertregular() {
        try {
            int id = Integer.parseInt(idfield5.getText());
            
            
            for (GymMember member : members) {
                if (member.getgymId() == id) {
                    if (member instanceof RegularMember) {
                        RegularMember regularMember = (RegularMember) member;
                        
                        JOptionPane.showMessageDialog(frame, "Regular Member reverted successfully!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Not a Regular Member!");
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Member not found!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID!");
        }
    }
    private void revertpremium() {
        try {
            int id = Integer.parseInt(idfield5.getText());
            for (GymMember member : members) {
                if (member.getgymId() == id) {
                    if (member instanceof PremiumMember) {
                        PremiumMember premiumMember = (PremiumMember) member;
                        premiumMember.revertPremiumMember();
                        JOptionPane.showMessageDialog(frame, "Premium Member reverted successfully!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Not a Premium Member!");
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Member not found!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID!");
        }
    }
    private void displayregular() {
    JFrame displayFrame = new JFrame("Member Details");
    JTextArea textArea = new JTextArea(20, 40);
    textArea.setEditable(false);
    
    if (members.isEmpty()) {
        textArea.setText("No members found!");
    } else {
        StringBuilder displayText = new StringBuilder();
        for (GymMember member : members) {
            if (member instanceof RegularMember) {
                RegularMember regMember = (RegularMember) member;
                
                displayText.append("--- REGULAR MEMBER ---\n");
                displayText.append("ID: ").append(regMember.getgymId()).append("\n");
                displayText.append("Name: ").append(regMember.getmemberName()).append("\n");
                displayText.append("Location: ").append(regMember.getmemberLocation()).append("\n");
                displayText.append("Phone: ").append(regMember.getphoneNumber()).append("\n");
                displayText.append("Email: ").append(regMember.getemail()).append("\n");
                displayText.append("Gender: ").append(regMember.getgender()).append("\n");
                displayText.append("DOB: ").append(regMember.getdateOfBirth()).append("\n");
                displayText.append("Start Date: ").append(regMember.getmembershipStartDate()).append("\n");
                displayText.append("Attendance: ").append(regMember.getattendance()).append("\n");
                displayText.append("Loyalty Points: ").append(regMember.getloyaltyPoints()).append("\n");
                displayText.append("Active Status: ").append(regMember.getactivestatus() ? "Active" : "Inactive").append("\n");
                
            
                
                displayText.append("\n---------------------------\n\n");
            }
        }
        
        // If no regular members were found
        if (displayText.length() == 0) {
            textArea.setText("No regular members found!");
        } else {
            textArea.setText(displayText.toString());
        }
    }
    
    JScrollPane scrollPane = new JScrollPane(textArea);
    displayFrame.add(scrollPane);
    displayFrame.pack();
    displayFrame.setLocationRelativeTo(frame); // Center relative to main frame
    displayFrame.setVisible(true);
}
  private void displaypremium() {
    JFrame displayFrame = new JFrame("Premium Member Details");
    JTextArea textArea = new JTextArea(20, 40);
    textArea.setEditable(false);
    
    if (members.isEmpty()) {
        textArea.setText("No members found!");
    } else {
        StringBuilder displayText = new StringBuilder();
        for (GymMember member : members) {
            if (member instanceof PremiumMember) {
                PremiumMember premMember = (PremiumMember) member;
                
                displayText.append("--- PREMIUM MEMBER ---\n");
                displayText.append("ID: ").append(premMember.getgymId()).append("\n");
                displayText.append("Name: ").append(premMember.getmemberName()).append("\n");
                displayText.append("Location: ").append(premMember.getmemberLocation()).append("\n");
                displayText.append("Phone: ").append(premMember.getphoneNumber()).append("\n");
                displayText.append("Email: ").append(premMember.getemail()).append("\n");
                displayText.append("Gender: ").append(premMember.getgender()).append("\n");
                displayText.append("DOB: ").append(premMember.getdateOfBirth()).append("\n");
                displayText.append("Start Date: ").append(premMember.getmembershipStartDate()).append("\n");
                displayText.append("Attendance: ").append(premMember.getattendance()).append("\n");
                displayText.append("Personal Trainer: ").append(premMember.getpersonalTrainer()).append("\n");
                displayText.append("Active Status: ").append(premMember.getactivestatus() ? "Active" : "Inactive").append("\n");
                
                
                displayText.append("\n---------------------------\n\n");
            }
        }
        
        // If no premium members were found
        if (displayText.length() == 0) {
            textArea.setText("No premium members found!");
        } else {
            textArea.setText(displayText.toString());
        }
    }
    
    JScrollPane scrollPane = new JScrollPane(textArea);
    displayFrame.add(scrollPane);
    displayFrame.pack();
    displayFrame.setLocationRelativeTo(frame); // Center relative to main frame
    displayFrame.setVisible(true);
}
private void discount(){
    try {
            int id = Integer.parseInt(idfield6.getText());
            for (GymMember member : members) {  
                if (member.getgymId() == id) {
                    if (member instanceof PremiumMember) {
                        PremiumMember premiumMember = (PremiumMember) member;
                        premiumMember.calculatediscount();
                        idfield6.setText(String.valueOf(premiumMember.getDiscountAmount()));
                        JOptionPane.showMessageDialog(frame, "Discount calculated!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Not a Premium Member!");
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Member not found!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID!");
        }
    }
    private void upgrade() {
        try {
            int id = Integer.parseInt(idfield7.getText());
            String selectedPlan = (String) planbox.getSelectedItem();
            
            for (GymMember member : members) {
                if (member.getgymId() == id) {
                    if (member instanceof RegularMember) {
                        RegularMember regularMember = (RegularMember) member;
                        if (member.getactivestatus()) {
                            String result = regularMember.upgradeplan(selectedPlan);
                            JOptionPane.showMessageDialog(frame, result);
                        } else {
                            JOptionPane.showMessageDialog(frame, "Membership is not active!");
                        }
                    } else {
                        JOptionPane.showMessageDialog(frame, "Not a Regular Member!");
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Member not found!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID!");
        }
    }
         private void paidamount(){
        try {
            int id = Integer.parseInt(idfield8.getText());
            double amount = Double.parseDouble(paidfield8.getText());
            
            for (GymMember member : members) {
                if (member.getgymId() == id) {
                    if (member instanceof PremiumMember) {
                        PremiumMember premiumMember = (PremiumMember) member;
                        String result = premiumMember.payDueamount(amount);
                        JOptionPane.showMessageDialog(frame, result);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Not a Premium Member!");
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Member not found!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter valid numeric values!");
        }
    }
    private void SaveToFile() {
        try (FileWriter writer = new FileWriter("/Users/akishabhujel/Desktop/text.txt")) {
            for (GymMember member : members) {
                if (member instanceof RegularMember) {
                    RegularMember regMember = (RegularMember) member;
                    writer.write("RegularMember\n");
                    writer.write("ID:" + regMember.getgymId() + "\n");
                    writer.write("Name:" + regMember.getmemberName() + "\n");
                    writer.write("Location:" + regMember.getmemberLocation() + "\n");
                    writer.write("Phone:" + regMember.getphoneNumber() + "\n");
                    writer.write("Email:" + regMember.getemail() + "\n");
                    writer.write("Gender:" + regMember.getgender() + "\n");
                    writer.write("DOB:" + regMember.getdateOfBirth() + "\n");
                    writer.write("StartDate:" + regMember.getmembershipStartDate() + "\n");
                    //writer.write("ReferralSource:" + regMember.getreferralSource() + "\n");
                    writer.write("Attendance:" + regMember.getattendance() + "\n");
                    writer.write("LoyaltyPoints:" + regMember.getloyaltyPoints() + "\n");
                    writer.write("ActiveStatus:" + regMember.getactivestatus() + "\n");
                    writer.write("------------------------\n");
                }
                else if (member instanceof PremiumMember) {
                    PremiumMember premMember = (PremiumMember) member;
                    writer.write("PremiumMember\n");
                    writer.write("ID:" + premMember.getgymId() + "\n");
                    writer.write("Name:" + premMember.getmemberName() + "\n");
                    writer.write("Location:" + premMember.getmemberLocation() + "\n");
                    writer.write("Phone:" + premMember.getphoneNumber() + "\n");
                    writer.write("Email:" + premMember.getemail() + "\n");
                    writer.write("Gender:" + premMember.getgender() + "\n");
                    writer.write("DOB:" + premMember.getdateOfBirth() + "\n");
                    writer.write("StartDate:" + premMember.getmembershipStartDate() + "\n");
                    writer.write("PersonalTrainer:" + premMember.getpersonalTrainer() + "\n");
                    writer.write("Attendance:" + premMember.getattendance() + "\n");
                    writer.write("ActiveStatus:" + premMember.getactivestatus() + "\n");
                    writer.write("------------------------\n");
                }
            }
        }
        catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error saving to file: " + e.getMessage());
        }
    }
    
}
    
















