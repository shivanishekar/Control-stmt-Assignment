/* 1. Get input from user for salary, if the salary is below 10,000 display as unskilled labour and if salary is between 11,000 to 15,000 display as skilled labour. 
     If salary is above 15,000 display as manager. The user gives input as whole number */

import java.util.Scanner;

public class SalaryCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int salary = sc.nextInt();

        if (salary < 10000) {
            System.out.println("Unskilled labour");
        } else if (salary >= 11000 && salary <= 15000) {
            System.out.println("Skilled labour");
        } else if (salary > 15000) {
            System.out.println("Manager");
        }
    }
}
/*Output : 
input : 9000    output: Unskilled labour
input : 12000    output: skilled labour
input : 18000    output: Manager */
