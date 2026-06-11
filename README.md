# Day_1 Java Exercises

This folder contains the Java source and compiled files for Day 1 exercises.

Contents
- `bin/bankapp/` - compiled classes
- `src/bankapp/BankApplication.java` - main source file

How to compile and run

1. Compile from the `Day_1` folder:

```
cd "e:/STS workspace/Day_1/src"
javac -d ../bin bankapp/BankApplication.java
```

2. Run the application:

```
cd "e:/STS workspace/Day_1/bin"
java bankapp.BankApplication
```

Notes
- This README is intended for pushing the `Day_1` folder only to a remote repository.
- If you want me to push directly from this environment, provide a repo write access token or allow me to run git commands here. Otherwise follow the commands below.

Git push (recommended: init inside `Day_1`)

```
cd "e:/STS workspace/Day_1"
git init
git add .
git commit -m "Add Day_1 with README"
git remote add origin https://github.com/Atharva1399/Day1_JAVA.git
git branch -M main
git push -u origin main
```

If you prefer a separate branch to avoid overwriting the remote `main`:

```
git checkout -b day1
git push -u origin day1
```

If your main repository already contains other content and you only want to add this folder without a new repo, consider using `git subtree` or copying the folder into your existing local repo and committing from there.

---
If you'd like, I can also create a minimal `.gitignore` or run the git commands here (you'll need to provide credentials). Which do you prefer?
