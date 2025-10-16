public class Main {
    public static void main(String[] args) {
        Bank postovniSporitelna = new Bank();

        try {
            BankAccount bankovniUcet1 = new BankAccount("Clovek",150000);
            BankAccount bankovniUcet2 = new BankAccount("Clobon",50000);
            BankAccount bankovniUcet3 = new BankAccount("Cibule",1);

            //bankovniUcet1.balance();

            //bankovniUcet1.withdraw(150000); // balance je 0

            //bankovniUcet1.balance();

            //bankovniUcet1.withdraw(150000); // nedostatek penez na uctu

            //bankovniUcet1.balance();

            //bankovniUcet1.deposit(-150000); // zaporne cislo

            //bankovniUcet1.balance();

            //bankovniUcet1.deposit(50); // balance je 50

            //bankovniUcet1.balance();

            //bankovniUcet1.withdraw(-55); // nedostatek penez na uctu

            postovniSporitelna.add(bankovniUcet1);
            postovniSporitelna.add(bankovniUcet2);

            bankovniUcet2.balance();

            postovniSporitelna.transfer(bankovniUcet1, bankovniUcet2, 500); // funguje

            bankovniUcet2.balance();

            //postovniSporitelna.transfer(bankovniUcet1, bankovniUcet2, -500); // zaporna hodnota

            //postovniSporitelna.transfer(bankovniUcet1, bankovniUcet2, 200000); // moc velka hodnota

            //postovniSporitelna.transfer(bankovniUcet3, bankovniUcet2, 500); // neexistujici ucet v bance

            //postovniSporitelna.add(bankovniUcet1); // uz existuje v bance



        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (InsufficientFundsExeption e) {
            System.out.println(e.getMessage());
        }
    }
}