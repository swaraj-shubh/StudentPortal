#!/bin/bash
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "   Student Portal - First Time Setup  "
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"

# Step 1 - Create folders
echo "📁 Creating folders..."
mkdir -p out lib

# Step 2 - Download JDBC driver if not present
JAR="lib/postgresql-42.7.4.jar"
if [ ! -f "$JAR" ]; then
    echo "📥 Downloading PostgreSQL JDBC driver..."
    wget -q --show-progress -O "$JAR" https://jdbc.postgresql.org/download/postgresql-42.7.4.jar
    echo "✅ Driver downloaded."
else
    echo "✅ JDBC driver already exists, skipping download."
fi

# Step 3 - Compile
echo "🔨 Compiling..."
javac -cp "$JAR" -d out \
  src/util/DBConnection.java \
  src/model/Student.java \
  src/dao/StudentDAO.java \
  src/ui/WelcomeScreen.java \
  src/ui/RegistrationScreen.java \
  src/ui/StudentLoginScreen.java \
  src/ui/StudentDashboard.java \
  src/ui/ProfileScreen.java \
  src/ui/UpdateProfileScreen.java \
  src/ui/AdminLoginScreen.java \
  src/ui/AdminDashboard.java

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful."
    echo ""
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo " Setup done! Now run:  ./run.sh       "
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
else
    echo "❌ Compilation failed. Check errors above."
fi
