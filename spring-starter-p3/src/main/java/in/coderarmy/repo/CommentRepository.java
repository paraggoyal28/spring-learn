package in.coderarmy.repo;

import in.coderarmy.model.Comment;

public interface CommentRepository {
	void storeComment(Comment comment);
}
