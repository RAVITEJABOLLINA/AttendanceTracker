<<<<<<< HEAD
package com.raviteja.Attendance_log.dto;
 import com.raviteja.Attendance_log.model.AttendanceRecord;
 import com.raviteja.Attendance_log.model.AttendanceStatus;

public class AttendanceRecordMapper {

     public static AttendanceRecord toEntity(AttendanceRecordRequest request)
     {
         AttendanceRecord record  = new AttendanceRecord();
         record.setStudentName(request.getStudentName());
         record.setDate(request.getDate());
         record.setStatus(request.getStatus());
         return record;
     }
    public static AttendanceRecordResponse toResponse(AttendanceRecord record)
    {
        return new AttendanceRecordResponse(
                record.getId(),
                record.getStudentName(),
                record.getDate(),
                record.getStatus()
        );
    }
     public static void  updateEntity(AttendanceRecord record, AttendanceRecordRequest request)
     {
         record.setStudentName(request.getStudentName());
         record.setDate(request.getDate());
         record.setStatus(request.getStatus());
     }
}
=======
package com.raviteja.Attendance_log.dto;
 import com.raviteja.Attendance_log.model.AttendanceRecord;
 import com.raviteja.Attendance_log.model.AttendanceStatus;

public class AttendanceRecordMapper {
    public static AttendanceRecordResponse toResponse(AttendanceRecord record)
    {
        return new AttendanceRecordResponse(
                record.getId(),
                record.getStudentName(),
                record.getDate(),
                record.getStatus()
        );
    }
     public static AttendanceRecord toEntity(AttendanceRecordRequest request)
     {
         AttendanceRecord record  = new AttendanceRecord();
         record.setStudentName(request.getStudentName());
         record.setDate(request.getDate());
         record.setStatus(request.getStatus());
         return record;
     }
     public static void  updateEntity(AttendanceRecord record, AttendanceRecordRequest request)
     {
         record.setStudentName(request.getStudentName());
         record.setDate(request.getDate());
         record.setStatus(request.getStatus());
     }
}
>>>>>>> 7f31553faadaa61bb7b24fc3ba761a825dd2d2c0
