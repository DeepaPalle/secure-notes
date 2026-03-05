<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.app.model.Note, com.app.util.HtmlUtil" %>
<!DOCTYPE html>
<html>
<head>
  <title>SecureNotes - Edit</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>

<%
  Note note = (Note) request.getAttribute("note");
%>

<div class="container">

  <div class="topbar">
    <div class="brand">
      <h1 class="h1">Edit Note</h1>
      <span class="badge">Safe update</span>
    </div>
    <a class="btn" href="${pageContext.request.contextPath}/notes">← Back</a>
  </div>

  <div class="card">
    <div class="card-body">

      <form method="post" action="${pageContext.request.contextPath}/edit-note">
        <input type="hidden" name="id" value="<%= note.getId() %>" />

        <label class="small">Title</label><br>
        <input class="input" name="title"
               value="<%= HtmlUtil.esc(note.getTitle()) %>"
               required>
        <br><br>

        <label class="small">Content</label><br>
        <textarea class="textarea" name="content" required><%= HtmlUtil.esc(note.getContent()) %></textarea>
        <br><br>

        <button class="btn btn-primary" type="submit">Save</button>
        <a class="btn" href="${pageContext.request.contextPath}/notes">Cancel</a>
      </form>

    </div>
  </div>

</div>

</body>
</html>