package org.example.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Department")
public class Department implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int deptId;

    private String deptName;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Teacher> teacherList = new ArrayList<>();

    public Department() {
    }

    public Department(int deptId, String deptName) {
        this.deptId = deptId;
        this.deptName = deptName;
    }

    public Department(String deptName) {
        this.deptName = deptName;
    }

    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public List<Teacher> getTeacherList() {
        return teacherList;
    }

    public void setTeacherList(List<Teacher> teacherList) {
        this.teacherList.clear();
        if (teacherList == null) {
            return;
        }

        for (Teacher teacher : teacherList) {
            addTeacher(teacher);
        }
    }

    public void addTeacher(Teacher teacher) {
        if (teacher == null) {
            return;
        }

        if (!teacherList.contains(teacher)) {
            teacherList.add(teacher);
        }
        teacher.setDepartmentInternal(this);
    }

    public void removeTeacher(Teacher teacher) {
        if (teacher == null) {
            return;
        }

        if (teacherList.remove(teacher)) {
            teacher.setDepartmentInternal(null);
        }
    }
}

