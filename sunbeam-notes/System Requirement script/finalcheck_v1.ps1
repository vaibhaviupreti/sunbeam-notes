Add-Type -AssemblyName Microsoft.VisualBasic

# 1. Capture Candidate Info
$CandidateName = [Microsoft.VisualBasic.Interaction]::InputBox("Enter Candidate Name:", "Exam Entry System", "")
$PRN = [Microsoft.VisualBasic.Interaction]::InputBox("Enter PRN Number:", "Exam Entry System", "")

if (-not $CandidateName -or -not $PRN) { exit }

# 2. Collect System Data
$os = Get-CimInstance Win32_OperatingSystem

# --- DATE, TIME & PATCH CHECK ---
$currentTime = Get-Date -Format "dd-MMM-yyyy HH:mm:ss"
$timeZone = (Get-TimeZone).DisplayName
$latestPatch = Get-HotFix | Sort-Object InstalledOn -Descending | Select-Object -First 1
$patchInfo = if ($latestPatch) { "$($latestPatch.HotFixID) (Installed: $($latestPatch.InstalledOn.ToString('dd-MMM-yyyy')))" } else { "No Data Found" }

# --- HARDWARE DETECTION ---
$webcam = Get-PnpDevice -FriendlyName "*HP Wide Vision HD Camera*" -Status OK -ErrorAction SilentlyContinue
$webcamStatus = if ($webcam) { "PASS" } else { "FAIL - NOT FOUND" }

$micDevice = Get-CimInstance Win32_PnPEntity | Where-Object { ($_.Caption -match "Microphone" -or $_.ClassGuid -eq "{71a85c66-021d-11d2-9722-0000f805f530}") -and $_.ConfigManagerErrorCode -eq 0 } | Select-Object -First 1
$micStatus = if ($micDevice) { "PASS ($($micDevice.Caption))" } else { "FAIL - NO MIC DETECTED" }

# --- NETWORK & SECURITY ---
$allAdapters = Get-NetAdapter | Select-Object Name, InterfaceDescription, Status
$vAdaptersCount = ($allAdapters | Where-Object { $_.InterfaceDescription -match "Virtual|VMware|VirtualBox|Hyper-V" }).Count
$vpnCheck = $allAdapters | Where-Object { $_.InterfaceDescription -match "VPN|TUN|TAP" -or $_.Name -match "VPN" }
$vpnStatus = if ($vpnCheck) { "YES (ACTION REQUIRED)" } else { "No" }

# --- BACKGROUND APPS & DISK ---
$syncApps = Get-Process | Where-Object { $_.ProcessName -match "OneDrive|Dropbox|googledrivesync|AdobeCollabSync" } | Select-Object -ExpandProperty ProcessName -Unique
$syncAppsList = if ($syncApps) { $syncApps -join ", " } else { "None Detected" }
$disk = Get-PSDrive C | Select-Object @{N='FreeGB'; E={[math]::Round($_.Free / 1GB, 2)}}

# 3. Eligibility & Styling Logic
$isEligible = ($vAdaptersCount -eq 0 -and -not $vpnCheck -and $webcam -and $micDevice)
$StatusColor = if ($isEligible) { "#2ecc71" } else { "#e74c3c" }
$StatusText = if ($isEligible) { "READY FOR EXAM" } else { "ACTION REQUIRED: CHECK NETWORK/HARDWARE" }

# 4. Define HTML Output
$FilePath = "$env:USERPROFILE\Desktop\Exam_Report_$PRN.html"
$HtmlContent = @"
<!DOCTYPE html>
<html>
<head>
<style>
    body { font-family: 'Segoe UI', sans-serif; margin: 30px; background-color: #f4f7f6; color: #333; }
    .card { background: white; padding: 25px; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); max-width: 700px; margin: auto; }
    h2 { color: #2c3e50; border-bottom: 2px solid #3498db; padding-bottom: 10px; margin-top: 0; }
    .status { font-weight: bold; color: white; background: $StatusColor; padding: 15px; text-align: center; border-radius: 6px; margin-top: 20px; font-size: 1.2em; }
    .section-title { font-weight: bold; color: #34495e; margin-top: 15px; display: block; background: #ebf5fb; padding: 8px; border-radius: 4px; }
    .info { margin: 8px 0; font-size: 14px; display: flex; justify-content: space-between; border-bottom: 1px solid #f1f1f1; padding-bottom: 4px; }
    .label { font-weight: 600; color: #7f8c8d; }
    .list-item { font-size: 12px; color: #2980b9; margin-left: 10px; font-family: 'Courier New', monospace; }
</style>
</head>
<body>
    <div class="card">
        <h2>System Readiness Report</h2>
        <div class="info"><span class="label">Candidate Name:</span> <span>$CandidateName</span></div>
        <div class="info"><span class="label">PRN Number:</span> <span>$PRN</span></div>
        
        <span class="section-title">OS & Time Validation</span>
        <div class="info"><span class="label">Windows Version:</span> <span>$($os.Caption)</span></div>
        <div class="info"><span class="label">Latest Patch Info:</span> <span>$patchInfo</span></div>
        <div class="info"><span class="label">System Clock:</span> <span>$currentTime</span></div>
        <div class="info"><span class="label">Time Zone:</span> <span>$timeZone</span></div>
        
        <span class="section-title">Hardware Status</span>
        <div class="info"><span class="label">Webcam:</span> <span>$webcamStatus</span></div>
        <div class="info"><span class="label">Microphone:</span> <span>$micStatus</span></div>

        <span class="section-title">Network Security (Must have 0 Virtual Adapters)</span>
        <div class="info"><span class="label">Virtual Adapters Found:</span> <span>$vAdaptersCount</span></div>
        <div class="info"><span class="label">VPN Active:</span> <span>$vpnStatus</span></div>
        <div class="label" style="margin: 5px 0;">All Network Interfaces:</div>
        $(foreach ($adapter in $allAdapters) { "<div class='list-item'>• $($adapter.Name) ($($adapter.Status))</div>" })

        <span class="section-title">Resource Check</span>
        <div class="info"><span class="label">Free Disk Space:</span> <span>$($disk.FreeGB) GB</span></div>
        <div class="info"><span class="label">Background Sync Apps:</span> <span>$syncAppsList</span></div>
        
        <div class="status">$StatusText</div>
    </div>
</body>
</html>
"@

$HtmlContent | Out-File -FilePath $FilePath -Encoding utf8
Start-Process $FilePath