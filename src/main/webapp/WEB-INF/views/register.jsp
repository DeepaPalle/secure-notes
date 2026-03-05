<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>SecureNotes - Register</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>

<div class="auth-wrap">
  <div class="card auth-card">
    <div class="card-body">

      <div class="auth-header">
        <h1 class="auth-title">Create your account</h1>
        <p class="auth-sub">Start saving notes securely</p>
      </div>

      <%
        String err = (String) request.getAttribute("error");
        if (err != null) {
      %>
        <div class="error"><%= err %></div>
      <%
        }
      %>

      <form method="post" action="${pageContext.request.contextPath}/register">
        <label class="small">Name</label><br>
        <input class="input" name="name" placeholder="Your name" required>
        <br><br>

        <label class="small">Email</label><br>
        <input class="input" type="email" name="email" placeholder="you@example.com" required>
        <br><br>

        <label class="small">Password</label><br>
        <input class="input" type="password" name="password" minlength="6" placeholder="Min 6 characters" required>
        <br><br>

        <button class="btn btn-primary" type="submit" style="width:100%;">Create account</button>
      </form>

      <div class="auth-footer">
        Already have an account?
        <a href="${pageContext.request.contextPath}/login">Login</a>
      </div>

    </div>
  </div>
</div>

</body>
</html>