import os
from docx import Document
from docx.shared import Inches, Pt
from docx.enum.text import WD_ALIGN_PARAGRAPH

doc = Document()
doc.add_heading('Student-Course Management System', 0)

# Intro
p = doc.add_paragraph('This report presents the implementation of a Spring Boot application managing Students and Courses. ')
p.add_run('Github URL: https://github.com/Rushabh-Savla/student-course-management').bold = True

doc.add_heading('1. Entity Relationship Design', level=1)
doc.add_paragraph('The application uses two main entities: Student and Course. They have a Many-To-Many relationship, represented by a join table student_course.')
doc.add_paragraph('Student Entity (@Entity): Contains attributes such as studentId, firstName, lastName, email, and age.')
doc.add_paragraph('Course Entity (@Entity): Contains attributes such as courseId, courseCode, courseName, credits, description, instructor, maxStudents, and semester.')
doc.add_paragraph('Relationship: A @ManyToMany annotation is used on the courses collection in the Student entity. This automatically creates and manages the intermediate student_course table, maintaining referential integrity.')

doc.add_heading('2. Implementation Details & Screenshots', level=1)

doc.add_heading('2.1 Read Operation (List & Custom Query Inner Join)', level=2)
doc.add_paragraph('The application uses JpaRepository to fetch data. A custom query method with an INNER JOIN was implemented using JPQL to fetch a combined view of enrollments.')
doc.add_paragraph('Repository Custom Query:')
doc.add_paragraph('@Query("SELECT new com.sga.entity.StudentCourseDTO(s.studentId, s.firstName, s.lastName, c.courseCode, c.courseName) " +\n'
                  '       "FROM Student s JOIN s.courses c")\n'
                  'List<StudentCourseDTO> findStudentCourseDetails();', style='Intense Quote')
if os.path.exists('screenshot_list.png'):
    doc.add_picture('screenshot_list.png', width=Inches(6.0))
if os.path.exists('screenshot_enrollments.png'):
    doc.add_picture('screenshot_enrollments.png', width=Inches(6.0))

doc.add_heading('2.2 Create Operation', level=2)
doc.add_paragraph('Forms in JSP are bound to the Student/Course models. Submission is handled by the controller using @ModelAttribute, saving the new entities via the service layer. Exceptions such as duplicate emails or validation violations are caught and displayed to the user.')
if os.path.exists('screenshot_create.png'):
    doc.add_picture('screenshot_create.png', width=Inches(6.0))

doc.add_heading('2.3 Update Operation', level=2)
doc.add_paragraph('Updating reuses the form structure. It populates existing details and upon submission, overwrites the specific record using the same save() operation in JPA (which performs a merge).')
if os.path.exists('screenshot_edit.png'):
    doc.add_picture('screenshot_edit.png', width=Inches(6.0))

doc.add_heading('3. Challenges Faced & Solutions', level=1)
p1 = doc.add_paragraph()
p1.add_run('Challenge 1: Handling the Many-To-Many relationship logic.').bold = True
doc.add_paragraph('Solution: Careful management of the collections within the @Entity classes was required. Ensuring that the Hibernate @JoinTable was properly mapped allowed JPA to handle the underlying bridging table automatically without manual SQL inserts.')
p2 = doc.add_paragraph()
p2.add_run('Challenge 2: View and Model Binding with JSP.').bold = True
doc.add_paragraph('Solution: Leveraging Spring MVCs Model attributes allowed seamless data transfer. JSTL was utilized in the JSP files to iterate over lists and display dynamic properties securely.')
p3 = doc.add_paragraph()
p3.add_run('Challenge 3: Custom Inner Join Projection.').bold = True
doc.add_paragraph('Solution: Instead of returning Object[] arrays, a custom Data Transfer Object (StudentCourseDTO) was created. A JPQL constructor expression was then used in the @Query annotation to cleanly instantiate DTOs from the inner join result.')

doc.save('Project_Report.docx')
print('Word document Project_Report.docx created successfully!')
