package org.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.io.Serial;
import java.io.Serializable;

@Entity
@Table(name = "Teacher")
public class Teacher implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int teacherId;

    private String salary;

    private String teacherName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_deptId")
    private Department department;

    public Teacher() {
    }

    public Teacher(int teacherId, String salary, String teacherName) {
        this.teacherId = teacherId;
        this.salary = salary;
        this.teacherName = teacherName;
    }

    public Teacher(String salary, String teacherName) {
        this.salary = salary;
        this.teacherName = teacherName;
    }

    public Teacher(String salary, String teacherName, Department department) {
        this(salary, teacherName);
        setDepartment(department);
    }

    public int getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        if (this.department == department) {
            return;
        }

        Department previousDepartment = this.department;
        this.department = department;

        if (previousDepartment != null) {
            previousDepartment.getTeacherList().remove(this);
        }

        if (department != null && !department.getTeacherList().contains(this)) {
            department.getTeacherList().add(this);
        }
    }

    void setDepartmentInternal(Department department) {
        this.department = department;
    }
}

