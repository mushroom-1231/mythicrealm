# Last build

- status: success
- commit: c37d40574f258a4df8afc1caf4e3b0563c0adabf
- time: 2026-12-26T13:31:29Z

## head
```
== stage: restore textures ==
== stage: gradle build ==
To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/8.10.2/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
Daemon will be stopped at the end of the build 

> Configure project :
Creating Minecraft artifacts without recompilation.

> Task :createMinecraftArtifacts
Loaded 131 artifacts from /home/runner/work/mythicrealm/mythicrealm/build/tmp/createMinecraftArtifacts/nfrt_artifact_manifest.properties
[1m*** Started working on [4mdownloadJson[0m[0m
 [1m[92m✓[0m Completed [4mdownloadJson[0m in 0.02s
[1m*** Started working on [4mdownloadServer[0m[0m
[1m*** Started working on [4mdownloadClient[0m[0m
[1m*** Started working on [4mdownloadClientMappings[0m[0m
 [1m[92m✓[0m Completed [4mdownloadServer[0m in 0.03s
 [1m[92m✓[0m Completed [4mdownloadClient[0m in 0.03s
 [1m[92m✓[0m Completed [4mdownloadClientMappings[0m in 0.03s
[1m*** Started working on [4mmergeMappings[0m[0m
 [1m[92m♻[0m Used cache of [4mmergeMappings[0m in 0.00s
[1m*** Started working on [4mstripClient[0m[0m
 [1m[92m♻[0m Used cache of [4mstripClient[0m in 0.00s
[1m*** Started working on [4mextractServer[0m[0m
 [1m[92m♻[0m Used cache of [4mextractServer[0m in 0.00s
[1m*** Started working on [4mstripServer[0m[0m
 [1m[92m♻[0m Used cache of [4mstripServer[0m in 0.00s
[1m*** Started working on [4mmerge[0m[0m
 [1m[92m♻[0m Used cache of [4mmerge[0m in 0.00s
[1m*** Started working on [4mrename[0m[0m
 [1m[92m♻[0m Used cache of [4mrename[0m in 0.00s
[1m*** Started working on [4mbinaryPatch[0m[0m
 [1m[92m♻[0m Used cache of [4mbinaryPatch[0m in 0.00s
[1m*** Started working on [4mcopyUnpatchedClasses[0m[0m
 [1m[92m♻[0m Used cache of [4mcopyUnpatchedClasses[0m in 0.00s
[1m*** Started working on [4mapplyDevTransforms[0m[0m
 [1m[92m♻[0m Used cache of [4mapplyDevTransforms[0m in 0.00s
[1m*** Started working on [4mbinaryWithNeoForge[0m[0m
 [1m[92m♻[0m Used cache of [4mbinaryWithNeoForge[0m in 0.00s
Total runtime: 0.84s


> Task :compileJava
/home/runner/work/mythicrealm/mythicrealm/src/main/java/com/mythicrealm/datagen/DataGenerators.java:14: warning: [removal] bus() in EventBusSubscriber has been deprecated and marked for removal
@EventBusSubscriber(modid = MythicRealm.MODID, bus = EventBusSubscriber.Bus.MOD)
                                               ^
/home/runner/work/mythicrealm/mythicrealm/src/main/java/com/mythicrealm/datagen/DataGenerators.java:14: warning: [removal] Bus in EventBusSubscriber has been deprecated and marked for removal
@EventBusSubscriber(modid = MythicRealm.MODID, bus = EventBusSubscriber.Bus.MOD)
                                                                       ^
2 warnings

> Task :processResources
> Task :classes
> Task :jarJar NO-SOURCE
> Task :jar
> Task :assemble
> Task :compileTestJava NO-SOURCE
> Task :processTestResources NO-SOURCE
> Task :testClasses UP-TO-DATE
> Task :test NO-SOURCE
> Task :check UP-TO-DATE
> Task :build
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run-1798291871628.json

BUILD SUCCESSFUL in 19s
4 actionable tasks: 4 executed
== stage: done ==
total 24
-rw-r--r-- 1 runner runner 22979 Dec 26 13:31 mythicrealm-0.1.0.jar
```
## tail
```
@EventBusSubscriber(modid = MythicRealm.MODID, bus = EventBusSubscriber.Bus.MOD)
                                               ^
/home/runner/work/mythicrealm/mythicrealm/src/main/java/com/mythicrealm/datagen/DataGenerators.java:14: warning: [removal] Bus in EventBusSubscriber has been deprecated and marked for removal
@EventBusSubscriber(modid = MythicRealm.MODID, bus = EventBusSubscriber.Bus.MOD)
                                                                       ^
2 warnings

> Task :processResources
> Task :classes
> Task :jarJar NO-SOURCE
> Task :jar
> Task :assemble
> Task :compileTestJava NO-SOURCE
> Task :processTestResources NO-SOURCE
> Task :testClasses UP-TO-DATE
> Task :test NO-SOURCE
> Task :check UP-TO-DATE
> Task :build
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run-1798291871628.json

BUILD SUCCESSFUL in 19s
4 actionable tasks: 4 executed
== stage: done ==
total 24
-rw-r--r-- 1 runner runner 22979 Dec 26 13:31 mythicrealm-0.1.0.jar
```
