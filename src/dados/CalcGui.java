package dados;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;

public class CalcGui  extends JFrame{
    public CalcGui(){
        JFrame principal = new JFrame("Caculador Simples");
        Operacoes op = new Operacoes();
        Font ft = new Font("helvetica", Font.BOLD,24);
        Font ft2 = new Font("helvetica", Font.BOLD,20);

        JTextField resultado = new JTextField();
        resultado.setBounds(4, 25, 317, 45);
        resultado.setEditable(false);
        resultado.setFont(ft);

        JTextField num1 = new JTextField();
        num1.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
              String caracter = ".0123456789";
              if(!caracter.contains(e.getKeyChar()+ "")){
                e.consume();
              }
        }});
        num1.setBounds(4, 85, 150, 27);
        num1.setFont(ft2);
       
        JTextField num2 = new JTextField();
        num2.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
              String caracter = ".0123456789";
              if(!caracter.contains(e.getKeyChar()+ "")){
                e.consume();
              }
        }});
        num2.setBounds(4, 119, 150, 27);
        num2.setFont(ft2);

        //limpar:***
        JButton btnLimpar = new JButton("C");
        btnLimpar.setBounds(4, 160, 85, 25);
        btnLimpar.setFont(ft2);
        btnLimpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resultado.setText("");
                num1.setText("");
                num2.setText("");
            }
        });

        //potenciação:***
        JButton btnPotenciacao = new JButton("n²");
        btnPotenciacao.setBounds(99, 160, 85, 25);
        btnPotenciacao.setFont(ft2);
        btnPotenciacao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(num1.getText());
                op.setNum1(n1);
                String re = String.valueOf(op.potencia());
                resultado.setText(re);
            }  
        });

        //raiz quadrada: ***
        JButton btnRaizQuadrada = new JButton("√");
        btnRaizQuadrada.setBounds(194, 160, 85, 25);
        btnRaizQuadrada.setFont(ft2);
        btnRaizQuadrada.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(num1.getText());
                op.setNum1(n1);
                String re = String.valueOf(op.raiz());
                resultado.setText(re); 
            }  
        });
        // fatorial: **

        JButton btnFatorial = new JButton("!");
        btnFatorial.setBounds(194,195 ,85 ,25 );
        btnFatorial.setFont(ft2);
        btnFatorial.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(num1.getText());
                op.setNum1(n1);
                String re = String.valueOf(op.fatorial());
                resultado.setText(re);
            }
        });
        //Informação: **
        JButton btnInfo = new JButton("info");
        btnInfo.setBounds(194, 225, 85, 25);
        btnInfo.setFont(ft2);
        btnInfo.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Para operações de raiz quadrada, potenciação e fatorial\n usamos a primeira caixa de texto!");
            }
            
        });

        //Soma:***
        JButton btnSoma = new JButton("+");
        btnSoma.setBounds(4, 195, 85, 25);
        btnSoma.setFont(ft2);
        btnSoma.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(num1.getText());
                double n2 = Double.parseDouble(num2.getText());
                op.setNum1(n1);
                op.setNum2(n2); 
                String re = String.valueOf(op.soma());
                resultado.setText(re);
            }
          
        });

        //subtração:**
        JButton btnSubtracao = new JButton("-");
        btnSubtracao.setBounds(4, 225, 85, 25);
        btnSubtracao.setFont(ft2);
        btnSubtracao.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(num1.getText());
                double n2 = Double.parseDouble(num2.getText());
                op.setNum1(n1);
                op.setNum2(n2); 
                String re = String.valueOf(op.subtracao());
                resultado.setText(re);
            }
          
        });

        //Multiplicação: **
        JButton btnMultiplicacao = new JButton("x");
        btnMultiplicacao.setBounds(99, 195, 85, 25);
        btnMultiplicacao.setFont(ft2);
        btnMultiplicacao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(num1.getText());
                double n2 = Double.parseDouble(num2.getText());
                op.setNum1(n1);
                op.setNum2(n2); 
                String re = String.valueOf(op.multiplicacao());
                resultado.setText(re);
            }
          
        });

        //Divisao: **
        JButton btnDivisao = new JButton("÷");
        btnDivisao.setBounds(99, 225, 85, 25);
        btnDivisao.setFont(ft2);
        btnDivisao.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                double n1 = Double.parseDouble(num1.getText());
                double n2 = Double.parseDouble(num2.getText());
                op.setNum1(n1);
                op.setNum2(n2); 
                String re = String.format("%.2f",op.divisao());
                resultado.setText(re);
            }
        });

        //Adds:***
        principal.add(num1);
        principal.add(num2);
        principal.add(resultado);
        principal.add(btnLimpar);
        principal.add(btnPotenciacao);
        principal.add(btnRaizQuadrada);
        principal.add(btnFatorial);
        principal.add(btnSoma);
        principal.add(btnSubtracao);
        principal.add(btnMultiplicacao);
        principal.add(btnDivisao);
        principal.add(btnInfo);
        
        //Configs**
        principal.setBounds(2,5,340,380);
        principal.setLayout(null);
        principal.setResizable(false);
        principal.setLocationRelativeTo(null);
        principal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        principal.setVisible(true);
        
    }

}
