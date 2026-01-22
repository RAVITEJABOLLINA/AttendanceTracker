<<<<<<< HEAD
package com.raviteja.Attendance_log.repository;
import com.raviteja.Attendance_log.model.AttendanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 import java.time.LocalDate;
 import java.util.List;
@Repository
public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord,Long> {
    //Finding record based no a specific date
    List<AttendanceRecord> findByDate(LocalDate date);
    //finding record based on the student name(Case in-sensitive)
    List<AttendanceRecord> findByStudentNameIgnoreCase(String studentName);




}
=======
package com.raviteja.Attendance_log.repository;
import com.raviteja.Attendance_log.model.AttendanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 import java.time.LocalDate;
 import java.util.List;
@Repository
public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord,Long> {
    //Finding record based no a specific date
    List<AttendanceRecord> findByDate(LocalDate date);
    //finding record based on the student name(Case in-sensitive)
    List<AttendanceRecord> findByStudentNameIgnoreCase(String studentName);




}
>>>>>>> 7f31553faadaa61bb7b24fc3ba761a825dd2d2c0
