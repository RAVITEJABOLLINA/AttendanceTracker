<<<<<<< HEAD
package com.raviteja.Attendance_log.service;
import com.raviteja.Attendance_log.dto.AttendanceRecordRequest;
import com.raviteja.Attendance_log.dto.AttendanceRecordResponse;
import com.raviteja.Attendance_log.dto.AttendanceRecordMapper;
import com.raviteja.Attendance_log.exception.ResourceNotFoundException;
import com.raviteja.Attendance_log.model.AttendanceRecord;
import com.raviteja.Attendance_log.repository.AttendanceRecordRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import static com.raviteja.Attendance_log.dto.AttendanceRecordMapper.toEntity;
import static com.raviteja.Attendance_log.dto.AttendanceRecordMapper.toResponse;

@Service
public class AttendanceRecordService
{
    private final AttendanceRecordRepository repository;
    //parametrised constructor
    public AttendanceRecordService(AttendanceRecordRepository repository)
    {
        this.repository=repository;
    }
    // in service layer dto are converted to entities
    // create a new Attendance record
    public AttendanceRecordResponse  createRecord (AttendanceRecordRequest request)
    {
       AttendanceRecord entity = toEntity(request);
       AttendanceRecord saved = repository.save(entity);
       return toResponse(saved);

    }
    // return all the attendance records
    public List<AttendanceRecordResponse>getAll()
    {
        return repository.findAll()
                .stream()
                .map(AttendanceRecordMapper::toResponse)

            .collect(Collectors.toList());
    }
    // returning based on the id.RecordNotFound exception if the id is not found
    public AttendanceRecordResponse getRecordById(Long id) throws ResourceNotFoundException {
       AttendanceRecord record = repository.findById(id)
               .orElseThrow(()->new ResourceNotFoundException("No record found for the id : "));
         return toResponse(record);
    }
    // record finding by the date
    public List<AttendanceRecordResponse> getRecordsByDate(LocalDate date)
    {
        List<AttendanceRecord> list = repository.findByDate(date);
        return list.stream()
                .map(AttendanceRecordMapper::toResponse)
                .collect(Collectors.toList());
    }
    //filtering by name (case-insensitive)
    public List<AttendanceRecordResponse> getRecordsByStudentName(String studentName)
    {
        List<AttendanceRecord> list =repository.findByStudentNameIgnoreCase(studentName);
        return list
                .stream()
                .map(AttendanceRecordMapper::toResponse)

                .collect(Collectors.toList());
    }
    // updating an existing record by id with the data from requestDTO
    public AttendanceRecordResponse updateRecord(Long id,AttendanceRecordRequest request) throws ResourceNotFoundException
    {
    AttendanceRecord existing = repository.findById(id)
            .orElseThrow(()-> new ResourceNotFoundException("Attendance record not found with the id : "+id));
   // updating fields
        AttendanceRecordMapper.updateEntity(existing,request);
        AttendanceRecord updated = repository.save(existing);
        return toResponse(updated);


    }
    // delete a record by ID
    public void deleteRecord(Long id) throws ResourceNotFoundException
    {
        if(!repository.existsById(id))
        {
            throw new ResourceNotFoundException("Attendance record not found with the id : "+id);
        }
        repository.deleteById(id);
    }

}
=======
package com.raviteja.Attendance_log.service;
import com.raviteja.Attendance_log.dto.AttendanceRecordRequest;
import com.raviteja.Attendance_log.dto.AttendanceRecordResponse;
import com.raviteja.Attendance_log.dto.AttendanceRecordMapper;
import com.raviteja.Attendance_log.exception.ResourceNotFoundException;
import com.raviteja.Attendance_log.model.AttendanceRecord;
import com.raviteja.Attendance_log.repository.AttendanceRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttendanceRecordService
{
    private final AttendanceRecordRepository repository;
    //parametrised constructor
    public AttendanceRecordService(AttendanceRecordRepository repository)
    {
        this.repository=repository;
    }
    // in service layer dto are converted to entities
    // create a new Attendance record
    public AttendanceRecordResponse  createRecord (AttendanceRecordRequest request)
    {
       AttendanceRecord entity = toEntity(request);
       AttendanceRecord saved = repository.save(entity);
       return toResponse(saved);

    }
    // return all the attendance records
    public List<AttendanceRecordResponse>getAll()
    {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    // returning based on the id.RecordNotFound exception if the id is not found
    public AttendanceRecord getRecordById(Long id){
       AttendanceRecord record = repository.findById(id)
               .orElseThrow(()->new ResourceNotFoundException("No record found for the id : "+id));
         return toResponse(record);
    }
    // record finding by the date
    public List<AttendanceRecordResponse> getRecordsByDate(LocalDate date)
    {
        List<AttendanceRecord> list = repository.findByDate(date);
        return list.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    //filtering by name (case-insensitive)
    public List<AttendanceRecordResponse> getRecordsByStudentName(String studentName)
    {
        List<AttendanceRecord> list =repository.findByStudentNameIgnoreCase(studentName);
        return list
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    // updating an existing record by id with the data from requestDTO
    public AttendanceRecordResponse updateRecord(Long id,AttendanceRecordRequest request)
    {
    AttendanceRecord existing = repository.findById(id)
            .orElseThrow(()-> new ResourceNotFoundException("Attendance record not found with the id : "+id));
   // updating fields
        AttendanceRecordMapper.updateEntity(existing,request);
        AttendanceRecord updated = repository.save(existing);
        return toResponse(updated);


    }
    // delete a record by ID
    public void deleteRecord(Long id)
    {
        if(!repository.existsById(id))
        {
            throw new ResourceNotFoundException("Attendance record not found with the id : "+id);
        }
        repository.deleteById(id);
    }

}
>>>>>>> 7f31553faadaa61bb7b24fc3ba761a825dd2d2c0
