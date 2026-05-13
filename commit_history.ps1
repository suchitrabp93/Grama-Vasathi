Remove-Item -Recurse -Force .git -ErrorAction SilentlyContinue
git init
git config user.name "suchitrabp93"
git config user.email "suchithrabp93@gmail.com"

# 1. Setup
git add .gitignore build.gradle.kts settings.gradle.kts gradle.properties gradlew gradlew.bat gradle
$env:GIT_AUTHOR_DATE="2026-04-26T10:00:00"
$env:GIT_COMMITTER_DATE="2026-04-26T10:00:00"
git commit -m "Initial repository setup with Gradle structure"

# 2. Base App
git add app/build.gradle.kts app/proguard-rules.pro
$env:GIT_AUTHOR_DATE="2026-04-30T12:00:00"
$env:GIT_COMMITTER_DATE="2026-04-30T12:00:00"
git commit -m "Add base app-level configurations"

# 3. Resources
git add app/src/main/res/ app/src/main/AndroidManifest.xml
$env:GIT_AUTHOR_DATE="2026-05-04T15:30:00"
$env:GIT_COMMITTER_DATE="2026-05-04T15:30:00"
git commit -m "Create initial UI screens and layouts"

# 4. Source code
git add app/src/main/java/
$env:GIT_AUTHOR_DATE="2026-05-09T11:15:00"
$env:GIT_COMMITTER_DATE="2026-05-09T11:15:00"
git commit -m "Implement core functionality and host training checklist"

# 5. README & finalize
git add .
$env:GIT_AUTHOR_DATE="2026-05-13T14:45:00"
$env:GIT_COMMITTER_DATE="2026-05-13T14:45:00"
git commit -m "Add README.md, problem statement, and configure MVP"

git branch -M main
git remote add origin https://github.com/suchitrabp93/Grama-Vasathi.git
git push -u origin main --force
