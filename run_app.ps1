$env:JAVA_HOME = "C:\Program Files\Java\jdk-25.0.2"

$toolsDir = "c:\Users\User\Documents\TimetableManagementSystem\build-tools"
if (!(Test-Path $toolsDir)) {
    New-Item -ItemType Directory -Path $toolsDir
}

$mavenDir = "$toolsDir\apache-maven-3.9.6"
$tomcatDir = "$toolsDir\apache-tomcat-10.1.24"

# 1. Download Maven if not present
if (!(Test-Path $mavenDir)) {
    Write-Host "Downloading Maven 3.9.6..." -ForegroundColor Cyan
    $mavenZip = "$toolsDir\maven.zip"
    Invoke-WebRequest -Uri "https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip" -OutFile $mavenZip
    Write-Host "Extracting Maven..." -ForegroundColor Cyan
    Expand-Archive -Path $mavenZip -DestinationPath $toolsDir
    Remove-Item $mavenZip
}

# 2. Download Tomcat if not present
if (!(Test-Path $tomcatDir)) {
    Write-Host "Downloading Tomcat 10.1.24..." -ForegroundColor Cyan
    $tomcatZip = "$toolsDir\tomcat.zip"
    Invoke-WebRequest -Uri "https://archive.apache.org/dist/tomcat/tomcat-10/v10.1.24/bin/apache-tomcat-10.1.24.zip" -OutFile $tomcatZip
    Write-Host "Extracting Tomcat..." -ForegroundColor Cyan
    Expand-Archive -Path $tomcatZip -DestinationPath $toolsDir
    Remove-Item $tomcatZip
}

# 3. Clean and Package WAR using downloaded Maven
Write-Host "Building project with Maven..." -ForegroundColor Cyan
$mvnCmd = "$mavenDir\bin\mvn.cmd"
& $mvnCmd clean package

if ($LASTEXITCODE -ne 0) {
    Write-Error "Maven build failed."
    exit $LASTEXITCODE
}

# 4. Deploy to Tomcat
Write-Host "Deploying WAR to Tomcat..." -ForegroundColor Cyan
$warSource = "c:\Users\User\Documents\TimetableManagementSystem\target\TimetableManagementSystem.war"

$webappsDir = "$tomcatDir\apache-tomcat-10.1.24\webapps"
if (!(Test-Path $webappsDir)) {
    $webappsDir = "$tomcatDir\webapps"
}

Copy-Item -Path $warSource -Destination $webappsDir -Force

# 5. Run Tomcat Server
Write-Host "Starting Tomcat Server..." -ForegroundColor Cyan
$startupBat = Join-Path $tomcatDir "apache-tomcat-10.1.24\bin\startup.bat"
if (!(Test-Path $startupBat)) {
    $startupBat = Join-Path $tomcatDir "bin\startup.bat"
}

# Run Tomcat in a separate window
Start-Process -FilePath $startupBat -WorkingDirectory (Split-Path $startupBat)

Write-Host "==========================================================" -ForegroundColor Green
Write-Host "Tomcat started in a separate command window!" -ForegroundColor Green
Write-Host "You can access the Timetable Management System at:" -ForegroundColor Green
Write-Host "http://localhost:8080/TimetableManagementSystem/" -ForegroundColor Yellow
Write-Host "==========================================================" -ForegroundColor Green
