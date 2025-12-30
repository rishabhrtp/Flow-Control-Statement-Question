public class Program8 {
     public static void main(String[] args) {
        double sp = 200;
        double cp = 190;
        if (sp>cp){
            double p = sp - cp;
            double perPro = (p*100)/cp;
            System.out.println("Profit% is :" + perPro);
        }else if (cp>sp){
            double loss = cp-sp;
            double perloss = (loss*100)/cp;
            System.out.println("Loss% is :"+perloss);
        }else{
            System.out.println("No profit or loss in the transaction");
        }
        }
    }

