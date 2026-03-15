const API_URL = "http://localhost:8080/students";

function loadStudents(){

    fetch(API_URL)
    .then(response => response.json())
    .then(data => {

        const table = document.getElementById("studentTable");
        table.innerHTML = "";

        data.forEach(student => {

            const row = `
            <tr>
                <td>${student.id}</td>
                <td>${student.name}</td>
                <td>${student.email}</td>
                <td>${student.course}</td>
            </tr>
            `;

            table.innerHTML += row;

        });

    });

}

loadStudents();

document.getElementById("studentForm").addEventListener("submit", function(e){

    e.preventDefault();

    const student = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        course: document.getElementById("course").value,
        enrollmentDate: document.getElementById("enrollmentDate").value
    };

    fetch(API_URL,{
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify(student)
    })
    .then(response => response.json())
    .then(data => {

        loadStudents();
        document.getElementById("studentForm").reset();

    });

});