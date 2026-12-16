# Java Web Server & Login Servlet — BridgeLabz Learning Assignments

**Author:** Rishika Dhanuka  
**Tech stack:** Java 17, Maven, Java HttpServer, Java Servlet API 4.0.1, JSP, Apache Tomcat 9  
**Status:** Source implementation prepared; run and verify locally before marking tested.

## Assignment overview

This repository completes the two assigned live-class problems:

| Module | What is implemented | Reference |
|---|---|---|
| `simple-web-server` | Java `HttpServer` on port 9000; `/`, `/echoHeader`, `/echoGet`, `/echoPost`; responses through output stream | `tomcat1.pdf`, pages 7–11 |
| `login-servlet` | First servlet (`/FirstServlet`), login HTML form, POST login servlet, success JSP and failure page, predefined demo account | `tomcat2.pdf`, pages 2–20 |
| `login-servlet` extensions | UC3 uppercase-first-letter name with minimum 3 letters; UC4 password with minimum 8 characters, uppercase, digit, exactly one special character | `tomcat2.pdf`, pages 21–22 |

> **Version compatibility:** The course PDF uses `javax.servlet`, so this project targets **Tomcat 9** (not Tomcat 10/11, which use `jakarta.servlet`). This demo intentionally uses a hardcoded test account; it is **not production-grade authentication**.

## Directory structure

```text
Java-Web-Server-Servlet-Assignments/
├── pom.xml                        # Parent Maven multi-module project
├── simple-web-server/
│   ├── pom.xml
│   └── src/main/java/com/bridgelabz/web/SimpleHttpServer.java
└── login-servlet/
    ├── pom.xml
    ├── src/main/java/com/bridgelabz/servlet/
    │   ├── FirstServlet.java
    │   ├── LoginServlet.java
    │   └── LoginValidator.java
    ├── src/main/webapp/
    │   ├── index.jsp
    │   ├── login.html
    │   ├── login.jsp
    │   ├── LoginSuccess.jsp
    │   └── WEB-INF/web.xml
    └── src/test/java/com/bridgelabz/servlet/LoginValidatorTest.java
```

## Requirements

- Java JDK **17 or later** (`java -version`)
- Maven 3.8+ (`mvn -version`)
- **Apache Tomcat 9** for the servlet module
- IntelliJ IDEA or a terminal. IntelliJ **Community** supports Maven builds, but not the built-in Tomcat application server integration; deploy the WAR directly to Tomcat instead.

On macOS, install prerequisites if missing:

```bash
brew install openjdk@17 maven tomcat@9
```

Make sure `java -version` uses the intended JDK. Homebrew's Tomcat 9 may be keg-only; `brew info tomcat@9` explains how to locate it.

## 1. Run the simple Java HTTP server

Open the repository root as a Maven project in IntelliJ. In the terminal:

```bash
mvn -pl simple-web-server compile exec:java
```

Open **http://localhost:9000/**. In another terminal:

```bash
curl -i http://localhost:9000/
curl -i -H 'X-Student: Rishika' http://localhost:9000/echoHeader
curl -i 'http://localhost:9000/echoGet?name=Rishika&course=Java'
curl -i -X POST http://localhost:9000/echoPost -d 'name=Rishika&topic=Servlet'
```

Use Ctrl+C to stop. If port 9000 is in use, run `mvn -pl simple-web-server compile exec:java -Dexec.args=9001` and use port 9001 in the URLs.

### Expected output

- `/` -> `Java web server is running!...`
- `/echoHeader` -> request header map
- `/echoGet?...` -> parsed query parameters
- `POST /echoPost` -> parsed form body parameters
- unsupported HTTP methods -> HTTP 405

## 2. Build and run the Login Servlet

Build all modules and run unit tests:

```bash
mvn clean verify
```

The deployable WAR will be **`login-servlet/target/login-servlet.war`**.

### Option A: Tomcat 9 installation (works with IntelliJ Community)

1. Install and start **Tomcat 9**. Find its `webapps` directory (often `/opt/homebrew/opt/tomcat@9/libexec/webapps` on Apple Silicon, but check `brew info tomcat@9`).
2. Copy `login-servlet/target/login-servlet.war` to Tomcat's `webapps/` directory.
3. Start Tomcat using its `bin/catalina.sh run` (from the Tomcat installation's `libexec` directory).
4. Browse **http://localhost:8080/login-servlet/** and **http://localhost:8080/login-servlet/login.html**.

Example commands, substituting your Tomcat location:

```bash
export CATALINA_HOME="$(brew --prefix tomcat@9)/libexec"
cp login-servlet/target/login-servlet.war "$CATALINA_HOME/webapps/"
"$CATALINA_HOME/bin/catalina.sh" run
```

If Tomcat is already running, copy the WAR then reload/deploy as appropriate. Stop nginx or another service bound to 8080; the PDF also notes the port conflict.

### Option B: IntelliJ IDEA Ultimate

In **Run > Edit Configurations** add **Tomcat Server > Local**, configure **Tomcat 9 Home**, add the `login-servlet:war exploded` deployment and set application context `/login-servlet`, then run. (The course slides use this approach.)

### Test in browser

| Address | Expected result |
|---|---|
| `http://localhost:8080/login-servlet/` | Home with links |
| `http://localhost:8080/login-servlet/FirstServlet` | Hello World! My First Servlet |
| `http://localhost:8080/login-servlet/login.html` | Login form |
| Login `Narayan` / `BridgeLabz1@` | Login success page |
| Any incorrect credentials | Login failed page |

### Test with CURL

```bash
curl -i http://localhost:8080/login-servlet/FirstServlet
curl -i -X POST http://localhost:8080/login-servlet/LoginServlet \
  -d 'user=Narayan&pwd=BridgeLabz1%40'
curl -i -X POST http://localhost:8080/login-servlet/LoginServlet \
  -d 'user=Wrong&pwd=Wrong'
```

## Concepts demonstrated

- **HttpServer:** built into the JDK; creates HTTP contexts and handlers.
- **HttpExchange:** holds request method, headers, URI, body, and response stream.
- **Servlet:** Java class invoked inside a servlet container (Tomcat).
- **`@WebServlet`:** maps a URL pattern to a servlet class.
- **`doGet` / `doPost`:** handle HTTP GET and POST methods.
- **`HttpServletRequest` / `HttpServletResponse`:** represent inbound request and outbound response.
- **JSP:** server-side view used to display login success.
- **WAR:** deployable web archive output from Maven.

## Git branches and recommended commit history

The PDFs demonstrate web/servlet setup but **do not specify Git branch names or commit messages**. This repository uses a clear recommended convention:

- `main` — stable work
- `feature/simple-web-server` — first assignment
- `feature/login-servlet` — second assignment
- messages: `[Rishika Dhanuka]: implemented simple Java HTTP server` and `[Rishika Dhanuka]: implemented login servlet with validation`

See **[GITHUB_PUSH_GUIDE.md](GITHUB_PUSH_GUIDE.md)** for step-by-step setup, branching, commits, GitHub pushes and pull requests.

## Scope / notes

- No database or registration backend is required for these two listed assignments.
- The course's separate user-registration slide (`tomcat1.pdf` page 15) is outside this requested pair.
- The hardcoded demo credentials are deliberately visible. Never reuse them or this code for real passwords.
