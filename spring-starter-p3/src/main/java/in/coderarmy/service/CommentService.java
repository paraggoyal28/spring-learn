package in.coderarmy.service;

import in.coderarmy.model.Comment;
import in.coderarmy.proxies.CommentNotificationProxy;
import in.coderarmy.repo.CommentRepository;
import org.springframework.stereotype.Component;

@Component
public class CommentService {
	private final CommentRepository commentRepository;
	private final CommentNotificationProxy commentNotificationProxy;

	public CommentService(CommentRepository commentRepository,
						  CommentNotificationProxy commentNotificationProxy) {
		this.commentNotificationProxy = commentNotificationProxy;
		this.commentRepository = commentRepository;
	}

	public void publishComment(Comment comment) {
		commentRepository.storeComment(comment);
		commentNotificationProxy.sendComment(comment);
	}
}
