package Week4;

public class Tax {

    public static void main(String [] args) {
        double income = 150000000;
        double tax;

        if(income<=0){
        }else if(income>0 && income<=60000000){
            tax=0.05*income;
        }else if(income>60000000 && income<=250000000){
            tax=(0.05*6000000)+(0.15*(income-60000000));
        }else if(income>250000000 && income<=50000000){
            tax=(0.05*6000000)+(0.15*250000000)+(0.25*(income-250000000-60000000));
        }else{
            tax=(0.05*6000000)+(0.15*250000000)+(0.25*50000000)+(0.3*(income-50000000));
        }
    }
}