<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><title>Login Failed</title></head><body>
<h2>Login failed</h2>
<p><%= request.getAttribute("error") == null ? "Please try again." : "Invalid username or password." %></p>
<p><a href="login.html">Back to login</a></p>
</body></html>
