import java.awt.Color;
import javax.swing.*;
import java.util.ArrayList;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.Toolkit;
import java.awt.Window.Type;
public class PesoConvertOtherCountry extends javax.swing.JFrame {
    public PesoConvertOtherCountry() {
    	setBackground(Color.WHITE);
    	setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Administrator\\Downloads\\Picsart_23-06-03_12-37-26-066.png"));
        initComponents();
    }
   @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        
        
        this.setTitle("Philippine Peso Converter");
        this.setResizable(false);
        //this.setLocationRelativeTo(null);
        jTextField2.setEditable(false);
        
    
        jPanel1.setBackground(Color.DARK_GRAY);
        jButton1.setBackground(new Color(255, 132, 0, 97));
        jButton2.setBackground(new Color(255, 42, 0, 97));
        jButton3.setBackground(new Color(56, 224, 22, 97));
        jComboBox1.setBackground(new Color(255, 230, 0, 97));
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        
        
        // start of editing
        jLabel1.setForeground(new java.awt.Color(255, 155, 0));
        jLabel2.setForeground(new java.awt.Color(255, 155, 0));
        jLabel3.setForeground(new java.awt.Color(255, 155, 0));
        jLabel4.setForeground(new java.awt.Color(255, 155, 0));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null,"\"Currency Converter\"", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI Black", 0, 20), new java.awt.Color(255, 153, 0))); 
        jTextField1.setBackground(new java.awt.Color(199, 205, 217));
        jTextField2.setBackground(new java.awt.Color(199, 205, 217));

        // end of editing 
        
        jLabel1.setFont(new java.awt.Font("Segoe UI Historic", 2, 24));
        jLabel1.setText("-Philippine Peso-");
        jButton1.setText("Convert\n");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                
            	jButton1ActionPerformed(evt);
            
            try {
            	double ph = Double.parseDouble(jTextField1.getText().toString());
                double output = 0;
                
                
                if(jComboBox1.getSelectedIndex()==0){ 
                	output = ph * 1.57;
                    jTextField2.setText(String.valueOf(" ؋ " + output ));

                }
                if(jComboBox1.getSelectedIndex()==1){
                    output = ph * 1.85;
                    jTextField2.setText(String.valueOf(" Lek "+output));

                }
                if(jComboBox1.getSelectedIndex()==2){
                    output = ph * 2.45;
                    jTextField2.setText(String.valueOf(" دج "+output));

                }
                if(jComboBox1.getSelectedIndex()==3){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" € "+ output));

                }
                if(jComboBox1.getSelectedIndex()==4){
                    output = ph * 9.70;
                    jTextField2.setText(String.valueOf(" Kz " + output));

                }
                if(jComboBox1.getSelectedIndex()==5){
                    output = ph * 0.048;
                    jTextField2.setText(String.valueOf(" EC$ " + output));

                }
                if(jComboBox1.getSelectedIndex()==6){
                    output = ph * 4.22;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==7){
                    output = ph * 6.92;
                    jTextField2.setText(String.valueOf( " ֏ " +output));

                }
                if(jComboBox1.getSelectedIndex()==8){
                    output = ph * 0.027;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==9){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" € "+ output));

                }
                if(jComboBox1.getSelectedIndex()==10){
                    output = ph * 0.030;
                    jTextField2.setText(String.valueOf(" ₼ "+output));

                }
                if(jComboBox1.getSelectedIndex()==11){
                    output = ph * 0.018;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==12){
                    output = ph *0.0068;
                    jTextField2.setText(String.valueOf(" .د.ب "+output));

                }
                if(jComboBox1.getSelectedIndex()==13){
                    output = ph * 1.94;
                    jTextField2.setText(String.valueOf(" ৳ "+output));

                }
                if(jComboBox1.getSelectedIndex()==14){
                    output = ph * 0.036;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==15){
                    output = ph * 0.045;
                    jTextField2.setText(String.valueOf(" Br "+output));

                }
                if(jComboBox1.getSelectedIndex()==16){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==17){
                    output = ph *0.036;
                    jTextField2.setText(String.valueOf(" BZ$ "+output));

                }
                if(jComboBox1.getSelectedIndex()==18){
                    output = ph * 10.92;
                    jTextField2.setText(String.valueOf(" Benin "+output));

                }
                if(jComboBox1.getSelectedIndex()==19){
                    output = ph * 1.48;
                    jTextField2.setText(String.valueOf(" NU "+output));

                }
                if(jComboBox1.getSelectedIndex()==20){
                    output = ph * 0.12;
                    jTextField2.setText(String.valueOf(" $b "+output));

                }
                if(jComboBox1.getSelectedIndex()==21){
                    output = ph * 0.033;
                    jTextField2.setText(String.valueOf(" KM "+output));

                }
                if(jComboBox1.getSelectedIndex()==22){
                    output = ph * 0.24;
                    jTextField2.setText(String.valueOf(" P "+output));

                }
                if(jComboBox1.getSelectedIndex()==23){
                    output = ph * 0.089;
                    jTextField2.setText(String.valueOf(" R$ "+output));

                }
                if(jComboBox1.getSelectedIndex()==24){
                    output = ph * 0.024;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }if(jComboBox1.getSelectedIndex()==25){
                    output = ph * 0.033;
                    jTextField2.setText(String.valueOf(" лв "+output));

                }
                if(jComboBox1.getSelectedIndex()==26){
                    output = ph * 10.91;
                    jTextField2.setText(String.valueOf(" CFA "+output));

                }
                if(jComboBox1.getSelectedIndex()==27){
                    output = ph * 50.62;
                    jTextField2.setText(String.valueOf(" FBu "+output));

                }
                if(jComboBox1.getSelectedIndex()==28){
                    output = ph * 1.84;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==29){
                    output = ph * 73.81;
                    jTextField2.setText(String.valueOf(" ៛ "+output));

                }
                if(jComboBox1.getSelectedIndex()==30){
                    output = ph * 10.92;
                    jTextField2.setText(String.valueOf(" CFA "+output));

                }
                if(jComboBox1.getSelectedIndex()==31){
                    output = ph * 0.024;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==32){
                    output = ph * 10.92;
                    jTextField2.setText(String.valueOf(" CFA "+output));

                }
                if(jComboBox1.getSelectedIndex()==33){
                    output = ph * 10.92;
                    jTextField2.setText(String.valueOf(" FCFA "+output));

                }
                if(jComboBox1.getSelectedIndex()==34){
                    output = ph * 14.37;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==35){
                    output = ph * 0.13;
                    jTextField2.setText(String.valueOf(" ¥ "+output));

                }
                if(jComboBox1.getSelectedIndex()==36){
                    output = ph * 80.39;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==37){
                    output = ph * 8.20 ;
                    jTextField2.setText(String.valueOf(" CF "+output));

                }
                if(jComboBox1.getSelectedIndex()==38){
                    output = ph * 41.88;
                    jTextField2.setText(String.valueOf(" FC "+output));

                }
                if(jComboBox1.getSelectedIndex()==39){
                    output = ph * 9.62;
                    jTextField2.setText(String.valueOf(" ₡ "+output));

                }
                if(jComboBox1.getSelectedIndex()==40){
                    output = ph * 0.124;
                    jTextField2.setText(String.valueOf(" kn "+output));

                }
                if(jComboBox1.getSelectedIndex()==41){
                    output = ph * 0.43;
                    jTextField2.setText(String.valueOf(" ₱ "+output));

                }
                if(jComboBox1.getSelectedIndex()==42){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==43){
                    output = ph * 0.39;
                    jTextField2.setText(String.valueOf(" Kč "+output));

                }
                if(jComboBox1.getSelectedIndex()==44){
                    output = ph * 0.12;
                    jTextField2.setText(String.valueOf(" kr "+output));

                }
                if(jComboBox1.getSelectedIndex()==45){
                    output = ph * 3.20;
                    jTextField2.setText(String.valueOf(" Fdj "+output));

                }
                if(jComboBox1.getSelectedIndex()==46){
                    output = ph * 0.98;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==47){
                    output = ph * 0.98;
                    jTextField2.setText(String.valueOf(" RD$ "+ output));

                }
                if(jComboBox1.getSelectedIndex()==48){
                    output = ph * 0.018;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==49){
                    output = ph * 0.55;
                    jTextField2.setText(String.valueOf(" £ "+output));

                }
                if(jComboBox1.getSelectedIndex()==50){
                    output = ph * 0.16;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==51){
                    output = ph * 154.31;
                    jTextField2.setText(String.valueOf(" FCFA  "+output));

                }
                if(jComboBox1.getSelectedIndex()==52){
                    output = ph * 0.269;
                    jTextField2.setText(String.valueOf(" ERN "+output));

                }
                if(jComboBox1.getSelectedIndex()==53){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" kr "+output));

                }
                if(jComboBox1.getSelectedIndex()==54){
                    output = ph * 0.35;
                    jTextField2.setText(String.valueOf(" SZL "+output));

                }
                if(jComboBox1.getSelectedIndex()==55){
                    output = ph * 0.98;
                    jTextField2.setText(String.valueOf(" Br "+output));

                }
                if(jComboBox1.getSelectedIndex()==56){
                    output = ph * 0.040;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==57){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==58){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==59){
                    output = ph * 10.92;
                    jTextField2.setText(String.valueOf(" FCFA "+output));

                }
                if(jComboBox1.getSelectedIndex()==60){
                    output = ph * 1.07 ;
                    jTextField2.setText(String.valueOf(" GMD "+output));

                }
                if(jComboBox1.getSelectedIndex()==61){
                    output = ph * 0.046 ;
                    jTextField2.setText(String.valueOf(" ლ "+output));

                }
                if(jComboBox1.getSelectedIndex()==62){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" £  "+output));

                }
                if(jComboBox1.getSelectedIndex()==63){
                    output = ph * 0.20;
                    jTextField2.setText(String.valueOf(" ¢ "+output));

                }
                if(jComboBox1.getSelectedIndex()==64){
                    output = ph * 0.017 ;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==65){
                    output = ph * 0.048 ;
                    jTextField2.setText(String.valueOf(" EC$ "+output));

                }
                if(jComboBox1.getSelectedIndex()==66){
                    output = ph * 0.14;
                    jTextField2.setText(String.valueOf(" Q "+output));

                }
                if(jComboBox1.getSelectedIndex()==67){
                    output = ph * 154.27;
                    jTextField2.setText(String.valueOf(" Fr "+output));

                }
                if(jComboBox1.getSelectedIndex()==68){
                    output = ph * 154.27;
                    jTextField2.setText(String.valueOf(" CFA "+output));

                }
                if(jComboBox1.getSelectedIndex()==69){
                    output = ph * 3.80;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==70){
                    output = ph * 2.56;
                    jTextField2.setText(String.valueOf(" G "+output));

                }
                if(jComboBox1.getSelectedIndex()==71){
                    output = ph * 0.44;
                    jTextField2.setText(String.valueOf(" L "+output));

                }
                if(jComboBox1.getSelectedIndex()==72){
                    output = ph * 6.23;
                    jTextField2.setText(String.valueOf(" Ft "+output));

                }
                if(jComboBox1.getSelectedIndex()==73){
                    output = ph * 2.52;
                    jTextField2.setText(String.valueOf(" kr "+output));

                }
                if(jComboBox1.getSelectedIndex()==74){
                    output = ph * 1.48;
                    jTextField2.setText(String.valueOf(" ₹ "+output));

                }
                if(jComboBox1.getSelectedIndex()==75){
                    output = ph * 267.54;
                    jTextField2.setText(String.valueOf(" Rp "+output));

                }
                if(jComboBox1.getSelectedIndex()==76){
                    output = ph * 758.41;
                    jTextField2.setText(String.valueOf(" ﷼ "+output));

                }
                if(jComboBox1.getSelectedIndex()==77){
                    output = ph * 23.53;
                    jTextField2.setText(String.valueOf(" د.ع "+output));

                }
                if(jComboBox1.getSelectedIndex()==78){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==79){
                    output = ph * 0.067;
                    jTextField2.setText(String.valueOf(" ₪ "+output));

                }
                if(jComboBox1.getSelectedIndex()==80){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" €  "+output));

                }
                if(jComboBox1.getSelectedIndex()==81){
                    output = ph * 2.77;
                    jTextField2.setText(String.valueOf(" J$ "+output));

                }
                if(jComboBox1.getSelectedIndex()==82){
                    output = ph * 2.49;
                    jTextField2.setText(String.valueOf(" ¥ "+output));

                }
                if(jComboBox1.getSelectedIndex()==83){
                    output = ph * 0.013;
                    jTextField2.setText(String.valueOf(" د.أ‎ "+output));

                }
                if(jComboBox1.getSelectedIndex()==84){
                    output = ph * 7.94;
                    jTextField2.setText(String.valueOf(" лв "+output));

                }
                if(jComboBox1.getSelectedIndex()==85){
                    output = ph * 2.48;
                    jTextField2.setText(String.valueOf(" /- "+output));

                }
                if(jComboBox1.getSelectedIndex()==86){
                    output = ph * 0.027;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==87){
                    output = ph * 16.16;
                    jTextField2.setText(String.valueOf(" ₩ "+output));

                }
                if(jComboBox1.getSelectedIndex()==88){
                    output = ph * 23.68;
                    jTextField2.setText(String.valueOf(" ₩ "+output));

                }
                if(jComboBox1.getSelectedIndex()==89){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==90){
                    output = ph * 0.0055;
                    jTextField2.setText(String.valueOf(" د.ك "+output));

                }
                if(jComboBox1.getSelectedIndex()==91){
                    output = ph *1.57;
                    jTextField2.setText(String.valueOf(" лв  "+output));

                }
                if(jComboBox1.getSelectedIndex()==92){
                    output = ph * 315.95;
                    jTextField2.setText(String.valueOf(" ₭ "+output));

                }
                if(jComboBox1.getSelectedIndex()==93){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" Ls "+output));

                }
                if(jComboBox1.getSelectedIndex()==94){
                    output = ph * 269.37;
                    jTextField2.setText(String.valueOf(" £ "+output));

                }
                if(jComboBox1.getSelectedIndex()==95){
                    output = ph * 0.34;
                    jTextField2.setText(String.valueOf(" L "+output));

                }
                if(jComboBox1.getSelectedIndex()==96){
                    output = ph * 3.00;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==97){
                    output = ph * 0.086;
                    jTextField2.setText(String.valueOf(" ل.د "+output));

                }
                if(jComboBox1.getSelectedIndex()==98){
                    output = ph * 0.016;
                    jTextField2.setText(String.valueOf(" CHF "+output));

                }
                if(jComboBox1.getSelectedIndex()==99){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" LTL "+output));

                }
                if(jComboBox1.getSelectedIndex()==100){
                    output = ph * 0.017 ;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==101){
                    output = ph * 78.85;
                    jTextField2.setText(String.valueOf(" MGA "+output));

                }
                if(jComboBox1.getSelectedIndex()==102){
                    output = ph * 18.42;
                    jTextField2.setText(String.valueOf("  K "+output));

                }
                if(jComboBox1.getSelectedIndex()==103){
                    output = ph * 0.082 ;
                    jTextField2.setText(String.valueOf(" RM"+output));

                }
                if(jComboBox1.getSelectedIndex()==104){
                    output = ph * 0.28;
                    jTextField2.setText(String.valueOf(" Ra "+output));

                }
                if(jComboBox1.getSelectedIndex()==105){
                    output = ph * 10.92;
                    jTextField2.setText(String.valueOf(" MAF "+output));

                }
                if(jComboBox1.getSelectedIndex()==106){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" £M "+output));

                }
                if(jComboBox1.getSelectedIndex()==107){
                    output = ph * 0.018;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==108){
                    output = ph * 0.82;
                    jTextField2.setText(String.valueOf(" UM "+output));

                }
                if(jComboBox1.getSelectedIndex()==109){
                    output = ph * 0.82;
                    jTextField2.setText(String.valueOf(" Rs"+output));

                }
                if(jComboBox1.getSelectedIndex()==110){
                    output = ph * 0.32;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==111){
                    output = ph * 0.018;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==112){
                    output = ph * 0.32 ;
                    jTextField2.setText(String.valueOf(" L "+output));

                }
                if(jComboBox1.getSelectedIndex()==113){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==114){
                    output = ph * 62.77;
                    jTextField2.setText(String.valueOf(" ₮ "+output));

                }
                if(jComboBox1.getSelectedIndex()==115){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==116){
                    output = ph * 0.18;
                    jTextField2.setText(String.valueOf(" د.إ "+output));

                }
                if(jComboBox1.getSelectedIndex()==117){
                    output = ph * 1.13;
                    jTextField2.setText(String.valueOf(" MT "+output));

                }
                if(jComboBox1.getSelectedIndex()==118){
                    output = ph * 37.68;
                    jTextField2.setText(String.valueOf(" K "+output));

                }
                if(jComboBox1.getSelectedIndex()==119){
                    output = ph * 0.35;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==120){
                    output = ph * 0.027 ;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==121){
                    output = ph * 2.38;
                    jTextField2.setText(String.valueOf(" Rs "+output));

                }
                if(jComboBox1.getSelectedIndex()==122){
                    output = ph * 0.017;
                    jTextField2.setText(String.valueOf("  ƒ "+output));

                }
                if(jComboBox1.getSelectedIndex()==123){
                    output = ph * 0.029;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==124){
                    output = ph * 0.66;
                    jTextField2.setText(String.valueOf(" C$ "+output));

                }
                if(jComboBox1.getSelectedIndex()==125){
                    output = ph * 8.33;
                    jTextField2.setText(String.valueOf(" ₦ "+output));

                }
                if(jComboBox1.getSelectedIndex()==126){
                    output = ph * 8.33;
                    jTextField2.setText(String.valueOf(" ₦ "+output));

                }
                if(jComboBox1.getSelectedIndex()==127){
                    output = ph * 1.03;
                    jTextField2.setText(String.valueOf(" ден "+output));

                }
                if(jComboBox1.getSelectedIndex()==128){
                    output = ph * 0.20;
                    jTextField2.setText(String.valueOf(" ₦ "+output));

                }
                if(jComboBox1.getSelectedIndex()==129){
                    output = ph * 0.0069 ;
                    jTextField2.setText(String.valueOf(" ﷼ "+output));

                }
                if(jComboBox1.getSelectedIndex()==130){
                    output = ph * 5.15;
                    jTextField2.setText(String.valueOf(" Rs "+output));

                }
                if(jComboBox1.getSelectedIndex()==131){
                    output = ph * 0.018;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==132){
                    output = ph * 0.067;
                    jTextField2.setText(String.valueOf(" £P "+output));

                }
                if(jComboBox1.getSelectedIndex()==133){
                    output = ph * 0.018;
                    jTextField2.setText(String.valueOf(" B/ "+output));

                }
                if(jComboBox1.getSelectedIndex()==134){
                    output = ph * 0.063;
                    jTextField2.setText(String.valueOf(" K "+output));

                }
                if(jComboBox1.getSelectedIndex()==135){
                    output = ph * 129.71;
                    jTextField2.setText(String.valueOf(" Gs"+output));

                }
                if(jComboBox1.getSelectedIndex()==136){
                    output = ph * 0.066 ;
                    jTextField2.setText(String.valueOf(" S/. "+output));

                }
                if(jComboBox1.getSelectedIndex()==137){
                    output = ph * 1;
                    jTextField2.setText(String.valueOf(" ₱ "+output));

                }
                if(jComboBox1.getSelectedIndex()==138){
                    output = ph * 0.075;
                    jTextField2.setText(String.valueOf(" zł "+output));

                }
                if(jComboBox1.getSelectedIndex()==139){
                    output = ph * 0.017 ;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==140){
                    output = ph * 0.065;
                    jTextField2.setText(String.valueOf(" ﷼ "+output));

                }
                if(jComboBox1.getSelectedIndex()==141){
                    output = ph * 0.083;
                    jTextField2.setText(String.valueOf(" lei "+output));

                }
                if(jComboBox1.getSelectedIndex()==142){
                    output = ph * 1.43 ;
                    jTextField2.setText(String.valueOf(" ₽ "+output));

                }
                if(jComboBox1.getSelectedIndex()==143){
                    output = ph * 20.16;
                    jTextField2.setText(String.valueOf(" FRw "+output));

                }
                if(jComboBox1.getSelectedIndex()==144){
                    output = ph * 0.048;
                    jTextField2.setText(String.valueOf(" BWI$ "+output));

                }
                if(jComboBox1.getSelectedIndex()==145){
                    output = ph * 0.048 ;
                    jTextField2.setText(String.valueOf("  $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==146){
                    output = ph * 0.048;
                    jTextField2.setText(String.valueOf(" EC$ "+output));

                }
                if(jComboBox1.getSelectedIndex()==147){
                    output = ph * 0.048;
                    jTextField2.setText(String.valueOf(" WS$ "+output));

                }
                if(jComboBox1.getSelectedIndex()==148){
                    output = ph * 0.017 ;
                    jTextField2.setText(String.valueOf(" € "+output));

                }
                if(jComboBox1.getSelectedIndex()==149){
                    output = ph * 409.46;
                    jTextField2.setText(String.valueOf(" Db "+output));

                }
                if(jComboBox1.getSelectedIndex()==150){
                    output = ph * 0.067;
                    jTextField2.setText(String.valueOf("  ﷼. "+output));

                }
                if(jComboBox1.getSelectedIndex()==151){
                    output = ph * 10.94;
                    jTextField2.setText(String.valueOf(" CFA "+output));

                }
                if(jComboBox1.getSelectedIndex()==152){
                    output = ph * 1.96;
                    jTextField2.setText(String.valueOf(" Дин "+output));

                }
                if(jComboBox1.getSelectedIndex()==153){
                    output = ph * 0.24;
                    jTextField2.setText(String.valueOf(" Rs "+output));

                }
                if(jComboBox1.getSelectedIndex()==154){
                    output = ph * 354.26;
                    jTextField2.setText(String.valueOf(" Le "+output));

                }
                
                if(jComboBox1.getSelectedIndex()==155){
                    output = ph * 0.024;
                    jTextField2.setText(String.valueOf(" $ "+output));

                }
                if(jComboBox1.getSelectedIndex()==156){
                    output = ph * 0.066;
                    jTextField2.setText(String.valueOf(" S/ "+output));
                    
                }
                if(jComboBox1.getSelectedIndex()==157){
                    output = ph * 0.47 ;
                    jTextField2.setText(String.valueOf(" Bs "+output));
                
                }
                if(jComboBox1.getSelectedIndex()==158){
                    output = ph * 5.50;
                    jTextField2.setText(String.valueOf(" Rs  "+output));
                }
                if(jComboBox1.getSelectedIndex()==159){
                    output = ph * 10.79;
                    jTextField2.setText(String.valueOf(" රු, ௹‎ "+output));
                }
                if(jComboBox1.getSelectedIndex()==160){
                    output = ph * 0.67 ;
                    jTextField2.setText(String.valueOf(" Sur$ "+output));
                }
                if(jComboBox1.getSelectedIndex()==161){
                    output = ph * 0.35 ;
                    jTextField2.setText(String.valueOf("  E "+output));
                }
                if(jComboBox1.getSelectedIndex()==162){
                    output = ph * 0.19 ;
                    jTextField2.setText(String.valueOf(" L "+output));
                }
                if(jComboBox1.getSelectedIndex()==163){
                    output = ph * 0.016;
                    jTextField2.setText(String.valueOf(" CHF "+output));
                }
                if(jComboBox1.getSelectedIndex()==164){
                    output = ph * 0.20 ;
                    jTextField2.setText(String.valueOf(" SM "+output));
                }
                if(jComboBox1.getSelectedIndex()==165){
                    output = ph * 42.44 ;
                    jTextField2.setText(String.valueOf("  TSh "+output));
                }
                if(jComboBox1.getSelectedIndex()==166){
                    output = ph * 0.62 ;
                    jTextField2.setText(String.valueOf(" ฿ "+output));
                }
                if(jComboBox1.getSelectedIndex()==167){
                    output = ph * 0.042 ;
                    jTextField2.setText(String.valueOf(" T$ "+output));
                }
                if(jComboBox1.getSelectedIndex()==168){
                    output = ph * 0.12 ;
                    jTextField2.setText(String.valueOf(" TT$ "+output));
                }
                if(jComboBox1.getSelectedIndex()==169){
                    output = ph * 0.055 ;
                    jTextField2.setText(String.valueOf(" د.ت "+output));
                }
                if(jComboBox1.getSelectedIndex()==170){
                    output = ph * 0.36 ;
                    jTextField2.setText(String.valueOf(" ₺ "+output));
                }
                if(jComboBox1.getSelectedIndex()==171){
                    output = ph * 0.063 ;
                    jTextField2.setText(String.valueOf(" T "+output));
                }
                if(jComboBox1.getSelectedIndex()==172){
                    output = ph * 66.91 ;
                    jTextField2.setText(String.valueOf(" USh "+output));
                }
                if(jComboBox1.getSelectedIndex()==173){
                    output = ph * 0.66 ;
                    jTextField2.setText(String.valueOf(" ₴  "+output));
                }
                if(jComboBox1.getSelectedIndex()==174){
                    output = ph * 0.066 ;
                    jTextField2.setText(String.valueOf(" د.إ "+output));
                }
                if(jComboBox1.getSelectedIndex()==175){
                    output = ph * 0.018 ;
                    jTextField2.setText(String.valueOf(" $ "+output));
                }
                if(jComboBox1.getSelectedIndex()==176){
                    output = ph * 0.70;
                    jTextField2.setText(String.valueOf(" $SU " + output ));
                }
                if(jComboBox1.getSelectedIndex()==177){
                    output = ph * 205.74 ;
                    jTextField2.setText(String.valueOf(" лв " + output ));
                }
                if(jComboBox1.getSelectedIndex()==178){
                    output = ph * 421.24 ;
                    jTextField2.setText(String.valueOf(" ₫ " + output ));
                }
                if(jComboBox1.getSelectedIndex()==179){
                        output = ph * 10.89 ;
                        jTextField2.setText(String.valueOf(" F.CFA‎  " + output ));
                }
                if(jComboBox1.getSelectedIndex()==180){
                        output = ph * 4.49 ;
                        jTextField2.setText(String.valueOf("﷼  " + output ));
                }
                if(jComboBox1.getSelectedIndex()==181){
                        output = ph * 0.34 ;
                        jTextField2.setText(String.valueOf(" ZK " + output ));
                }
                    
                    
                    
            } catch (NumberFormatException ex) {
                // Display an error message if the amount is not a valid number
                JOptionPane.showMessageDialog(PesoConvertOtherCountry.this, "Please enter a valid amount", "Error Warning", JOptionPane.ERROR_MESSAGE);
               
            }
            }
        });
        jButton2.setText("Clear");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1.setText("");
                jTextField2.setText("");
                jButton2ActionPerformed(evt);
            }
        });
        jButton3.setText("Exit");
        jButton3.addActionListener((event)->System.exit(0));
        jLabel2.setText("Enter PHP ");

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  "Afghanistan", "Albania", "Algeria ", "Andorra", "Angola", "Antigua and Barbuda", "Argentina", "Armenia",
                "Australia", "Austria", "Azerbaijan", "Bahamas", "Bahrain", "Bangladesh", "Barbados", "Belarus", "Belgium",
                "Belize", "Benin", "Bhutan", "Bolivia", "Bosnia and Herzegovina", "Botswana", "Brazil", "Brunei",
                "Bulgaria", "Burkina Faso", "Burundi", "Cabo Verde", "Cambodia", "Cameroon", "Canada", "Central African Republic",
                "Chad", "Chile", "China", "Colombia", "Comoros", "Congo", "Costa Rica", "Croatia", "Cuba", "Cyprus",
                "Czech Republic", "Denmark", "Djibouti", "Dominica", "Dominican Republic", "Ecuador", "Egypt", "El Salvador",
                "Equatorial Guinea", "Eritrea", "Estonia", "Eswatini", "Ethiopia", "Fiji", "Finland", "France", "Gabon",
                "Gambia", "Georgia", "Germany", "Ghana", "Greece", "Grenada", "Guatemala", "Guinea", "Guinea-Bissau",
                "Guyana", "Haiti", "Honduras", "Hungary", "Iceland", "India", "Indonesia", "Iran", "Iraq", "Ireland",
                "Israel", "Italy", "Jamaica", "Japan", "Jordan", "Kazakhstan", "Kenya", "Kiribati", "Korea, North",
                "Korea, South", "Kosovo", "Kuwait", "Kyrgyzstan", "Laos", "Latvia", "Lebanon", "Lesotho", "Liberia",
                "Libya", "Liechtenstein", "Lithuania", "Luxembourg", "Madagascar", "Malawi", "Malaysia", "Maldives", "Mali",
                "Malta", "Marshall Islands", "Mauritania", "Mauritius", "Mexico", "Micronesia", "Moldova", "Monaco", "Mongolia",
                "Montenegro", "Morocco", "Mozambique", "Myanmar", "Namibia", "Nauru", "Nepal", "Netherlands", "New Zealand",
                "Nicaragua", "Niger", "Nigeria", "North Macedonia", "Norway", "Oman", "Pakistan", "Palau", "Palestine",
                "Panama", "Papua New Guinea", "Paraguay", "Peru", "Philippines", "Poland", "Portugal", "Qatar", "Romania",
                "Russia", "Rwanda", "Saint Kitts and Nevis", "Saint Lucia", "Saint Vincent and the Grenadines", "Samoa",
                "San Marino", "Sao Tome and Principe", "Saudi Arabia", "Senegal", "Serbia", "Seychelles", "Sierra Leone","Singapore","Sol","Sovereign Bolivar","Sri Lankan Rupee",
                "Sudanese Pound","Surinamese Dollar", "Swazi Lilangeni", "Swedish Krona",
                "Swiss Franc", "Tajikistani Somoni" ,"Tanzanian Shilling","Thai Baht", "Tongan Pa anga" ,"Trinidad & Tobago Dollar",
                "Tunisian Dinar","Turkish Lira", "Turkmenistani Manat","Ugandan Shilling", "Ukrainian hryvnia","United Arab Emirates Dirham",
                "United States Dollar","Uruguayan Peso","Uzbekistani Peso","Vietnamese dong","West African CFA franc","Yemeni Rial", "Zambian Kwacha"
 }));

        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
      
        jLabel3.setFont(new java.awt.Font("Gill Sans MT", 0, 15));
        jLabel3.setText("Choose a Country");

        
        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
                
            
            }
        });

        jLabel4.setText("Converted Value");
        this.setEditable(false);
        
        JLabel lblMakeByGeneMarkAToquero = new JLabel("Make By:  Gene Mark A. Toquero &  Edilyn Malto ");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1Layout.setHorizontalGroup(
        	jPanel1Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        				.addGroup(jPanel1Layout.createSequentialGroup()
        					.addGap(61)
        					.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        						.addComponent(jLabel1)
        						.addGroup(jPanel1Layout.createSequentialGroup()
        							.addGap(11)
        							.addComponent(jLabel2)
        							.addGap(18)
        							.addComponent(jTextField1, GroupLayout.PREFERRED_SIZE, 122, GroupLayout.PREFERRED_SIZE))
        						.addComponent(jComboBox1, GroupLayout.PREFERRED_SIZE, 211, GroupLayout.PREFERRED_SIZE)))
        				.addGroup(jPanel1Layout.createSequentialGroup()
        					.addGap(106)
        					.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        						.addComponent(jButton2, GroupLayout.PREFERRED_SIZE, 111, GroupLayout.PREFERRED_SIZE)
        						.addComponent(jButton1, GroupLayout.PREFERRED_SIZE, 111, GroupLayout.PREFERRED_SIZE)
        						.addComponent(jButton3, GroupLayout.PREFERRED_SIZE, 111, GroupLayout.PREFERRED_SIZE)))
        				.addGroup(jPanel1Layout.createSequentialGroup()
        					.addGap(114)
        					.addComponent(jLabel3))
        				.addGroup(jPanel1Layout.createSequentialGroup()
        					.addGap(32)
        					.addComponent(jLabel4, GroupLayout.PREFERRED_SIZE, 99, GroupLayout.PREFERRED_SIZE)
        					.addPreferredGap(ComponentPlacement.UNRELATED)
        					.addComponent(jTextField2, GroupLayout.PREFERRED_SIZE, 146, GroupLayout.PREFERRED_SIZE))
        				.addGroup(jPanel1Layout.createSequentialGroup()
        					.addContainerGap()
        					.addComponent(lblMakeByGeneMarkAToquero)))
        			.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
        	jPanel1Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addGap(73)
        			.addComponent(jLabel1)
        			.addGap(45)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(jLabel2)
        				.addComponent(jTextField1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        			.addGap(29)
        			.addComponent(jLabel3)
        			.addPreferredGap(ComponentPlacement.RELATED)
        			.addComponent(jComboBox1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        			.addGap(33)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(jTextField2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        				.addComponent(jLabel4, GroupLayout.PREFERRED_SIZE, 43, GroupLayout.PREFERRED_SIZE))
        			.addPreferredGap(ComponentPlacement.RELATED, 82, Short.MAX_VALUE)
        			.addComponent(jButton1, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
        			.addGap(18)
        			.addComponent(jButton2, GroupLayout.PREFERRED_SIZE, 34, GroupLayout.PREFERRED_SIZE)
        			.addGap(18)
        			.addComponent(jButton3, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
        			.addGap(38)
        			.addComponent(lblMakeByGeneMarkAToquero)
        			.addContainerGap())
        );
        jPanel1.setLayout(jPanel1Layout);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap())
        );
        pack();
    }

    private void setEditable(boolean b) {
		// TODO Auto-generated method stub
		
	}
	private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
    }
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
    }
    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {
    }
    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {
    }
    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {    }public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PesoConvertOtherCountry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PesoConvertOtherCountry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PesoConvertOtherCountry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PesoConvertOtherCountry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PesoConvertOtherCountry().setVisible(true);
            }
        });
    }
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
}
