@echo off
REM Navigate to the current directory (which should be your git repo folder when you run this)
cd /d "%~dp0"
REM Run the git pull command
git pull
REM Optional: Keep the window open so you can see the results
pause
