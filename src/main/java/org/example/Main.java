package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private int studentID;
    private String studentName;
    private String studentAddress;
    public int getStudentID(){
        return studentID;
    }
    public void setStudentID(int studentID){
        this.studentID=studentID;
    }
    public String getStudentName(){
        return studentName;
    }
    public void setStudentName(String studentName){
        this.studentName=studentName;
    }
    public String getStudentAddress(){
        return studentAddress;
    }

    public void setStudentAddress(String studentAddress) {
        this.studentAddress = studentAddress;
    }
    public Main(int studentID, String studentName, String studentAddress) {
        super();  // optional
        this.studentID = studentID;
        this.studentName = studentName;
        this.studentAddress = studentAddress;
    }
    public String toString(){
        return "Main[StringID="+ studentID + ",studentName=" + studentName +",studentAddress=" + studentAddress +"]";
    }
}
