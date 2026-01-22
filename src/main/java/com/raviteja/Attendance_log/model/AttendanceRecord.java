<<<<<<< HEAD
package com.raviteja.Attendance_log.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
@Table(name = "attendance_records")
public class AttendanceRecord
{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String studentName;
    @Column(nullable=false)
    private LocalDate date;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private AttendanceStatus status;
    public AttendanceRecord()
    {
        //default constructor
    }
    public AttendanceRecord(String studentName , LocalDate date ,AttendanceStatus status)
    {
        this.studentName = studentName;
        this.date=date;
        this.status=status;

    }
    //getters
    public Long getId()
    {
        return id;
    }
    public String getStudentName()
    {
        return studentName;
    }
    public LocalDate getDate()
    {
        return date;
    }
    public AttendanceStatus getStatus()
    {
        return status;
    }
    //Setters
    public void setId(Long id)
    {
        this.id=id;
    }
    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }
    public void setDate(LocalDate date)
    {
        this.date = date;
    }
    public void setStatus(AttendanceStatus status)
    {
        this.status =status;
    }
=======
package com.raviteja.Attendance_log.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
@Table(name = "attendance_records")
public class AttendanceRecord
{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String studentName;
    @Column(nullable=false)
    private LocalDate date;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private AttendanceStatus status;
    public AttendanceRecord()
    {
        //default constructor
    }
    public AttendanceRecord(String studentName , LocalDate date ,AttendanceStatus status)
    {
        this.studentName = studentName;
        this.date=date;
        this.status=status;

    }
    //getters
    public Long getId()
    {
        return id;
    }
    public String getStudentName()
    {
        return studentName;
    }
    public LocalDate getDate()
    {
        return date;
    }
    public AttendanceStatus getStatus()
    {
        return status;
    }
    //Setters
    public void setId(Long id)
    {
        this.id=id;
    }
    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }
    public void setDate(LocalDate date)
    {
        this.date = date;
    }
    public void setStatus(AttendanceStatus status)
    {
        this.status =status;
    }
>>>>>>> 7f31553faadaa61bb7b24fc3ba761a825dd2d2c0
}