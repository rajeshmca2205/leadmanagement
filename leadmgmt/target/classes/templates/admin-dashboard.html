<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Admin Dashboard</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 8px; border: 1px solid #ccc; text-align: center; }
        th { background: #f2f2f2; }
        select { padding: 4px; }
        button { padding: 4px 8px; }
        
         .card {
            border: 1px solid #ddd;
            padding: 20px;
            margin: 10px;
            width: 250px;
            display: inline-block;
            text-align: center;
            border-radius: 8px;
        }
        .alert {
            color: red;
            font-weight: bold;
        }
    </style>
</head>
<body>

<h2>🛠 Admin Dashboard – Form Submissions</h2>
<div class="card">
    <h3>Leads (Last 1 Hour)</h3>
    <p th:text="${leadsLastHour}">0</p>
</div>

<div class="card alert">
    <h3>Errors (Last 1 Hour)</h3>
    <p th:text="${errorsLastHour}">0</p>
</div>
<!-- Filter -->
<form method="get" action="/admin/dashboard">
    <label>Filter by Status:</label>
    <select name="status" onchange="this.form.submit()">
        <option value="">All</option>
        <option value="NEW" th:selected="${selectedStatus=='NEW'}">New</option>
        <option value="CONTACTED" th:selected="${selectedStatus=='CONTACTED'}">Contacted</option>
        <option value="CLOSED" th:selected="${selectedStatus=='CLOSED'}">Closed</option>
    </select>
</form>

<br>

<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Phone</th>
        <th>Category</th>
        <th>Status</th>
        <th>Update Status</th>
    </tr>
    </thead>

    <tbody>
    <tr th:each="form : ${forms}">
        <td th:text="${form.id}"></td>
        <td th:text="${form.name}"></td>
        <td th:text="${form.email}"></td>
        <td th:text="${form.phone}"></td>
        <td th:text="${form.category}"></td>
        <td th:text="${form.status}"></td>

        <td>
            <form method="post" action="/admin/update-status">
                <input type="hidden" name="id" th:value="${form.id}" />
                <select name="status">
                    <option value="NEW">NEW</option>
                    <option value="CONTACTED">CONTACTED</option>
                    <option value="CLOSED">CLOSED</option>
                </select>
                <button type="submit">Update</button>
            </form>
        </td>
    </tr>
    </tbody>
</table>

</body>
</html>
