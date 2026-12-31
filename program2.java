class Student{
    String name;
    int id;
    String branch;
    Student(String n,int i,String b){
        name=n;
        id=i;
        branch=b;
    }
    void display(){
        System.out.println("student name:"+name);
        System.out.println("student id="+id);
        System.out.println("student branch="+branch);
        System.out.println("----------------------");
    }
    public static void main(String[] args){
        Student s1=new Student("Ajay",543,"Ds");
        Student s2=new Student("mounish",537,"Cse");
        Student s3=new Student("bahdurMahesh",541,"Aiml");
        s1.display();
        s2.display();
        s3.display();
    }
}