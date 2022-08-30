# target-platform
	target-platform是设置插件项目的依赖其他的插件的总集合，即，插件项目中依赖的所有其他插件，
	都必须在target-platform定义的集合内选择，在target-platform之外的插件不可见。

## 介绍

target-platform.target

主要有两个目录（Eclipse和pi2-lib-bundle）如下：

```
		<location path="/Applications/Eclipse.app/Contents/Eclipse" type="Directory"/>
		<location path="/Users/bbstone/workdir/workspaces/workspaceOpenPro/pi2-lib-bundle" type="Directory"/>
```


### Eclipse目录

	Eclipse目录是指向安装Eclipse的路径，使用的Eclipse IDE 版本信息如下：
	
	
```
Eclipse IDE for RCP and RAP Developers (includes Incubating components)

Version: 2022-06 (4.24.0)
Build id: 20220609-1112
```

### pi2-lib-bundle

	（TODO： 由于当前处于开发阶段，版本尚未稳定，等版本稳定后，再将实际依赖的第三方bundle上传到项目源码目录或上传到另外新创建的一个库）
	依赖的第三方的bundle如下：
	
	
```
pi2-lib-bundle
└── plugins
    ├── commons-beanutils-1.9.3.jar
    ├── commons-codec-1.15.jar
    ├── commons-collections-3.2.2.jar
    ├── commons-configuration2-2.2.jar
    ├── commons-lang3-3.9.jar
    ├── commons-logging-1.2.jar
    ├── fast-md5_2.7.1.jar
    ├── gson-2.8.6.jar
    ├── hutool-all_5.8.1.jar
    ├── jackson-annotations-2.10.2.jar
    ├── jackson-core-2.10.2.jar
    ├── jackson-databind-2.10.2.jar
    ├── jackson-datatype-jdk8-2.10.2.jar
    ├── jackson-datatype-jsr310-2.10.2.jar
    ├── jackson-module-parameter-names-2.10.2.jar
    ├── logback-classic-1.2.3.jar
    ├── logback-core-1.2.3.jar
    ├── netty-all_4.1.42.jar
    ├── org.jkiss.dbeaver.model-1.0.173-SNAPSHOT.jar
    ├── org.jkiss.utils-2.1.167-SNAPSHOT.jar
    ├── pisces2-cmm_1.0.0.jar
    ├── pisces2-server_1.0.0.jar
    └── slf4j-api-1.7.30.jar
```

## 其他说明
