package in.coderarmy;

import in.coderarmy.models.Comment;
import in.coderarmy.service.CommentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(ProjectConfiguration.class);
		Comment comment = new Comment();
		comment.setAuthor("LaurentL");
		comment.setText("Demo comment");

		CommentService commentService = context.getBean(CommentService.class);
		CommentService cs2 = context.getBean(CommentService.class);
		System.out.println(commentService == cs2);
	}
}