import java.util.Scanner;
public class Main{
    private static String nextLine;

    public static void main(String[]args){
        boolean infiniteLoop = true;
    


double[] accountbalance = new double[1000];
String[] accountName = new String[1000];

int option,size =100;
while(infiniteLoop){
    System.out.println("Welcome to codingal banking services");

    System.out.println("Banking Menu:");
    System.out.println("Select any one option from below.");
    System.out.println("1->Add customer.");
    System.out.println("2->Change customer name.");
    System.out.println("3->Check account balance.");
    System.out.println("4->Update account balance.");
    System.out.println("5->Summary of all accounts.");



Scanner sc = new Scanner(System.in);
System.out.println("Enter option");


sc.nextLine();

if (option ==1){
    System.out.println("\nAdd Customer\nMenu->");
    nextLine = sc.nextLine();
System.out.println("\nEnter customer Name");
String name= sc.nextLine();
accountName[size] = name;
System.out.print("Enter Opening balance amount");
double amt = sc.nextDouble();
accountBalance[size] =amt;

System.out.println("Account created sucessfully.\n");

System.out.println("Account Details:-\n");
System.out.println("Account Number:"+(size));
System.out.println("Account Name:"+accountName[size]);
System.out.println("Account Balance:"+accountBalance[size]+"Rs.\n");
System.out.println("======================");
size = size +1;
}
else if (option==2);
System.out.println("Change customer Name Menu"); 
System.out.println("\nEnter your Account NO. :");

int accountindex;
String temp;

int accountIndex;
String temp;

accountindex = sc.nextInt();
sc.nextLine();

if(accountIndex>size){
    System.out.println("Account does not Exists.");
    System.out.println("Terminating...");

}
else{
    temp =accountName[accountIndex];
    System.out.println("Enter the new name:");
    String name = sc.nextLine();
    accountName[accountIndex] =name;
    System.out.println("Name is successfully updated from"+temp+"to"+name+"\n");
}

System.out.println("==================================");
} else if (option ==3){
    System.out.println("\n Check Account Balanace Menu");
    System.out.println("\n Enter your Account No.");
int accountIndex;
accountIndex = sc.nextInt();
if(accountIndex>size){
    Syste.out.println("Account Does not Exist..");


System.out.println("Terminating....");
}else {
    System.out.println(accountName[accountIndex]+"your balance is"+accountBalance[accountindex]+"RS.");
}

System.out.println("==========");
}else if (option ==4){
    System.out.println("\n Updated Account Balance Menu");
    System.out.println("\n Enter your Account NO.");

    int accountIndex = sc.nextInt();

    if(accountindex >size){
        System.out.println("Account does not exists.");
        System.out.println("Terminating...");
    } else{
        System.out.println("Enter the amount to be deposited:");
        double amt = sc.nextDouble();

        accountBalance[accountIndex] +=amt;
        System.out.println(accountName[accountIndex]+"your updated balance is:" +
        accountBalance[accountIndex]+"Rs.\n");
        
    }
    System.out.println("========================");


}else if (option ==5){
    System.out.println("Accounts registered\n");

    for (int i=100;i<size;i++){
        System.out.println("Account no.:"+i+",Name:"+accountName[i]+"Balance:"+accountBalance[i]+"Rs.\n");
    }

    System.out.println("======================");
}else if (option==6){
        System.out.println("Terminating");
        System.out.println("Developed & Managed by AAshish@codingal");
        System.out.println("Built with love in indea");
        infiniteLoop=false;

    }
    else {
        System.out.println("\n Invalid input.");
        System.out.println("Terminating");
        System.out.println("Developed &Managed by Aashish@codingal");
        System.out.println("Built with love in India");
        System.exit(0);
    }
}
}
}