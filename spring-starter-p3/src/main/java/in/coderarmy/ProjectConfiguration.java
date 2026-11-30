package in.coderarmy;

import in.coderarmy.proxies.EmailCommentNotificationProxy;
import in.coderarmy.repo.DBCommentRepository;
import in.coderarmy.service.CommentService;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackageClasses = {CommentService.class, EmailCommentNotificationProxy.class, DBCommentRepository.class})
public class ProjectConfiguration {
}
