import java.util.Scanner;


//Problem 1
//void main(){
//    Scanner input = new Scanner(System.in);
//    System.out.print("Amount of cappucino:");
//    int cappucino = input.nextInt();
//    System.out.print("Amount of muffins:");
//    int muffins = input.nextInt();
//    double final_price = (cappucino* 4.5 + (muffins* 3)) * 1.08 + 5;
//    System.out.printf("Total price: $ %.2f", final_price);
//}


//Problem 2
//void main(){
//    Scanner input = new Scanner(System.in);
//    double distance = input.nextDouble();
//    double consumption = 8.5;
//    double total_cost = distance/100 * consumption * 12500;
//    System.out.print("Total cost:" + total_cost);
//}


//Problem 3
//void main(){
//    Scanner input = new Scanner(System.in);
//    int seconds = input.nextInt();
//    int hours = seconds / 3600;
//    seconds %= 3600;
//    int minutes = seconds / 60;
//    seconds %= 60;
//    System.out.printf("Hours:" + hours + " Minutes:" + minutes + " Seconds:" + seconds);
//}


//Problem 4
//void main(){
//    Scanner input = new Scanner(System.in);
//    int age = input.nextInt();
//    int price = 0;
//    if (age <= 12){
//        price = 7;
//    }
//    else if (age > 12 && age <= 17){
//        price = 10;
//    }
//    else if (age > 17 && age <= 64){
//        price = 15;
//    }
//    else if (age >= 65){
//        price = 10;
//    }
//    System.out.print("Ticket price: $" + price);
//}


//Problem 5
//void main(){
//    Scanner input = new Scanner(System.in);
//    int n = input.nextInt();
//    if(n % 400 == 0 || n % 4 == 0 & n %100 != 0){
//        System.out.print("Leap year");
//    }
//    else{
//        System.out.print("Not leap year");
//    }
//}

//Problem 6
//void main(){
//    Scanner input = new Scanner(System.in);
//    double weight = input.nextDouble();
//    double price = 0;
//    if (weight > 2 && weight <= 10){
//        price = 10;
//    }
//    else if(weight > 10){
//        price = 10 + ((weight-10)*2);
//    }
//    System.out.print(price);
//}


//Problem 7
//void main(){
//    Scanner input = new Scanner(System.in);
//    int pin = 2345;
//    int count = 3;
//    for(int i = 0; i <= 3; i++){
//        int code = input.nextInt();
//        if(code == pin){
//            System.out.print("Access granted");
//            break;
//        }
//        else{
//            count -= 1;
//        }
//    }
//    if (count == 0){
//        System.out.print("Account locked");
//    }
//}


//Problem 8
//void main(){
//    Scanner input = new Scanner(System.in);
//    double population = input.nextDouble();
//    double future_population = population*2;
//    while(population < future_population){
//        population *= 1.05;
//        System.out.println(population);
//    }
//}


//Problem 9
//void main(){
//    for(int i = 0; i <= 50; i++){
//        if (i % 3 == 0 && i % 5 == 0){
//            System.out.println("FizzBuzz");
//        }
//        else if(i % 5 == 0){
//            System.out.println("Buzz");
//        }
//        else if(i % 3 == 0){
//            System.out.println("Fizz");
//        }
//        else{
//            System.out.println(i);
//        }
//    }
//}


//Problem 10
//void main(){
//    Scanner input = new Scanner(System.in);
//    double years = input.nextInt();
//    double amount = input.nextInt();
//    for(int i = 0; i < years; i++){
//        amount *= 1.05;
//        System.out.println(amount);
//    }
//}