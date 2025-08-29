package com.zt.bookkeeping.storage;

import com.zt.bookkeeping.storage.infrastructure.config.QiniuConfig;
import com.zt.bookkeeping.storage.infrastructure.config.SnowFlakeGeneratorConfig;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@MapperScan({"com.zt.bookkeeping.storage.**.db"})
@EnableConfigurationProperties({ QiniuConfig.class, SnowFlakeGeneratorConfig.class})
@Slf4j
public class StorageApplication {

	public static void main(String[] args) {
		SpringApplication.run(StorageApplication.class, args);
		log.info("存储服务启动成功");
	}

}
