package vn.edu.sof3022.workshop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.web.context.WebApplicationContext;

@Configuration
public class ScopeConfig {

    @Bean
    public BeanIdentity singletonIdentity() {
        return new BeanIdentity("Singleton - dùng chung toàn ứng dụng");
    }

    @Bean
    @Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
    public BeanIdentity requestIdentity() {
        return new BeanIdentity("Request - tạo mới mỗi request");
    }

    @Bean
    @Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
    public BeanIdentity sessionIdentity() {
        return new BeanIdentity("Session - giữ theo phiên người dùng");
    }
}
