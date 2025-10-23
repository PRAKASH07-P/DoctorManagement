package com.tekpyramid.BookMyDoctor.Service.Doctor;

import com.tekpyramid.BookMyDoctor.Dto.AppointmentDto;
import com.tekpyramid.BookMyDoctor.Dto.DoctorDto;
import com.tekpyramid.BookMyDoctor.Dto.LeaveReqDto;
import com.tekpyramid.BookMyDoctor.Entity.Appointment;
import com.tekpyramid.BookMyDoctor.Entity.Doctor;
import com.tekpyramid.BookMyDoctor.Entity.LeaveRequest;
import com.tekpyramid.BookMyDoctor.Entity.Role;
import com.tekpyramid.BookMyDoctor.Repository.DoctorRepository;
import com.tekpyramid.BookMyDoctor.Repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    private final RoleRepository roleRepository;

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public String saveDoctor(Doctor doctors) {
        Doctor doctor = Doctor.builder().doctorName(doctors.getDoctorName()).specialization(doctors.getSpecialization()).phone(doctors.getPhone()).email(doctors.getEmail()).password(doctors.getPassword()).rating(doctors.getRating()).appointments(new ArrayList<>()).leaveRequestLists(new ArrayList<>()).build();


        Doctor savedDoctor = doctorRepository.save(doctor);


        DoctorDto savedDoctorDto = new DoctorDto();
        savedDoctorDto.setDoctorName(savedDoctor.getDoctorName());
        savedDoctorDto.setSpecialization(savedDoctor.getSpecialization());
        savedDoctorDto.setRating(savedDoctor.getRating());


        List<AppointmentDto> appointmentDtos = new ArrayList<>();
        if (savedDoctor.getAppointments() != null) {
            for (Appointment appointment : savedDoctor.getAppointments()) {
                AppointmentDto dto = new AppointmentDto();
                dto.setAppointmentId(appointment.getAppointmentId());
                dto.setPatientName(appointment.getPatient() != null ? appointment.getPatient().getName() : null);

                dto.setTime(appointment.getTime() != null ? appointment.getTime().toString() : null);
                appointmentDtos.add(dto);
            }
        }
        savedDoctorDto.setAppointments(appointmentDtos);

        List<LeaveReqDto> leaveReqDtos = new ArrayList<>();
        if (savedDoctor.getLeaveRequestLists() != null) {
            for (LeaveRequest leave : savedDoctor.getLeaveRequestLists()) {
                LeaveReqDto dto = new LeaveReqDto();
                dto.setLeaveId(leave.getLeaveId());
                dto.setStartDate(leave.getStartDate() != null ? leave.getStartDate().toString() : null);
                dto.setEndDate(leave.getEndDate() != null ? leave.getEndDate().toString() : null);
                dto.setReason(leave.getReason());
                dto.setStatus(leave.getStatus());
                leaveReqDtos.add(dto);
            }
        }
        savedDoctorDto.setLeaveRequests(leaveReqDtos);

        return "Doctor added successfully";
    }

    @Override
    public String signup(Doctor doctor) {

        Optional<Doctor> existingDoctor = doctorRepository.findByEmail(doctor.getEmail());
        if (existingDoctor.isPresent()) {
            return "Email already registered!";
        }

        // Default role = DOCTOR
        Role role = roleRepository.findByRoleName("DOCTOR");
        if (role == null) {
            role = Role.builder().roleName("DOCTOR").build();
            role = roleRepository.save(role);
        }

        doctor.setRole(role);
        doctorRepository.save(doctor);
        return "Doctor signup successful!";
    }

    @Override
    public boolean login(String email, String password) {
        Optional<Doctor> doctorOpt = doctorRepository.findByEmail(email);
        return doctorOpt.isPresent() && doctorOpt.get().getPassword().equals(password);
    }

//    @Override
//    public Optional<Doctor> getDoctorByEmail(String email) {
//        return doctorRepository.findByEmail(email);
//    }

    @Override
    public Optional<Doctor> getDoctorByEmail(String email) {
        return doctorRepository.findByEmail(email);
    }


}

