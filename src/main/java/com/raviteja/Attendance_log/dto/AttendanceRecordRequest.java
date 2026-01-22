<<<<<<< HEAD
package com.raviteja.Attendance_log.dto;
import com.raviteja.Attendance_log.model.AttendanceStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class AttendanceRecordRequest {
    //this class represents the client input
    // it deals with the validation of the incoming data.
    //used inside @RequestBody in controller
    @NotBlank //ensures that string is not empty
    private String studentName;
    @NotNull
    private LocalDate date;
    @NotNull
    private AttendanceStatus status;
    //getter methods
    public String getStudentName(){return studentName;}
    public LocalDate getDate(){return date;}
    public AttendanceStatus getStatus(){return status;}
    //setters
    public void setStudentName(String studentName){this.studentName=studentName;}
    public void setDate(LocalDate date){this.date=date;}
    public void setStatus(AttendanceStatus status){this.status=status;}


}
=======
package com.raviteja.Attendance_log.dto;
import com.raviteja.Attendance_log.model.AttendanceStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class AttendanceRecordRequest {
    //this class represents the client input
    // it deals with the validation of the incoming data.
    //used inside @RequestBody in controller
    @NotBlank //ensures that string is not empty
    private String studentName;
    @NotNull
    private LocalDate date;
    @NotNull
    private AttendanceStatus status;
    //getter methods
    public String getStudentName(){return studentName;}
    public LocalDate getDate(){return date;}
    public AttendanceStatus getStatus(){return status;}
    //setters
    public void setStudentName(String studentName){this.studentName=studentName;}
    public void setDate(LocalDate date){this.date=date;}
    public void setStatus(AttendanceStatus status){this.status=status;}


}
>>>>>>> 7f31553faadaa61bb7b24fc3ba761a825dd2d2c0
