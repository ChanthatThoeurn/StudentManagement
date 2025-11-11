package co.istad.sms;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.ArrayList;
import java.util.List;

public class StudentDatabase {

    private final List<Student> students;

    public StudentDatabase() {
        students = new ArrayList<>();

        Student student1 = new Student();
        student1.setId(1);
        student1.setName("Dara");
        student1.setGender("Male");
        student1.setScore(90.99);

        Student student2 = new Student();
        student2.setId(2);
        student2.setName("Kanha");
        student2.setGender("Female");
        student2.setScore(95.99);

        students.add(student1);
        students.add(student2);
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Student> getStudentsDesc() {
        return students.reversed();
    }

    private Integer autoId() {
        return students.size() + 1;
    }

    public void addStudent(Student student) {
        student.setId(autoId());
        students.add(student);
    }
    // Search by ID
    public Student searchById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                DisplayUtil.print("✅ Student Found");

                Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);
                table.addCell("ID");
                table.addCell("NAME");
                table.addCell("GENDER");
                table.addCell("SCORE");

                table.addCell(String.valueOf(s.getId()));
                table.addCell(s.getName());
                table.addCell(s.getGender());
                table.addCell(String.valueOf(s.getScore()));

                DisplayUtil.print(table.render());

                return s;
            }
        }

        DisplayUtil.print("❌ Student Not Found!");
        return null;
    }

    // Search by Name
    public  Student searchByName(String name) {
        boolean found = false;
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                DisplayUtil.print("✅ Student Found");
                Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);
                table.addCell("ID");
                table.addCell("NAME");
                table.addCell("GENDER");
                table.addCell("SCORE");

                table.addCell(String.valueOf(s.getId()));
                table.addCell(s.getName());
                table.addCell(s.getGender());
                table.addCell(String.valueOf(s.getScore()));

                DisplayUtil.print(table.render());

                found = true;
            }
        }
        if (!found) System.out.println("Not found!");
        return null;
    }

    // Search by Gender
    public  Student searchByGender(String gender) {
        boolean found = false;
        for (Student s : students) {
            if (s.getGender().equalsIgnoreCase(gender)) {
                Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);
                table.addCell("ID");
                table.addCell("NAME");
                table.addCell("GENDER");
                table.addCell("SCORE");
                for (Student student : students) {
                    table.addCell(student.getId().toString());
                    table.addCell(student.getName());
                    table.addCell(student.getGender());
                    table.addCell(student.getScore().toString());
                }
                DisplayUtil.print(table.render());
                found = true;
            }
        }
        if (!found) System.out.println("Not found!");
        return null;
    }

    // Search by Score >= score
    public  Student searchByScore(double score) {
        boolean found = false;
        for (Student s : students) {
            if (s.getScore() >= score) {
                DisplayUtil.print("✅ Student Found");

                Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);
                table.addCell("ID");
                table.addCell("NAME");
                table.addCell("GENDER");
                table.addCell("SCORE");

                table.addCell(String.valueOf(s.getId()));
                table.addCell(s.getName());
                table.addCell(s.getGender());
                table.addCell(String.valueOf(s.getScore()));

                DisplayUtil.print(table.render());

                found = true;
            }
        }
        if (!found) System.out.println("No student found with score >= " + score);
        return null;
    }

    // update student by id

    public boolean updateStudent(Integer id, String newName, String newGender, Double newScore) {
        for (Student s : students) {
            if (s.getId().equals(id)) {

                if (newName != null && !newName.isEmpty())
                    s.setName(newName);

                if (newGender != null && !newGender.isEmpty())
                    s.setGender(newGender);

                if (newScore != null)
                    s.setScore(newScore);

                DisplayUtil.showSuccessMsg("✅ Student updated!");
                return true;
            }
        }
        DisplayUtil.print("❌ Student Not Found!");
        return false;
    }

    // Deleted student by id

    public boolean deleteStudent(Integer id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                students.remove(s);
                DisplayUtil.showSuccessMsg("✅ Student deleted!");
                return true;
            }
        }
        DisplayUtil.print("❌ Student Not Found!");
        return false;
    }

}
