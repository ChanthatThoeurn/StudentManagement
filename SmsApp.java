package co.istad.sms;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import static co.istad.sms.StudentDatabase.*;

public class SmsApp {
    public static void main(String[] args) {

        StudentDatabase studentDb = new StudentDatabase();


        do {
            System.out.println("--------------");
            System.out.println(DisplayUtil.MENU);

            Integer menuNo = InputUtil.getInteger("Enter menu no: ");

            switch (menuNo) {
                case 1 -> {
                    DisplayUtil.print("Student List");
                    Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);
                    table.addCell("ID");
                    table.addCell("NAME");
                    table.addCell("GENDER");
                    table.addCell("SCORE");
                    for (Student student : studentDb.getStudentsDesc()) {
                        table.addCell(student.getId().toString());
                        table.addCell(student.getName());
                        table.addCell(student.getGender());
                        table.addCell(student.getScore().toString());
                    }
                    DisplayUtil.print(table.render());
                }
                case 2 -> {
                    DisplayUtil.print("Search student by ID, NAME, GENDER, SCORE");
                    boolean back = false;
                    while (!back) {
                        System.out.println("\n===== SEARCH MENU =====");
                        System.out.println("1. Search by ID");
                        System.out.println("2. Search by Name");
                        System.out.println("3. Search by Gender");
                        System.out.println("4. Search by Minimum Score");
                        System.out.println("0. Exit");
                        System.out.print("option > ");
                        int op = InputUtil.getInteger("Input option :");
                        switch (op) {
                            case 1 -> {
                                int id = InputUtil.getInteger("Enter ID:");
                                studentDb.searchById(id);
                            }
                            case 2 -> {
                                String name = InputUtil.getText("Enter Name: ");
                                studentDb.searchByName(name);
                            }
                            case 3 -> {
                                String gender = InputUtil.getText("Enter Gender (M/F):");
                                studentDb.searchByGender(gender);
                            }
                            case 4 -> {
                                double score = InputUtil.getDouble("Enter Min Score: ");
                                studentDb.searchByScore(score);
                            }
                            case 0 -> back = true;
                            default -> throw new IllegalStateException();
                        }
                    }
                }
                case 3 -> {
                    DisplayUtil.print("Add new student");
                    String name = InputUtil.getText("Enter name: ");
                    String gender = InputUtil.getText("Enter gender: ");
                    Double score = InputUtil.getDouble("Enter score: ");
                    Student newStudent = new Student(name, gender, score);
                    studentDb.addStudent(newStudent);
                    DisplayUtil.showSuccessMsg("Student added");
                }
                case 4 -> {
                    System.out.println("Update student by ID");
                    int id = InputUtil.getInteger("Enter ID to update: ");
                    String name = InputUtil.getText("New name: ");
                    String gender = InputUtil.getText("New gender: ");
                    Double score = InputUtil.getDouble("New score: ");

                    studentDb.updateStudent(id, name, gender, score);

                }
                case 5 -> {
                    System.out.println("Delete student by ID");
                    DisplayUtil.print("Delete Student");
                    int id = InputUtil.getInteger("Enter ID: ");
                    studentDb.deleteStudent(id);
                }
                case 0 -> System.exit(0);
                default -> throw new IllegalStateException();
            }
        } while (true);

    }
}
