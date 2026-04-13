package org.demo.config;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.util.Collections;

/**
 * 直接运行就行 不用启动项目
 */
public class CodeGenerator {

    // 数据库配置
    private static final String URL = "jdbc:mysql://localhost:3306/demo?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Lyq123456.";

    // 生成路径（根据你的包结构调整）
//    private static final String PROJECT_PATH = System.getProperty("user.dir");
    private static final String PROJECT_PATH = System.getProperty("user.dir")+"/02-mybatis/02-mybatis-plus-generate";
    private static final String PACKAGE_NAME = "org.demo.database";

    public static void main(String[] args) {
        FastAutoGenerator.create(URL, USERNAME, PASSWORD)
                .globalConfig(builder -> {
                    builder
//                        .author("YourName") // 设置作者

//                        .enableSwagger()    // 开启 Swagger 注解（可选）
                        .fileOverride()     // 覆盖已有文件
                        .outputDir(PROJECT_PATH + "/src/main/java"); // 代码输出目录
                })
                .packageConfig(builder -> {
                    builder
                        .parent(PACKAGE_NAME) // 父包名
                        .entity("entity")     // Entity 包名
                        .mapper("mapper")
                        .service("service")
                        .serviceImpl("service.impl")
                        .controller("controller")
                        .pathInfo(Collections.singletonMap(OutputFile.xml,
                                PROJECT_PATH + "/src/main/resources/mapper")); // Mapper XML 路径
                })
                .strategyConfig(builder -> {
                    builder
                        .addInclude("sys_user", "sys_role","sys_user_role","sys_menu","sys_role_menu") // 要生成的表名，多个用逗号分隔或多次调用 addInclude
//                        .addInclude("sys_log", "sys_dict_data","sys_dict_type") // 要生成的表名，多个用逗号分隔或多次调用 addInclude
//                        .addTablePrefix("t_", "sys_") // 去除表前缀（如 t_user → User）

                        // Entity 策略
                        .entityBuilder()
//                            .enableLombok()
                            .enableTableFieldAnnotation()
                            .logicDeleteColumnName("is_del") // 逻辑删除字段
//                            .versionColumnName("version")     // 乐观锁字段

                        // Mapper 策略
                        .mapperBuilder()
                            .enableMapperAnnotation()
                            .enableBaseResultMap()
                            .enableBaseColumnList()

                        // Service 策略
                        .serviceBuilder()
                            .formatServiceFileName("%sService")

                        // Controller 策略
                        .controllerBuilder()
                            .enableRestStyle(); // 生成 @RestController
                })
                .templateEngine(new FreemarkerTemplateEngine()) // 使用 Freemarker 模板
                .execute();



    }




}