@echo off
cd /d "%~dp0"
powershell -NoProfile -Command "$ErrorActionPreference='Stop'; $jar='gradle/wrapper/gradle-wrapper.jar'; if (!(Test-Path $jar)) { Invoke-WebRequest -UseBasicParsing 'https://raw.githubusercontent.com/gradle/gradle/v8.9.0/gradle/wrapper/gradle-wrapper.jar' -OutFile ($jar+'.tmp'); Move-Item -Force ($jar+'.tmp') $jar }; if ((Get-FileHash $jar -Algorithm SHA256).Hash.ToLower() -ne '498495120a03b9a6ab5d155f5de3c8f0d986a449153702fb80fc80e134484f17') { Remove-Item $jar; throw 'Gradle wrapper checksum does not match' }; Write-Host 'Gradle wrapper ready. Open the DailyTaskTracker folder in Android Studio.'"
if errorlevel 1 exit /b 1
