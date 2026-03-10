package com.sara.backend.course_api.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "enrollments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Enrollment {

    @Id
    @Column(name = "idEnrollment")
    private int id;

    @Column(name = "idUser")
    private int userId;

    @Column(name = "idCourse")
    private int courseId;

    @Column(name = "createdAt")
    private LocalDateTime createdAt;
    
}
