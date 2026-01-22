<<<<<<< HEAD
package com.raviteja.Attendance_log.dto;
import com.raviteja.Attendance_log.model.AttendanceStatus;
import java.time.LocalDate;


public class AttendanceRecordResponse {
    private Long id;
    private String studentName;
    private LocalDate date;
    private AttendanceStatus status;

    // default constructor
    public AttendanceRecordResponse() {
    }

    ;

    // parameterized constructor
    public AttendanceRecordResponse(Long id, String studentName, LocalDate date, AttendanceStatus status) {
        this.id = id;
        this.studentName = studentName;
        this.date = date;
        this.status = status;
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getStudentName() {
        return studentName;
    }

    public LocalDate getDate() {
        return date;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    //Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }


}

=======
package com.raviteja.Attendance_log.dto;
import com.raviteja.Attendance_log.model.AttendanceStatus;
import java.time.LocalDate;


public class AttendanceRecordResponse {
    private Long id;
    private String studentName;
    private LocalDate date;
    private AttendanceStatus status;

    // default constructor
    public AttendanceRecordResponse() {
    }

    ;

    // parameterized constructor
    public AttendanceRecordResponse(Long id, String studentName, LocalDate date, AttendanceStatus status) {
        this.id = id;
        this.studentName = studentName;
        this.date = date;
        this.status = status;
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getStudentName() {
        return studentName;
    }

    public LocalDate getDate() {
        return date;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    //Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }


}

>>>>>>> 7f31553faadaa61bb7b24fc3ba761a825dd2d2c0
