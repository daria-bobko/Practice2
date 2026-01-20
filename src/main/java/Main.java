public class Main{
public static void main(String[] args){
    BankAccount myAccount = new BankAccount ("2356DB", 1000);
    System.out.println("Your balance : " + myAccount.getBalance());

    myAccount.deposit(560);
    System.out.println("After deposit your balance : " + myAccount.getBalance());

    myAccount.withdraw(152);
    System.out.println("After withdraw your balance : " + myAccount.getBalance());

    try {
        myAccount.deposit(-12757);
    }catch (IllegalArgumentException e){
        System.out.println(e.getMessage());}
    try {
        myAccount.withdraw(23984);
    }catch (IllegalArgumentException e){
        System.out.println(e.getMessage());}

    int [] numbers = {67,42,52,69,300};
    System.out.println(ArrayStat.findMin(numbers));
    System.out.println(ArrayStat.findMax(numbers));
    System.out.println(ArrayStat.calculateAvg(numbers));

    try {
        ArrayStat.findMin(new int[]{});}
    catch (ArrayIndexOutOfBoundsException n){
        System.out.println(n.getMessage());}}
}
