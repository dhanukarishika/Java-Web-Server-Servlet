# New GitHub repository, branches, commits, and pull requests

Follow these steps from the **repository root** in IntelliJ Terminal on Mac.

## Step 1 - Create a GitHub repository

At https://github.com/new create a repository named:

`Java-Web-Server-Servlet-Assignments`

Choose Public or Private as required by your mentor. **Do not initialize with README, .gitignore or license**, because these are already in this project. Copy the new repository's HTTPS URL.

## Step 2 - Initialize main and push initial project documentation

The downloaded project already contains the completed files. To preserve a clean feature-branch history, start with only the root project metadata and docs on `main`, then commit the two source modules on their feature branches:

```bash
cd ~/Downloads/Java-Web-Server-Servlet-Assignments
git init
git branch -M main
git config user.name "Rishika Dhanuka"
# Set your OWN verified email associated with GitHub (replace example):
# git config user.email "your-email@example.com"
git add .gitignore pom.xml README.md GITHUB_PUSH_GUIDE.md
git commit -m "[Rishika Dhanuka]: initialized Java web assignments repository"
git remote add origin https://github.com/YOUR_USERNAME/Java-Web-Server-Servlet-Assignments.git
git push -u origin main
```

## Step 3 - Create the simple web server feature branch

```bash
git switch -c feature/simple-web-server
git add simple-web-server/
git commit -m "[Rishika Dhanuka]: implemented simple Java HTTP server and handlers"
git push -u origin feature/simple-web-server
```

Open GitHub: **Pull requests > New pull request**, set **base: main** and **compare: feature/simple-web-server**, review then merge. This is the first feature PR.

## Step 4 - Sync main after merging

```bash
git switch main
git pull --ff-only origin main
```

## Step 5 - Create login servlet feature branch

```bash
git switch -c feature/login-servlet
git add login-servlet/
git commit -m "[Rishika Dhanuka]: implemented login servlet and input validation"
git push -u origin feature/login-servlet
```

Open another PR, **base: main**, **compare: feature/login-servlet**. Merge after reviewing/testing.

## Step 6 - Update local main and verify history

```bash
git switch main
git pull --ff-only origin main
git status
git log --oneline --decorate -8
git branch -a
```

**Expected:** main contains both assignments, source modules were committed on distinct feature branches, and commit messages use the required author prefix.

## Common mistakes

- `remote origin already exists`: use `git remote -v` and, only if necessary, `git remote set-url origin YOUR_REPO_URL`.
- `src refspec main does not match`: check `git log` and ensure first commit exists.
- `rejected non-fast-forward`: do not force push. Run `git fetch origin`, inspect branch state, then merge/rebase carefully.
- GitHub asks for password: use the browser authentication flow via Git Credential Manager or a Personal Access Token; account passwords do not work for Git HTTPS pushes.
- If both modules were committed together accidentally, do not rewrite history unnecessarily: keep one feature branch/PR and use a truthful commit description.
- A missing `mvn` command means Maven must be installed or configured in IntelliJ.
