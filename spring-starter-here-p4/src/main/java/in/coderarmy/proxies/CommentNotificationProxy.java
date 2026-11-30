package in.coderarmy.proxies;

import in.coderarmy.models.Comment;

public interface CommentNotificationProxy {
	void sendComment(Comment comment);
}
