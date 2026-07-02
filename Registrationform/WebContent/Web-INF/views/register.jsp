<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Registration Form</title>
    <style>
        body { font-family: Arial; background: #f4f4f4; }
        form { width: 400px; margin: 60px auto; background: #fff; padding: 20px; border-radius: 6px; }
        input, textarea { width: 100%; padding: 8px; margin: 8px 0; }
        button { padding: 10px 15px; background: #007bff; color: white; border: none; border-radius: 4px; }
        button:hover { background: #0056b3; }
        .msg { color: green; }
    </style>
</head>
<body>
<form action="register" method="post">
    <h2>Register</h2>

    Name: <input type="text" name="name" required /><br/>
    Email: <input type="email" name="email" required /><br/>
    Phone No: <input type="number" name="phoneNo" required /><br/>
    Address: <textarea name="address" rows="3" required></textarea><br/>
    Password: <input type="password" name="password" required /><br/>

    <button type="submit">Register</button>

    <p class="msg">${message}</p>
</form>
</body>
</html>
