package in.coderarmy;

import in.coderarmy.service.CommentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import in.coderarmy.model.Comment;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
	public static void main(String[] args) {
    	var context = new AnnotationConfigApplicationContext(ProjectConfiguration.class);
		var comment = new Comment();
		comment.setAuthor("Laurent");
		comment.setText("Demo comment");

		var commentService = context.getBean(CommentService.class);
		commentService.publishComment(comment);
	}
}