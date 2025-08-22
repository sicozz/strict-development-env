#!/bin/bash
# Port checking and cleanup script for the Java template application

PORT=${1:-8080}

echo "[INFO] Checking port $PORT..."

# Check if port is in use
PROCESS=$(lsof -ti :$PORT 2>/dev/null)

if [ -z "$PROCESS" ]; then
    echo "[OK] Port $PORT is available"
    exit 0
else
    echo "[ERROR] Port $PORT is in use by process(es): $PROCESS"

    # Show detailed information
    echo ""
    echo "[INFO] Process details:"
    lsof -i :$PORT

    echo ""
    echo "[HELP] To free up the port, you can:"
    echo "   1. Kill the process: kill $PROCESS"
    echo "   2. Kill forcefully: kill -9 $PROCESS"
    echo "   3. Use a different port in application.yml"
    echo ""

    read -p "[?] Do you want to kill the process now? (y/N): " -n 1 -r
    echo
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        echo "[KILL] Killing process $PROCESS..."
        kill $PROCESS
        sleep 2

        # Check if process is still running
        if kill -0 $PROCESS 2>/dev/null; then
            echo "[WARN]  Process still running, using force kill..."
            kill -9 $PROCESS
        fi

        echo "[OK] Process killed. Port $PORT should now be available."
    else
        echo "[INFO]  Process not killed. You'll need to handle it manually."
        exit 1
    fi
fi
