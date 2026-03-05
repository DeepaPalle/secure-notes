<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>SecureNotes - Login</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>

<div class="auth-wrap">
  <div class="card auth-card">
    <div class="card-body">

      <div class="auth-header">
        <h1 class="auth-title">Welcome back</h1>
        <p class="auth-sub">Login to access your secure notes</p>
      </div>

      <%
        String err = (String) request.getAttribute("error");
        if (err != null) {
      %>
        <div class="error"><%= err %></div>
      <%
        }
      %>

      <form method="post" action="${pageContext.request.contextPath}/login">
        <label class="small">Email</label><br>
        <input class="input" type="email" name="email" placeholder="you@example.com" required>
        <br><br>

        <label class="small">Password</label><br>
        <input class="input" type="password" name="password" placeholder="••••••••" required>
        <br><br>

        <button class="btn btn-primary" type="submit" style="width:100%;">Login</button>
      </form>

      <div class="auth-footer">
        New here?
        <a href="${pageContext.request.contextPath}/register">Create account</a>
      </div>

    </div>
  </div>
</div>

</body>
</html>