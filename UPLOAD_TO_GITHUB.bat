```bat
@echo off
setlocal EnableExtensions

title Java JDK 1.8 GitHub Upload

set "PROJECT=D:\Workspace\workspace-java\gth-march26-java-jdk1.8"
set "REPO=gth-march26-java-jdk1.8"
set "GH_USER=ishanyadeogade"
set "GIT_EMAIL=ishanyadeogade@users.noreply.github.com"
set "REPO_URL=https://github.com/%GH_USER%/%REPO%.git"

echo ==========================================
echo JAVA PROJECT GITHUB UPLOAD
echo ==========================================

if not exist "%PROJECT%\" (
    echo ERROR: Project folder does not exist.
    goto ERROR
)

cd /d "%PROJECT%" || goto ERROR

echo.
echo STEP 1: CHECKING GIT AND GITHUB CLI

git --version || goto ERROR
gh --version || goto ERROR

echo.
echo STEP 2: CHECKING AUTHENTICATION

gh auth status || goto ERROR

echo.
echo STEP 3: REMOVING CLASS FILES

for /r %%F in (*.class) do (
    if exist "%%F" del /f /q "%%F"
)

echo.
echo STEP 4: CREATING GITIGNORE

(
echo *.class
echo bin/
echo out/
echo target/
echo .idea/
echo *.log
) > .gitignore

echo.
echo STEP 5: INITIALIZING GIT IF REQUIRED

if not exist ".git\" (
    git init || goto ERROR
)

git branch -M main || goto ERROR

echo.
echo STEP 6: CONFIGURING GIT IDENTITY

git config user.name "%GH_USER%"
git config user.email "%GIT_EMAIL%"

echo.
echo STEP 7: ADDING PROJECT FILES

git add -A || goto ERROR

echo.
echo STEP 8: CREATING COMMIT

git diff --cached --quiet

if errorlevel 1 (
    git commit -m "Update Java JDK 1.8 project" || goto ERROR
) else (
    echo No new changes to commit.
)

echo.
echo STEP 9: CHECKING GITHUB REPOSITORY

gh repo view "%GH_USER%/%REPO%" >nul 2>&1

if errorlevel 1 (
    echo Creating new public repository...

    gh repo create "%REPO%" --public --source=. --remote=origin --push || goto ERROR
) else (
    echo Existing repository found.

    git remote get-url origin >nul 2>&1

    if errorlevel 1 (
        git remote add origin "%REPO_URL%" || goto ERROR
    )

    echo.
    echo STEP 10: PUSHING TO GITHUB

    git push -u origin main || goto ERROR
)

echo.
echo STEP 11: VERIFYING UPLOAD

git status
git remote -v

echo.
echo ==========================================
echo SUCCESS - UPLOAD COMPLETED
echo ==========================================

echo.
echo GITHUB REPOSITORY:
echo https://github.com/%GH_USER%/%REPO%

echo.
pause
exit /b 0

:ERROR

echo.
echo ==========================================
echo ERROR - PROCESS STOPPED
echo ==========================================

echo.
echo Check the error messages above.
echo.
pause
exit /b 1
```