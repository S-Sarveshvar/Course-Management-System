function showCourses() {
    fetch("http://localhost:8080/courses")
    .then((response)=>response.json())
    .then((courses)=> {
        const dataTable = document.getElementById("courseTable")
        courses.forEach(course=>{
            var row = `<tr>
            <td>${course.courseId}</td>
            <td>${course.courseName}</td>
            <td>${course.trainer}</td>
            <td>${course.durationInWeeks}</td>
            </tr>`
            dataTable.innerHTML+=row;
        })
    })
}

function showStudents() {
    fetch("http://localhost:8080/courses/enrolled")
    .then((response)=>response.json())
    .then((students)=> {
        const dataTable = document.getElementById("studentTable")
        students.forEach(student=>{
            var row = `<tr>
            <td>${student.id}</td>
            <td>${student.name}</td>
            <td>${student.emailid}</td>
            <td>${student.courseName}</td>
            </tr>`
            dataTable.innerHTML+=row;
        })
    })
}