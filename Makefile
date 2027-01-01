run:
	rm -rf gradle.lockfile
	./gradlew dependencies --write-locks
	./gradlew spotlessApply clean build bootRun

osv:
	rm -rf gradle.lockfile
	./gradlew dependencies --write-locks
	osv-scanner scan source -L gradle.lockfile
