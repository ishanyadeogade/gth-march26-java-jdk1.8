```bat
@echo off
setlocal EnableExtensions

title Java JDK 1.8 GitHub Upload

set "PROJECT=D:\Workspace\my-workspace\gth-march26-java-jdk1.8"
set "REPO=gth-march26-java-jdk1.8"
set "GH_USER=ishanyadeogade"
set "GIT_EMAIL=ishanyadeogade@users.noreply.github.com"
set "REPO_URL=https://github.com/%GH_USER%/%REPO%.git"

echo ==========================================
echo JAVA PROJECT GITHUB UPLOAD
echo ==========================================

cd /d "%PROJECT%" || goto ERROR

echo.
echo STEP 1: CHECKING AUTHENTICATION
gh auth status
if errorlevel 1 goto ERROR

echo.
echo STEP 2: DELETING ALL CLASS FILES
for /r %%F in (*.class) do (
    if exist "%%F" del /f /q "%%F"
)

echo.
echo STEP 3: CREATING GITIGNORE
(
echo *.class
echo bin/
echo out/
echo target/
echo .idea/
echo *.log
) > .gitignore

echo.
echo STEP 4: REMOVING OLD LOCAL GIT
if exist ".git" rmdir /s /q ".git"

echo.
echo STEP 5: INITIALIZING GIT
git init || goto ERROR
git branch -M main || goto ERROR

echo.
echo STEP 6: CONFIGURING GIT IDENTITY
git config user.name "%GH_USER%"
git config user.email "%GIT_EMAIL%"

echo.
echo STEP 7: ADDING PROJECT FILES
git add -A || goto ERROR

echo.
echo STEP 8: CREATING INITIAL COMMIT
git commit --allow-empty -m "Initial commit - Java JDK 1.8" || goto ERROR

echo.
echo STEP 9: CHECKING EXISTING GITHUB REPOSITORY
gh repo view "%GH_USER%/%REPO%" >nul 2>&1

if not errorlevel 1 (

    echo Existing repository found.
    echo Connecting to existing repository...

    git remote add origin "%REPO_URL%" || goto ERROR

    echo.
    echo STEP 10: FORCE PUSHING TO EXISTING REPOSITORY

    git push -u origin main --force || goto ERROR

) else (

    echo Repository not found.
    echo Creating new public repository...

    gh repo create "%REPO%" --public --source=. --remote=origin --push || goto ERROR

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
pause
exit /b 1
```