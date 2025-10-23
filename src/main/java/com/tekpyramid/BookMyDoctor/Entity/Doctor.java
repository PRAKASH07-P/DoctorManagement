package com.tekpyramid.BookMyDoctor.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@Builder
@Entity
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "doctor_id")
    private int doctorId;
    @Column(name = "doctor_name")
    private String doctorName;
    @Column(name = "specialist")
    private String specialization;
    @Column(name = "email")
    private String email;
    @Column(name = "password")
    private String password;
    @Column(name = "phone")
    private long phone;
    @Column(name = "rating")
    private double rating;

    @ManyToOne
    @JoinColumn(name = "role_name")
    private Role role;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    List<Appointment> appointments;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    List<LeaveRequest>leaveRequestLists;
}
