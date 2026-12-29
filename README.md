# To-Do App

## Run on Local
```bash
rm -rf gradle.lockfile
./gradlew dependencies --write-locks
./gradlew spotlessApply clean build bootRun
```

## OSV-Scanning
```bash
rm -rf gradle.lockfile
./gradlew dependencies --write-locks
osv-scanner scan source -L gradle.lockfile
```