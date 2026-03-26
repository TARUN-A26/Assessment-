package jdbc;

public class Main1 {
    public static void main(String[] args) {

        jdbc  dao = new jdbc();

        
        boolean added = dao.addStudent(1, "Tarun", "Tarun1234@gmail.com");
        System.out.println("Added: " + added);

       
        dao.getAllStudents();

    
        dao.getStudentById(1);

        
        boolean updated = dao.updateStudentEmail(1, "Tarun1234@gmail.com");
        System.out.println("Updated: " + updated);

       
        boolean deleted = dao.deleteStudent(1);
        System.out.println("Deleted: " + deleted);
    }
}
