package in.coderarmy.repo;

import in.coderarmy.models.Comment;

public interface CommentRepository {
	void storeComment(Comment comment);
}
