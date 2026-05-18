package cn.edu.mbg;

import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.config.*;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.io.File;
import java.util.ResourceBundle;

/**
 * MyBatis-Plus Generator https://mp.baomidou.com/guide/config.html
 */
public class Generator {

    // 工程路径
    private static final String PATH = System.getProperty("user.dir");
    // 模块名
    private static final String MODULE = "/mbg/%s-mbg/src/main/java";
    // 包名
    private static final String PACKAGE = "cn.edu.%s";

    // 读取resources目录下的properties文件。
    public static void main(String[] args) {
        genAll();
    }

    public static void genAll() {
        File f = new File(PATH + "/mbg/generator/src/main/resources");
        File[] fileArray = f.listFiles();
        assert fileArray != null;
        for (File file : fileArray) {
            if (file.getName().endsWith(".properties")) {
                String name = file.getName().split("\\.")[0];
                gen(name);
            }
        }
    }

    // name.properties 执行mbg自动生成数据库代码。
    public static void gen(String name) {
        final ResourceBundle rb = ResourceBundle.getBundle(name);
        String outputDir = PATH + String.format(MODULE, name);
        String parent = String.format(PACKAGE, name);
        String url = rb.getString("spring.datasource.url");
        String username = rb.getString("spring.datasource.username");
        String password = rb.getString("spring.datasource.password");
        String driverName = rb.getString("spring.datasource.driver-class-name");
        String[] includes = rb.getString("mbg.include").split(",");
        execute(outputDir, parent, url, username, password, driverName, includes);
    }

    public static void execute(String outputDir, String parent,
                               String url, String username, String password, String driverName,
                               String[] includes) {
        // 代码生成器
        AutoGenerator mpg = new AutoGenerator();

        // 全局配置
        GlobalConfig globalConfig = new GlobalConfig();
        globalConfig.setOutputDir(outputDir);
        globalConfig.setOpen(false);
        globalConfig.setFileOverride(true);
        globalConfig.setServiceName("%sService");
        globalConfig.setServiceImplName("%sServiceImpl");
        globalConfig.setDateType(DateType.ONLY_DATE); // mybatis-plus druid LocalDate冲突
        mpg.setGlobalConfig(globalConfig);

        // dataSource配置
        DataSourceConfig dataSourceConfig = new DataSourceConfig();
        dataSourceConfig.setUrl(url);
        dataSourceConfig.setUsername(username);
        dataSourceConfig.setPassword(password);
        dataSourceConfig.setDriverName(driverName);
        mpg.setDataSource(dataSourceConfig);

        // package配置
        PackageConfig packageConfig = new PackageConfig();
        packageConfig.setParent(parent); // 生成目录
        mpg.setPackageInfo(packageConfig);

        // template配置
        TemplateConfig templateConfig = new TemplateConfig();
        templateConfig.setXml(null);
        templateConfig.setEntity("templates/entity.java");
        templateConfig.setMapper("templates/mapper.java");
        templateConfig.setService("templates/service.java");
        templateConfig.setServiceImpl("templates/serviceImpl.java");
        templateConfig.setController(null);
        mpg.setTemplate(templateConfig);

        // strategy配置
        StrategyConfig strategyConfig = new StrategyConfig();
        // 映射指定的表
        strategyConfig.setInclude(includes);
        strategyConfig.setNaming(NamingStrategy.underline_to_camel);
        strategyConfig.setColumnNaming(NamingStrategy.underline_to_camel);
        strategyConfig.setEntityLombokModel(true);
        strategyConfig.setChainModel(true);
        mpg.setStrategy(strategyConfig);

        // 模板引擎
        mpg.setTemplateEngine(new FreemarkerTemplateEngine());

        // RUN!!!
        mpg.execute();
    }
}
