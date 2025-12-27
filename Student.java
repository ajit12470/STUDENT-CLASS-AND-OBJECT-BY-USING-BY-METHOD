// By Method
public class Student {
    int id;
    String name;
    String course;

    void insertData(int i, String n, String c){
        id=i;
        name=n;
        course=c;
    }
    void displayData(){
        System.out.println("Id is: "+id);
        System.out.println("Name is: "+name);
        System.out.println("Course is: "+course);
    }
    public static void main(String []args){
        Student s1=new Student();
        s1.insertData(101, "ajit kumar", "java full stack developer");
        s1.displayData();

        System.out.println();
        
        Student s2=new Student();
        s2.insertData(102, "rohan", "php developer");
        s2.displayData();
    }
}
