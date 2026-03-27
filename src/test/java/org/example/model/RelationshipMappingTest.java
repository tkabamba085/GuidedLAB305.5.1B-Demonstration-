package org.example.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RelationshipMappingTest {

    @Test
    void teacherShouldDeclareManyToOneRelationship() throws NoSuchFieldException {
        Field departmentField = Teacher.class.getDeclaredField("department");

        ManyToOne manyToOne = departmentField.getAnnotation(ManyToOne.class);
        JoinColumn joinColumn = departmentField.getAnnotation(JoinColumn.class);

        assertNotNull(manyToOne);
        assertNotNull(joinColumn);
        assertEquals("department_deptId", joinColumn.name());
    }

    @Test
    void departmentShouldDeclareOneToManyRelationship() throws NoSuchFieldException {
        Field teacherListField = Department.class.getDeclaredField("teacherList");

        OneToMany oneToMany = teacherListField.getAnnotation(OneToMany.class);

        assertNotNull(oneToMany);
        assertEquals("department", oneToMany.mappedBy());
        assertEquals(List.of(CascadeType.ALL), List.of(oneToMany.cascade()));
    }

    @Test
    void addTeacherShouldKeepBothSidesInSync() {
        Department department = new Department("IT");
        Teacher teacher = new Teacher("1000", "MHaseeb");

        department.addTeacher(teacher);

        assertEquals(1, department.getTeacherList().size());
        assertEquals(department, teacher.getDepartment());
        assertTrue(department.getTeacherList().contains(teacher));
    }

    @Test
    void setDepartmentShouldMoveTeacherBetweenDepartments() {
        Department it = new Department("IT");
        Department hr = new Department("HR");
        Teacher teacher = new Teacher("3000", "James", it);

        teacher.setDepartment(hr);

        assertTrue(it.getTeacherList().isEmpty());
        assertEquals(1, hr.getTeacherList().size());
        assertEquals(hr, teacher.getDepartment());
    }

    @Test
    void removeTeacherShouldClearDepartmentReference() {
        Department department = new Department("Development");
        Teacher teacher = new Teacher("200", "Ali", department);

        department.removeTeacher(teacher);

        assertTrue(department.getTeacherList().isEmpty());
        assertNull(teacher.getDepartment());
    }
}

