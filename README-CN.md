# CNKD NEXT 最小 V2 插件

打开 [MinimalPlugin.java](minimal-plugin/src/main/java/net/cnkd/example/MinimalPlugin.java) 和 [plugin.json](minimal-plugin/src/main/resources/plugin.json) 即可看到完整入口。插件使用 JDK 17 构建，产物目标为 Java 11，使用随仓库附带的 API 1.3.0 编译。进房发送 `.hello` 会收到 `Hello from CNKD NEXT`。

~~~powershell
.\gradlew.bat :minimal-plugin:jar
java -jar tools/cnkd-plugin-tool.jar validate minimal-plugin/build/libs/cnkd-minimal-command-plugin-1.0.0.jar --server-api 1.3.0
~~~

Linux 可以把首行换成 `sh ./gradlew :minimal-plugin:jar`。也可以直接下载 [Release JAR](https://github.com/YiChex/cnkd-next-plugin-examples/releases)。

停服后把 JAR 放入测试服的 `data/plugins/`。对所有外部插件重新生成批准锁，确认保留现有插件条目，再启动测试服。

~~~sh
java -jar tools/cnkd-plugin-tool.jar lock /path/to/server/data/plugins --server-api 1.3.0 --approved-by owner --output plugin-lock.next.json
~~~

审阅生成的文件后，将其安装为该实例的 `plugin-lock.json`。在控制台检查 `plugins example.minimal`，应显示 `ACTIVE`。移除时停服、移走 JAR，并为剩余插件更新锁。进阶 Java、Kotlin 示例位于对应模板目录，同一实例使用其中一个打招呼示例即可。
