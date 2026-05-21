#!/bin/bash
echo "🔨 Recompiling Student Portal..."

javac -cp "lib/postgresql-42.7.4.jar" -d out \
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
    echo "✅ Done! Run the app with:  ./run.sh"
else
    echo "❌ Compilation failed. Check errors above."
fi
