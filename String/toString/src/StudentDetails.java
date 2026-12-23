public class StudentDetails {
    String name;
    int roll;
    String dept;
    double cgpa;

    public StudentDetails(String name, int roll, String dept, double cgpa) {
        this.name = name;
        this.roll = roll;
        this.dept = dept;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StudentDetails{");
        sb.append("name='").append(name).append('\'');
        sb.append(", roll=").append(roll);
        sb.append(", dept='").append(dept).append('\'');
        sb.append(", cgpa=").append(cgpa);
        sb.append('}');
        return sb.toString();
    }

    static void main(String[] args) {
        StudentDetails srabon = new StudentDetails("Srabon", 03, "CSE", 4.00);

        System.out.println(srabon);
    }
}
