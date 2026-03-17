# Hello World Software - Installation Procedures

## Document Information

| Field | Value |
|-------|-------|
| Document Title | Installation Procedures |
| Project | Hello World Software |
| Phase | Delivery & Acceptance |
| Date | 2025-03-16 |
| Status | Final |
| Target Environment | Linux/Windows/macOS with OpenJDK 11+ |

## 1. Introduction

### 1.1 Purpose

This document provides step-by-step procedures for installing the Hello World software in the target operational environment. These procedures are intended for use by system administrators and operators during software deployment.

### 1.2 Scope

These installation procedures cover:
- Pre-installation requirements and verification
- Software installation and configuration
- Post-installation verification
- Uninstallation procedures

### 1.3 Target Platform Support

| Platform | Status | Notes |
|-----------|--------|-------|
| Linux | ✅ Supported | Tested on Ubuntu, Debian, RHEL |
| Windows | ✅ Supported | Tested on Windows 10/11, Server 2019+ |
| macOS | ✅ Supported | Tested on macOS 10.15+ |

## 2. Pre-Installation Requirements

### 2.1 System Requirements

| Requirement | Minimum | Recommended | Verification |
|-------------|-----------|--------------|---------------|
| Operating System | Linux 5.x / Windows 10+ / macOS 10.15+ | Latest LTS | ✅ Document Verified |
| Processor | x86_64 / ARM64 | x86_64 | ✅ Document Verified |
| Memory | 64 MB RAM | 256 MB RAM | ✅ Document Verified |
| Disk Space | 50 MB free | 100 MB free | ✅ Document Verified |
| Network | TCP/IP stack | 1 Gbps recommended | ✅ Document Verified |

### 2.2 Software Requirements

| Software | Minimum Version | Recommended Version | Verification |
|----------|------------------|-------------------|---------------|
| Java Runtime (JRE) | OpenJDK 11 | OpenJDK 21 LTS | ✅ Document Verified |
| Java Development Kit (JDK) | N/A (JRE sufficient) | N/A | ✅ Not Required |

### 2.3 Network Requirements

| Requirement | Specification |
|-------------|---------------|
| Network Protocol | TCP/IP |
| Default Port | 8080 |
| Port Availability | Port 8080 must be available (or alternate configured) |
| Network Type | Loopback or LAN (public exposure optional) |

### 2.4 Access Requirements

| Role | Required Access | Purpose |
|-------|-----------------|---------|
| Installer | Read/Write to installation directory | Software deployment |
| Administrator | Root/Admin privileges (optional) | Port binding < 1024 |
| Operator | Network access to application port | Testing and operation |

## 3. Pre-Installation Verification

### 3.1 Verify Java Installation

#### Linux/macOS

```bash
# Check Java version
java -version

# Expected output:
# openjdk version "11.0.x" or higher
# OR
# openjdk version "21.x" or higher

# Verify JAVA_HOME (optional)
echo $JAVA_HOME
```

#### Windows

```cmd
REM Check Java version
java -version

REM Expected output:
REM openjdk version "11.0.x" or higher
REM OR
REM openjdk version "21.x" or higher

REM Verify JAVA_HOME (optional)
echo %JAVA_HOME%
```

**Verification Criteria:**
- ✅ Java version 11 or higher installed
- ✅ `java` command available in PATH

### 3.2 Verify Port Availability

#### Linux/macOS

```bash
# Check if port 8080 is in use
netstat -an | grep 8080

# Alternative using lsof
lsof -i :8080
```

#### Windows

```cmd
REM Check if port 8080 is in use
netstat -an | findstr 8080
```

**Verification Criteria:**
- ✅ Port 8080 is not in use (or alternative port available)
- ✅ If port is in use, either stop conflicting service or configure alternate port

### 3.3 Verify Disk Space

#### Linux/macOS

```bash
# Check available disk space
df -h /target/installation/directory

# Required: 50 MB minimum, 100 MB recommended
```

#### Windows

```cmd
REM Check available disk space
dir C:\target\installation\directory

REM Required: 50 MB minimum, 100 MB recommended
```

**Verification Criteria:**
- ✅ Minimum 50 MB free disk space available
- ✅ Recommended 100 MB free disk space available

## 4. Installation Procedures

### 4.1 Installation Overview

```
[Pre-Installation Verification]
        ↓
[Obtain Software Package]
        ↓
[Extract Software]
        ↓
[Configure Application]
        ↓
[Install Service] (Optional)
        ↓
[Start Application]
        ↓
[Post-Installation Verification]
```

### 4.2 Obtain Software Package

#### 4.2.1 Source Code Installation

**For Development/Testing:**

```bash
# Clone or extract source code
git clone <repository-url>
# OR
unzip hello-world-source.zip

# Navigate to project directory
cd hello-world/
```

#### 4.2.2 Binary Installation (Recommended for Production)

**Download Location:**
- Release artifacts: `build/libs/hello-world-1.0.0.jar`
- Size: ~25-30 MB

**Download Verification:**

```bash
# Verify file integrity (if checksum provided)
sha256sum hello-world-1.0.0.jar

# Compare with provided checksum
```

### 4.3 Installation Methods

#### Method A: Direct JAR Execution (Simplest)

**Linux/macOS:**

```bash
# Create installation directory
mkdir -p /opt/hello-world
cd /opt/hello-world

# Copy JAR file
cp /path/to/hello-world-1.0.0.jar .

# Create wrapper script
cat > start-hello-world.sh << 'EOF'
#!/bin/bash
java -jar hello-world-1.0.0.jar "$@"
EOF

# Make script executable
chmod +x start-hello-world.sh
```

**Windows:**

```cmd
REM Create installation directory
mkdir C:\Program Files\HelloWorld
cd C:\Program Files\HelloWorld

REM Copy JAR file
copy C:\path\to\hello-world-1.0.0.jar .

REM Create wrapper script
echo @echo off > start-hello-world.bat
echo java -jar hello-world-1.0.0.jar %%* >> start-hello-world.bat
```

#### Method B: System Service Installation (Production)

**Linux - Systemd Service:**

```bash
# Create systemd service file
sudo cat > /etc/systemd/system/hello-world.service << 'EOF'
[Unit]
Description=Hello World Application
After=network.target

[Service]
Type=simple
User=helloworld
WorkingDirectory=/opt/hello-world
ExecStart=/usr/bin/java -jar /opt/hello-world/hello-world-1.0.0.jar
Restart=on-failure
RestartSec=10

[Install]
WantedBy=multi-user.target
EOF

# Create dedicated user (optional)
sudo useradd -r -s /bin/false helloworld
sudo chown -R helloworld:helloworld /opt/hello-world

# Enable and start service
sudo systemctl daemon-reload
sudo systemctl enable hello-world
sudo systemctl start hello-world
```

**Windows - Windows Service:**

```cmd
REM Install as Windows Service using NSSM (Non-Sucking Service Manager)
REM Download NSSM from https://nssm.cc/download

REM Install service
nssm install HelloWorld "C:\Program Files\Java\jdk-21\bin\java.exe"
nssm set HelloWorld AppDirectory "C:\Program Files\HelloWorld"
nssm set HelloWorld AppParameters "-jar hello-world-1.0.0.jar"
nssm set HelloWorld DisplayName "Hello World Service"
nssm set HelloWorld Description "Hello World REST API Service"
nssm set HelloWorld Start SERVICE_AUTO_START

REM Start service
nssm start HelloWorld
```

**macOS - LaunchAgent (Optional):**

```bash
# Create LaunchAgent plist
sudo cat > /Library/LaunchAgents/com.helloworld.plist << 'EOF'
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0">
<dict>
    <key>Label</key>
    <string>com.helloworld</string>
    <key>ProgramArguments</key>
    <array>
        <string>/usr/bin/java</string>
        <string>-jar</string>
        <string>/opt/hello-world/hello-world-1.0.0.jar</string>
    </array>
    <key>WorkingDirectory</key>
    <string>/opt/hello-world</string>
    <key>RunAtLoad</key>
    <true/>
    <key>KeepAlive</key>
    <true/>
</dict>
</plist>
EOF

# Load LaunchAgent
sudo launchctl load /Library/LaunchAgents/com.helloworld.plist
```

### 4.4 Configuration

#### 4.4.1 Default Configuration

The application uses default configuration:

| Parameter | Default Value | Description |
|-----------|---------------|-------------|
| Server Port | 8080 | HTTP server listening port |
| Logging Level | INFO | Default logging level |

#### 4.4.2 Custom Configuration

**Environment Variables:**

```bash
# Set custom port (Linux/macOS)
export HELLO_WORLD_PORT=9090

# Set custom port (Windows)
set HELLO_WORLD_PORT=9090
```

**Command Line Arguments:**

```bash
# Set custom port via command line
java -Dserver.port=9090 -jar hello-world-1.0.0.jar
```

**Configuration File:**

Create `application.yml` in the same directory as the JAR:

```yaml
server:
  port: 9090
```

## 5. Post-Installation Verification

### 5.1 Verify Installation Files

| File/Directory | Location | Purpose |
|----------------|----------|---------|
| Application JAR | /opt/hello-world/hello-world-1.0.0.jar | Main application |
| Start Script | /opt/hello-world/start-hello-world.sh | Startup wrapper |
| Configuration | /opt/hello-world/application.yml | Optional config |
| Logs (optional) | /var/log/hello-world/ | Application logs |

### 5.2 Verify Application Startup

#### Start Application

```bash
# Navigate to installation directory
cd /opt/hello-world

# Start application
./start-hello-world.sh
# OR directly
java -jar hello-world-1.0.0.jar
```

**Expected Output:**

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.3.0)

Hello World
```

**Verification Criteria:**
- ✅ Spring Boot banner displayed
- ✅ "Hello World" printed to console
- ✅ No error messages displayed
- ✅ Server started message displayed

### 5.3 Verify Endpoint Accessibility

```bash
# Test endpoint (after application startup)
curl -i http://localhost:8080/hello-world

# Expected output:
# HTTP/1.1 200 OK
# Content-Type: text/plain;charset=UTF-8
# Content-Length: 11
# Date: <date>
#
# Hello World
```

**Verification Criteria:**
- ✅ HTTP status code 200 OK
- ✅ Response body contains "Hello World"
- ✅ Content-Type is text/plain

### 5.4 Verify Service Status (if applicable)

#### Linux - Systemd:

```bash
# Check service status
sudo systemctl status hello-world

# Expected: Active: active (running)

# View service logs
sudo journalctl -u hello-world -f
```

#### Windows - Service:

```cmd
REM Check service status
sc query HelloWorld

REM Expected: STATE: RUNNING
```

**Verification Criteria:**
- ✅ Service status shows running
- ✅ Service logs show successful startup

### 5.5 Verification Checklist

| Verification Item | Status | Evidence |
|------------------|--------|----------|
| Pre-installation requirements verified | ☐ | Java version check |
| Installation directory created | ☐ | Directory exists |
| Application files copied | ☐ | Files present |
| Configuration applied (if needed) | ☐ | Config verified |
| Application starts successfully | ☐ | Startup output |
| Console output displays "Hello World" | ☐ | Console check |
| Endpoint accessible (HTTP 200) | ☐ | curl/browser test |
| Service running (if applicable) | ☐ | Service status |

## 6. Upgrade Procedures

### 6.1 Upgrade Overview

**Recommended Approach:** Blue-Green Deployment

```
[Current Version (Blue)]
        ↓
[Install New Version (Green)]
        ↓
[Verify New Version]
        ↓
[Switch Traffic to Green]
        ↓
[Retire Blue Version]
```

### 6.2 Upgrade Steps

1. **Backup Current Version:**

```bash
# Create backup directory
mkdir -p /opt/hello-world/backup

# Backup current JAR
cp /opt/hello-world/hello-world-1.0.0.jar /opt/hello-world/backup/
```

2. **Stop Current Service:**

```bash
# Linux - Systemd
sudo systemctl stop hello-world

# Windows
nssm stop HelloWorld
```

3. **Install New Version:**

```bash
# Copy new JAR
cp /path/to/new/hello-world-1.1.0.jar /opt/hello-world/

# Update start script (if needed)
# Update version reference
```

4. **Start New Version:**

```bash
# Linux - Systemd
sudo systemctl start hello-world

# Windows
nssm start HelloWorld
```

5. **Verify Upgrade:**

```bash
# Test endpoint
curl http://localhost:8080/hello-world

# Check service status
sudo systemctl status hello-world
```

## 7. Uninstallation Procedures

### 7.1 Uninstall Overview

**IMPORTANT:** Stop application and backup data before uninstallation.

### 7.2 Uninstall Steps

1. **Stop Application:**

```bash
# Linux - Systemd
sudo systemctl stop hello-world
sudo systemctl disable hello-world

# Windows
nssm stop HelloWorld
nssm remove HelloWorld confirm
```

2. **Backup Configuration (if needed):**

```bash
# Backup configuration file
cp /opt/hello-world/application.yml /backup/location/

# Backup logs
cp -r /var/log/hello-world/ /backup/location/
```

3. **Remove Application Files:**

```bash
# Remove installation directory
sudo rm -rf /opt/hello-world

# Remove user (if created)
sudo userdel helloworld
```

4. **Remove Service Configuration:**

```bash
# Remove systemd service file
sudo rm /etc/systemd/system/hello-world.service
sudo systemctl daemon-reload
```

## 8. Troubleshooting

### 8.1 Common Issues

| Issue | Symptom | Solution |
|--------|-----------|----------|
| Port already in use | "Address already in use" error | Change port configuration or stop conflicting service |
| Java not found | "java: command not found" | Install JDK or add to PATH |
| Permission denied | "Permission denied" error | Run with appropriate permissions |
| Out of memory | "OutOfMemoryError" | Increase heap allocation: `-Xmx256m` |
| Connection refused | "Connection refused" error | Verify application is running and port is correct |

### 8.2 Diagnostic Commands

```bash
# Check Java version
java -version

# Check available ports
netstat -an | grep 8080

# Check running Java processes
ps aux | grep java

# Check application logs
tail -f /var/log/hello-world/application.log

# Test endpoint with verbose output
curl -v http://localhost:8080/hello-world
```

### 8.3 Support Contact

| Issue Type | Contact Method |
|-------------|----------------|
| Installation Issues | support@esa.example.com |
| Configuration Issues | support@esa.example.com |
| Runtime Issues | support@esa.example.com |
| Bug Reports | bugs@esa.example.com |

## 9. Appendices

### Appendix A: File Structure

```
/opt/hello-world/                 # Installation directory
├── hello-world-1.0.0.jar      # Application JAR
├── start-hello-world.sh          # Start script
├── application.yml               # Configuration (optional)
└── logs/                        # Log directory (optional)
    ├── application.log
    └── error.log
```

### Appendix B: Environment Variables

| Variable | Purpose | Default |
|----------|---------|----------|
| JAVA_HOME | Java installation path | System default |
| HELLO_WORLD_PORT | Server port | 8080 |
| LOG_LEVEL | Logging level | INFO |
| LOG_PATH | Log file path | Console only |

### Appendix C: System Requirements Reference

| Document | Location |
|----------|----------|
| System Requirements Specification | specs/system-requirements.md |
| Software Requirements | specs/software-requirements-architecture.md |
| Detailed Design | specs/detailed-design.md |

---

**Document Prepared By:** Claude Code (ECSS Installation Engineer)
**Document Date:** 2025-03-16
**Document Status:** ✅ FINAL
