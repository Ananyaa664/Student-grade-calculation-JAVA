import java.util.Scanner;
class StudentGrade
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
    
    System.out.print("Enter Student Name:");
    String name=sc.nextLine();
    System.out.print("Enter marks in subject 1:");
    int m1=sc.nextInt();
    System.out.print("Enter marks in subject 2:");
    int m2=sc.nextInt();
    System.out.print("Enter marks in subject 3:");
    int m3=sc.nextInt();
    System.out.print("Enter marks in subject 4:");
    int m4=sc.nextInt();
    System.out.print("Enter marks in subject 5:");
    int m5=sc.nextInt();

    if(m1<0||m1>100||m2<0||m2>100||m3<0||m3>100||m4<0||m4>100||m5<0||m5>100)
    {
        System.out.print("\n Invalid marks entered!");
        System.out.print("Marks should be between 0 and 100");
        sc.close();
        return;
    }
    int total= m1+m2+m3+m4+m5;
    double percentage=total/5.0;
    char grade;
    String remark;
    if(percentage>=90)
    {
        grade='A';
        remark="Excellent Performance";
    }
    else if(percentage>=75)
    {
        grade='B';
        remark="Very Good";
    }
    else if(percentage>=60)
        {
            grade='C';
            remark="Good";
        }
        else if(percentage>=40)
            {
                grade='D';
                remark="Needs Improvement";
            }
            else
                {
                    grade ='F';
                    remark="Failed";
                }
                String result=(percentage>=40)?"PASS":"FAIL";
                System.out.println("\n~~~~Student Result~~~~");
                System.out.println("Name: "+name);
                System.out.println("Total Marks:"+total+"/500");
                System.out.printf("Percentage:%.2f%%\n",percentage);
                System.out.println("Grade:"+grade); 
                System.out.println("Result:"+result);
                System.out.println("Remark:"+remark);
                sc.close();
}
}