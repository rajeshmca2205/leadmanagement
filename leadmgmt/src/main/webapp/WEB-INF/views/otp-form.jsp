<!DOCTYPE html>
<html lang="en" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>OTP Verification</title>

    <style>
        body {
            margin: 0;
            padding: 0;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            background: linear-gradient(135deg, #667eea, #764ba2);
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .container {
            background: #ffffff;
            padding: 35px;
            border-radius: 12px;
            width: 360px;
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2);
        }

        .container h2 {
            text-align: center;
            margin-bottom: 25px;
            color: #333;
        }

        .error-msg {
            text-align: center;
            margin-bottom: 15px;
            color: red;
            font-size: 14px;
        }

        .form-group {
            margin-bottom: 20px;
        }

        .form-group input {
            width: 100%;
            padding: 12px;
            font-size: 15px;
            border-radius: 8px;
            border: 1px solid #ccc;
            outline: none;
            transition: border 0.3s;
        }

        .form-group input:focus {
            border-color: #667eea;
        }

        .btn {
            width: 100%;
            padding: 12px;
            border: none;
            border-radius: 8px;
            background: #667eea;
            color: #fff;
            font-size: 16px;
            cursor: pointer;
            transition: background 0.3s;
        }

        .btn:hover {
            background: #5a67d8;
        }

        .note {
            text-align: center;
            margin-top: 15px;
            font-size: 13px;
            color: #777;
        }
    </style>
</head>

<body>

<div class="container">
    <h2>OTP Verification</h2>

    <!-- Display Error Message -->
    <p class="error-msg" th:if="${error}" th:text="${error}"></p>

    <form th:action="@{/verify-otp}" method="post">
        <input type="hidden" name="mobileNumber" th:value="${mobileNumber}" />

        <div class="form-group">
            <input type="text" name="otp" placeholder="Enter OTP" pattern="[0-9]{6}" required />
        </div>

        <button type="submit" class="btn">Verify OTP</button>
    </form>

    <div class="note">
        Please enter the 6-digit OTP sent to your mobile
    </div>
</div>

</body>
</html>

