
public class Student{
  String name;
  int rollNo;
  char grade;
  void displayinfo(){
    System.out.println("Name: "+ name);
    System.out.println("ROll Number: "+ rollNo);
    System.out.println("Grade: "+ grade);
  }
  public static void main(String[]args){
    Student s1=new Student();
    s1.name="Mohammad Jubaid";
    s1.rollNo=80;
    s1.grade='A';
    s1.displayinfo();
    Student s2= new Student();
    s2.name="Aryan Singh Tomar";
    s2.rollNo=95;
    s2.grade='B';
    s2.displayinfo();
    

  }

}