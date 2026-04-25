package com.vitrana;

import com.vitrana.hilitcore.environmentselectionlibrary.config.CustomRoutingDataSource;
import com.vitrana.hilitcore.environmentselectionlibrary.config.DBConfigurations;
import com.vitrana.hilitcore.environmentselectionlibrary.exception.EnvSelectionException;
import com.vitrana.sessionGateway.config.JWTRequestFilter;
import com.vitrana.usersessionservice.config.WebSecurityConfig;
import com.vitrana.usersessionservice.filter.EncryptionRequestFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;

import brave.Tracer;
import brave.Tracing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import javax.sql.DataSource;
import java.util.Map;

@SpringBootApplication(scanBasePackages = {
        "com.vitrana.hilit.loggerService",
        "com.vitrana.hilitloggerdao.service",
        "com.vitrana.hilitloggerdao.specification",
        "com.vitrana.service",
        "com.vitrana.controller",
        "com.vitrana.hilitcoreencrypterlibrary.utilities",
        "com.vitrana.sessionGateway",
        "com.vitrana.hilitcore.cache.configuration",
        "com.vitrana.usersessionservice.Dao",
        "com.vitrana.usersessionservice.service",
        "com.vitrana.userDaoApi.service"
}
)
@EnableJpaRepositories(basePackages = {
        "com.vitrana.hilitloggerdao.repository",
        "com.vitrana.VPDService.repository",
        "com.vitrana.userDaoApi.repository",
        "com.vitrana.sessionGateway.repository",
        "com.vitrana.usersessionservice.Dao"
})
@Import(
        {
                DBConfigurations.class,
                WebSecurityConfig.class,
                EncryptionRequestFilter.class,
                JWTRequestFilter.class
        }
)
@EnableDiscoveryClient
public class Test extends SpringBootServletInitializer {
    public static void main(String[] args) {
        SpringApplication.run(Test.class, args);
    }
    @Autowired
    DBConfigurations dbConfigurations;
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(Test.class);
    }

    @Bean
    public Tracer tracer() {
        return Tracing.newBuilder().localServiceName("test-service").build().tracer();
    }

    @Bean
    public DataSource dataSource() throws EnvSelectionException {
        CustomRoutingDataSource dataSource = new CustomRoutingDataSource();
        Map<Object, Object> targets = dbConfigurations.createTargetDataSources();
        dataSource.setTargetDataSources(targets);
        if (!targets.isEmpty()) {
            dataSource.setDefaultTargetDataSource(targets.values().iterator().next());
        }
        return dataSource;
    }
}