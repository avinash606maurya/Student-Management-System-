// Function to show/hide sections
function showSection(sectionId) {
    const sections = document.querySelectorAll('.section');
    sections.forEach(section => section.classList.remove('active'));
    document.getElementById(sectionId).classList.add('active');
    if (sectionId === 'viewStudents') {
        loadStudents();
    }
}

// Load all students for view
async function loadStudents() {
    try {
        const response = await fetch('/api/students');
        const students = await response.json();
        const tbody = document.getElementById('studentsTableBody');
        tbody.innerHTML = students.map(s => `<tr><td>${s.id}</td><td>${s.name}</td><td>${s.rollNo}</td><td>${s.fatherName}</td><td>${s.gender}</td><td>${s.city}</td><td>${s.dob}</td></tr>`).join('');
    } catch (error) {
        console.error('Error loading students:', error);
    }
}

// Filter table
function filterTable() {
    const filter = document.getElementById('search').value.toLowerCase();
    const rows = document.querySelectorAll('#studentsTableBody tr');
    rows.forEach(row => {
        const text = row.textContent.toLowerCase();
        row.style.display = text.includes(filter) ? '' : 'none';
    });
}

// Add Student
document.getElementById('addStudentForm').addEventListener('submit', async function(event) {
    event.preventDefault();
    const formData = new FormData(event.target);
    const response = await fetch('/api/students/add', {
        method: 'POST',
        body: new URLSearchParams(formData)
    });
    const message = await response.text();
    document.getElementById('addStudentMessage').textContent = message;
    document.getElementById('addStudentMessage').style.color = response.ok ? 'green' : 'red';
    if (response.ok) event.target.reset();
});

// Load student for update
async function loadStudentForUpdate() {
    const rollNo = document.getElementById('updateRollNo').value;
    try {
        const response = await fetch(`/api/students/${rollNo}`);
        if (response.ok) {
            const student = await response.json();
            document.getElementById('updateName').value = student.name;
            document.getElementById('updateFatherName').value = student.fatherName;
            document.getElementById('updateGender').value = student.gender;
            document.getElementById('updateCity').value = student.city;
            document.getElementById('updateDob').value = student.dob;
        } else {
            alert('Student not found!');
        }
    } catch (error) {
        console.error('Error loading student:', error);
    }
}

// Update Student
document.getElementById('updateStudentForm').addEventListener('submit', async function(event) {
    event.preventDefault();
    const rollNo = document.getElementById('updateRollNo').value;
    const formData = new FormData(event.target);
    formData.delete('updateRollNo'); // Remove rollNo from form data
    const response = await fetch(`/api/students/update/${rollNo}`, {
        method: 'PUT',
        body: new URLSearchParams(formData)
    });
    const message = await response.text();
    document.getElementById('updateStudentMessage').textContent = message;
    document.getElementById('updateStudentMessage').style.color = response.ok ? 'green' : 'red';
    if (response.ok) loadStudents(); // Refresh table
});

// Delete Student
document.getElementById('deleteStudentForm').addEventListener('submit', async function(event) {
    event.preventDefault();
    const rollNo = document.getElementById('deleteRollNo').value;
    if (confirm('Are you sure you want to delete this student?')) {
        const response = await fetch(`/api/students/delete/${rollNo}`, {
            method: 'DELETE'
        });
        const message = await response.text();
        document.getElementById('deleteStudentMessage').textContent = message;
        document.getElementById('deleteStudentMessage').style.color = response.ok ? 'green' : 'red';
        if (response.ok) loadStudents(); // Refresh table
    }
});

// Initially show the first section
showSection('addStudent');