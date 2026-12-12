package member;

public class Student extends Member{

    private int grade;

    public Student(int id, String name, int grade ){
        super(id,name,"Student", 3);
        setGrade(grade);
    }

    public void setGrade(int grade){
        if(grade>=1 && grade<=12){
            this.grade=grade;
        }
        else{
            System.out.println("Range from 1 to 12");
        }
    }

    @Override
    public String getExtraDetail() {
        return "Grade: "+grade;
    }

}
