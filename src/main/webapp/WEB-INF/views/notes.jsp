<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, com.app.model.Note, com.app.util.HtmlUtil" %>
<!DOCTYPE html>
<html>
<head>
  <title>SecureNotes - Notes</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>

<div class="container">

  <div class="topbar">
    <div class="brand">
      <h1 class="h1">SecureNotes</h1>
    </div>

    <div class="row" style="gap:12px;">
      <span class="small">Hi, <b>${sessionScope.userName}</b></span>
      <a class="btn" href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
  </div>

  <!-- ✅ Added welcome line -->
  <p style="margin:10px 0 20px 0; font-size:18px;">
    Welcome back, <b>${sessionScope.userName}</b> 👋
  </p>

  <!-- Create Note -->
  <div class="card">
    <div class="card-body">
      <div class="h2">Create a new note</div>

      <form method="post" action="${pageContext.request.contextPath}/notes">
        <input type="hidden" name="action" value="add" />

        <label class="small">Title</label><br>
        <input class="input" name="title" placeholder="Eg: Interview prep" required>
        <br><br>

        <label class="small">Content</label><br>
        <textarea class="textarea" name="content" placeholder="Write your note…" required></textarea>
        <br><br>

        <button class="btn btn-primary" type="submit">+ Add Note</button>
      </form>
    </div>
  </div>

  <div style="height:16px;"></div>

  <!-- Notes List -->
  <div class="card">
    <div class="card-body">

      <%
        List<Note> notes = (List<Note>) request.getAttribute("notes");
        int count = (notes == null) ? 0 : notes.size();
      %>

      <!-- ✅ Added count -->
      <div class="h2">Your notes <span class="small">(<%= count %>)</span></div>

      <%
        if (notes == null || notes.isEmpty()) {
      %>
        <p class="small">No notes yet. Add one above.</p>
      <%
        } else {
          for (Note n : notes) {
      %>

        <div class="note">
          <!-- ✅ Added 📝 icon -->
          <p class="note-title">📝 <%= HtmlUtil.esc(n.getTitle()) %></p>
          <p class="note-content"><%= HtmlUtil.esc(n.getContent()) %></p>

          <div class="note-actions">
            <a class="btn" href="${pageContext.request.contextPath}/edit-note?id=<%= n.getId() %>">Edit</a>

            <form method="post" action="${pageContext.request.contextPath}/notes" style="margin:0;">
              <input type="hidden" name="action" value="delete" />
              <input type="hidden" name="id" value="<%= n.getId() %>" />
              <button class="btn btn-danger" type="submit">Delete</button>
            </form>
          </div>
        </div>

        <div style="height:10px;"></div>

      <%
          }
        }
      %>
    </div>
  </div>

</div>

</body>
</html>