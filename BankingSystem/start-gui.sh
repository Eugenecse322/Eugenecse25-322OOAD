#!/bin/bash
# Start the Pula Bank GUI inside a GitHub Codespace (virtual desktop + app).
# Usage:  bash start-gui.sh        (from the BankingSystem folder)
cd "$(dirname "$0")"

# 1. virtual desktop (skip if already running)
vncserver -list | grep -q ":1" || vncserver :1 -geometry 1600x1200 -depth 24

# 2. web viewer on port 6080 (skip if already running)
pgrep -f "websockify.*6080" >/dev/null || \
  nohup websockify --web /usr/share/novnc 6080 localhost:5901 > /tmp/novnc.log 2>&1 &

# 3. recompile only if sources are newer than classes
if [ src/*.java -nt out/BankingFxApp.class ] 2>/dev/null; then
  mkdir -p out && cp src/bank.css src/schema.sql out/
  javac --module-path lib/javafx-linux --add-modules javafx.controls -d out src/model/*.java src/view/*.java src/controller/*.java src/db/*.java
fi

# 4. launch the app on the virtual desktop
DISPLAY=:1 java --module-path lib/javafx-linux --add-modules javafx.controls \
  --enable-native-access=javafx.graphics \
  -cp "out:lib/h2-2.3.232.jar" controller.BankingFxApp
