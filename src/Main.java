import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println("Hello World");
        // primitive types (don't have any members)
        byte age = 30;
        // int viewsCount = 3_234_567_890; -- number too long
        long viewsCount = 3_234_567_890L;
        // double price = 10.99;
        float price = 10.99F;
        char letter = 'A';
        boolean isEligible = false;

        // reference types (have members , access by . operator)
        Date now = new Date();
        System.out.println(now);

        String name = new String("Sai!!");
        String name1 = "Sai"; // strings are still reference types but this is shortcut

        String concat = "Sai" + " Srujan";

        // type sout and press enter to automatically get System.out.println()

        // as string is primitive type , it has a lot of methods
        System.out.println(name.endsWith("!!"));
        System.out.println(name.startsWith("!!"));
        System.out.println(name.length());

        System.out.println(name.indexOf('a'));  // -1 if doesnt exist
        System.out.println(name.replace("!","*")); // doesnt modify og str
        // strings are immutable in java
        System.out.println(name.toLowerCase());
        System.out.println(name.trim());  // trims whitespaces before and after str

        String imp = "hello \"people\"";
        System.out.println(imp);

        String path = "c:\\Windows\\users\\sai\npath\t...";
        System.out.println(path);

        // parameters are the holes that we define our methods in
        // void func(int a,int b)  -  a,b are parameters

        // arguments are the actual values we pass
        // result = func(1,2)      - 1,2 are arguments

        int[] numbers = new int[10];
        numbers[0] = 1;
        numbers[1] = 2;

        int[] numbers1 = {6,2,9,5,3}; // if we know all the values ahead of time
        Arrays.sort(numbers1);

        System.out.println(numbers);  // by default - prints the address of the array
        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.toString(numbers1));

        // multi dimensional arrays
        int[][] matrix = new int[2][3];
        matrix[0][0] = 1;

        int[][] matrix1 = { {1,2,3} , {4,5,6} };

        System.out.println(Arrays.toString(matrix)); // by default - prints addresses
        System.out.println(Arrays.deepToString(matrix));

        final float PI = 3.14F;

        int result = 10/3;                             // result = 3
        double result1 = (double)10 / (double)3;       // result = 3.333333

        int x = 1;
        int y = x++;               // x = 2 , y = 1

        int a = 1;
        int b = ++a;               // a = 2 , b = 2

        // += , -= etc also works

        // Implicit Type Casting (happens when no chance for data loss)
        // byte -> short -> int -> long -> float -> double
        short a1 = 5;
        int b1 = a1 + 3;  // 5 is short , 3 is int (short converted to int automatically)
        double c1 = 1.1;
        double d2 = c1 + 2; // int (2) converted into double

        // Explicit Type Casting (if chance for data loss, we have to it do manually)
        double d1 = 1.2;
        int d3 = (int)d1 + 2;

        // (type)variable method of type casting only works for compatible data types
        // string -> int (won't work by default , we have to use wrapper class)

        String s1 = "2";
        int res = Integer.parseInt(s1) + 3;
        // similarly Float.parseFloat() , Double.parseDouble()

        // MATH Class -
        int rounded = Math.round(1.1F);

        int floor = (int)Math.floor(1.1F);
        int ceil = (int)Math.ceil(1.1F);

        int max = Math.max(1,2);
        int min = Math.min(1,2);

        double random = Math.random();  // number between 0 and 100

        int random_digit = (int)(Math.random() * 100);

        int base = 10;
        int power = 2;
        int square = (int) Math.pow(base,power);

        // Formatting Numbers

        // NumberFormat currency = new NumberFormat();
        // This will not work cuz NumberFormat is abstract class

        NumberFormat currency = NumberFormat.getCurrencyInstance();
        String formatted = currency.format(1234567.891); // ₹1,234,567.89

        NumberFormat percent = NumberFormat.getPercentInstance();
        String formatted_percent = percent.format(0.231);

        // or directly call without initializing object (method chaining)

        String percent1 = NumberFormat.getPercentInstance().format(0.432);

        // to rename a variable all over the file at once , press shift + F6

        Scanner scanner = new Scanner(System.in);
        System.out.print("age:"); // doesn't move to new line automatically
        byte age1 = scanner.nextByte(); // automatically converted to Byte
        System.out.println("Your age is " + age1);

        // we don't have nextString , we have next and nextLine
        String your_name = scanner.next();
        System.out.println("Your name is " + your_name);
        // if I type "Sai Srujan" , it will only show - "Your name is Sai"
        // cuz there is a space between two words, and it only reads the first word

        String your_full_name = scanner.nextLine();
        System.out.println("Your Full name is" + your_full_name);

        // Conditionals

        int temp = 35;

        if (temp > 30) {
            System.out.println("It is Hot");
        }
        else if (temp > 15)
            System.out.println("It is Average");
        else
            System.out.println("It is Cold"); // no need of {} if its just one line

        int income = 1_20_000;

        if (income > 1_00_000) {
            boolean hasHighIncome = true; // but scoped to this {} only
        }
        //  System.out.println(hasHighIncome) - variable not found

        boolean hasHighIncome;
        if (income > 1_00_000) {
            hasHighIncome = true;
        }
        else {
            hasHighIncome = false;
        }

        // can be simplified a lot -

        boolean hasHighIncome1 = false;
        if (income > 1_00_000) {
            hasHighIncome1 = true;
        }

        // even more simplified -

        boolean hasHighIncome2 = income > 1_00_000;

        // Ternary Operator -
        String className = income > 1_00_000 ? "First Class" : "Economy Class";

        // Switch Statement

        String role = "admin";

        switch (role) {
            case "admin":
                System.out.println("You are an admin");
                break;
            case "moderator":
                System.out.println("You are a moderator");
                break;
            default:
                System.out.println("You are a guest");
        }

        // Loops

        for (int i = 0 ; i < 5 ; i++)
            System.out.println("For loop statement - " + i);

        int i = 0;
        while (i < 5) {
            System.out.println("While loop statement - " + i);
            i++;
        }

        String input = "";
        // while (input == "quit") - we cant directly use ==/!= on strings cuz it will compare addresses
        while (!input.equals("quit")) {
            System.out.print("Input: ");
            input = scanner.next().toLowerCase();
        }

        do {
            System.out.print("Input: ");
            input = scanner.next().toLowerCase();
        } while (!input.equals("quit"));

        // break and continue statements work as usual

        // Infinite Loop

        //  while(true) {
        //  System.out.println("This is an infinite loop");
        //  }

        // For - each loop
        String[] fruits = {"Apple", "Banana", "Orange"};

        for (int fruit = 0; fruit < fruits.length; fruit++) {
            System.out.println(fruits[fruit]);
        }

        for (String fruit: fruits) {
            System.out.println(fruit);
        }



    }
}


// completed this entire video in one day! (11/03/26) - https://youtu.be/eIrMbAQSU34?si=7vuHtFQ-7Ghm8KTi