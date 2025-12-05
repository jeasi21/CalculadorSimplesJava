package dados;

import javax.swing.JOptionPane;

public class Operacoes {
    private double num1;
    private double num2;

    public double soma(){
        return num1 + num2;
    }
    public double subtracao(){
        return num1 - num2;
    }
    public double multiplicacao(){
        return num1 * num2;
    }
    public double divisao(){
        if(num1 == 0 || num2 == 0){
            JOptionPane.showMessageDialog(null, "Erro: Divisão por zero!");
        }
        return num1 / num2;
    }

    public double potencia(){
        return (num1*num1);
    }

    public double raiz(){
        return Math.sqrt(num1);
    }

    public double fatorial(){
        double f = num1;
        while (num1 > 2) {
            f = f*(num1 - 1);
            num1 --;
            
        }
        return f;
    }

    public double pi(){

        return 3.1415;
    }




    //Getters and Setters:***
    public double getNum1() {
        return num1;
    }
    public void setNum1(double num1) {
        this.num1 = num1;
    }
    public double getNum2() {
        return num2;
    }
    public void setNum2(double num2) {
        this.num2 = num2;
    }


}
