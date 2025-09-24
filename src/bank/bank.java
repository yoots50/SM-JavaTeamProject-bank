package bank;

import java.util.Scanner;

public class bank {

   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      boolean run = true;
      int money = 0;
      
        while(run) {
           System.out.println("----------------------");
           System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료" );
           System.out.println("----------------------");
           System.out.println("선택: ");
           
           String strNum = scanner.nextLine();
           
           if(strNum.equals("1")) {
              System.out.print("예금하실 금액을 입력하세요: ");
              String input = scanner.nextLine();
              int addMoney = Integer.parseInt(input);
              money += addMoney;
              System.out.println("현재 계좌 잔액은 " + money + "입니다.");
              
              
           } else if(strNum.equals("2")) {
              System.out.print("출금하실 금액을 입력하세요: ");
              String input = scanner.nextLine();
              int addMoney = Integer.parseInt(input);
              if (money - addMoney < 0) {
                 System.out.println("Error 계좌 잔고가 부족합니다.");
                 
              }
              else {
                 money -= addMoney;
                 System.out.println("현재 계좌 잔액은 " + money + "입니다.");
              }
           } else if(strNum.equals("3")) {
              
              System.out.println("현재 계좌 잔액은 " + money + "입니다.");
              
           } else if(strNum.equals("4")) {
              
              System.out.println("프로그램 종료");
              run = false;         
           }
           
        }
        

   }

}
