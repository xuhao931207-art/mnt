# crs-cli recovered project

这是根据 `crs-cli-0.0.1-SNAPSHOT.jar` 进行的尽力恢复版 Maven 工程。

## 已恢复内容
- 标准 Maven 目录结构（`src/main/java` / `src/main/resources`）
- 原 jar 中的资源文件（`excel/*.xml`、`application.yml`、`logback.xml`）
- 大部分 DTO / Entity 的字段结构、构造器、getter / setter
- `Main`、`ExcelDateCellHelper`、`RandomNumberUtil` 的可读源码恢复
- 原始 `pom.xml`、`MANIFEST.MF`、复杂类 `javap` 输出放入 `decompile-reference/`

## 未能无损恢复的部分
当前环境无法直接使用成熟 Java 反编译器对复杂方法体做高保真恢复，因此以下类采用了“可编译近似恢复”：
- `pwc.tax.crs.cli.utils.CRSUtil`
- `pwc.tax.crs.cli.utils.ValidateParamHelper`

这些类的原始字节码反汇编结果已保存到 `decompile-reference/*.javap.txt`，便于后续人工补全。

## 说明
1. 原 jar 内部 `pom.xml` 依赖一个不可用的企业父 POM：`pwc.taxtech:fs-app:0.0.1-SNAPSHOT`。当前工程已改为独立 Maven POM，保留主程序可导入结构。
2. 由于你提供的是 `lib` 文件清单，而不是实际依赖 jar，本工程的 `pom.xml` 仅补入了恢复源码编译所需的最小依赖。
3. `pwc.tax.common.dto.PagingDto` 与 `pwc.tax.common.exceptions.BusinessException` 为恢复工程可编译而补建的本地桩类。
