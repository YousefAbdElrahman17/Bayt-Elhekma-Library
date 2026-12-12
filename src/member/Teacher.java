package member;

public class Teacher extends Member{

    private String department;

    public Teacher(int id, String name, String department){
        super(id,name,"Teacher",5);
        setDepartment(department);
    }

    public void setDepartment(String department) {
        if (department != null && !department.isBlank()) {
            this.department = department;
        }
        else {
            System.out.println("Can't be blank.");
        }
    }

    @Override
    public String getExtraDetail() {
        return "Department: "+department;
    }


}
