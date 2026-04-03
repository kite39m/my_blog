package com.blog.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan; // 👈 别忘了按 Alt+Enter 导入这个包

@SpringBootApplication
@MapperScan("com.blog.backend.mapper") // 👈 就是加上这一行！告诉Spring去这个包下找Mapper
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}
}