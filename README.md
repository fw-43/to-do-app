# To-Do App

## Run on Local
```bash
./gradlew dependencies --write-locks
./gradlew spotlessApply clean build bootRun
```

## OSV-Scanning
```bash
./gradlew dependencies --write-locks
osv-scanner scan source -L gradle.lockfile
```