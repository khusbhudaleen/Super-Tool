<!DOCTYPE html>
<html>
<head>
    <title>Job Portal</title>
    <style>
        body { font-family: sans-serif; padding: 20px; }
        .job-card { border: 1px solid #ccc; padding: 15px; margin-bottom: 10px; border-radius: 5px; }
        .salary { color: green; font-weight: bold; }
        a { text-decoration: none; background: #007BFF; color: white; padding: 5px 10px; border-radius: 3px; }
    </style>
</head>
<body>
    <h1>Job Portal Home</h1>
    <a href="/register">Register / Login</a>
    <a href="/dashboard">Go to Dashboard (User Area)</a>
    
    <h2>Available Jobs</h2>
    <div th:each="job : ${jobs}">
        <div class="job-card">
            <h3 th:text="${job.title}">Title</h3>
            <p th:text="${job.company}">Company</p>
            <p th:text="${job.description}">Description</p>
            <p class="salary">Salary: $<span th:text="${job.salary}">0</span></p>
        </div>
    </div>
</body>
</html>