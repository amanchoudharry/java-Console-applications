import com.student_manage.Student;
import com.student_manage.StudentDAO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.ResultSet;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("\n++++++++++++++++++++++++++++++++++++++");
        System.out.println("Welcome To Student Database Management");
        System.out.println("++++++++++++++++++++++++++++++++++++++");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));



        while(true){
            System.out.println("Enter 1. To Add new Student \nEnter 2. To delete Student\nEnter 3. To Display All Student\nEnter 4. To update Student\nEnter 5. To Exit");
            int c = Integer.parseInt(br.readLine());

            if (c == 1) {
                System.out.print("Enter Name: ");
                String stName = br.readLine();
                System.out.print("Enter Phone: ");
                String stPhone = br.readLine();
                System.out.print("Enter City: ");
                String stCity = br.readLine();

                Student st = new Student(stName,stPhone,stCity);
                System.out.println(StudentDAO.insertStudentToDB(st)?"Added new Student !":"Something Went Wrong");

                List<Student> data = StudentDAO.displayStudent();
                    System.out.println(data.get(data.size()-1)); // the Last index of List as new added will be at last of List
            }
            else if (c == 2) {
                System.out.println("Enter ID to delete");
                int id  =Integer.parseInt(br.readLine());
                System.out.println(StudentDAO.deleteFromDB(id)?"SuccessFully Deleted..":"Something went wrong");
            }
            else if (c == 3) {
                System.out.println("Here is Student List.");
                List<Student> data = StudentDAO.displayStudent();

                for(Student st :data){
                    System.out.println(st); // the toString overridden Method is Helpful here
                    System.out.println("---------------------------------------");
                }

            }
            else if (c == 4) {
                System.out.println("Enter ID to Update");
                int id = Integer.parseInt(br.readLine());

                List<Student> lst =StudentDAO.displayStudent();
                boolean ans=false;

                for(Student st:lst){
                    if(st.getId()==id){
                        ans =true;
                        break;
                    }
                }
                if(!ans){
                    System.out.println("Given Id does Not Exist! \n Continuing...");
                    continue;
                }

                System.out.print("Enter Name: ");
                String stName = br.readLine();
                System.out.print("Enter Phone: ");
                String stPhone = br.readLine();
                System.out.print("Enter City: ");
                String stCity = br.readLine();
                System.out.println(StudentDAO.updateStudent(id,stName,stPhone,stCity)?"Success! update.":"Something went wrong !!!!");
            }
            else if (c == 5) {
            break;
            }
            else System.out.println("Invalid input");

        }
        System.out.println("++++++++++++++++++++++++++++++++++++++");
        System.out.println("Thankyou! for Using Student Management Application");
    }
}