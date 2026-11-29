package in.codemainfleetapp;

import in.coderarmy.DispatchController;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = "in.coderarmy")
public class FleetApplication {
	public static void main(String[] args) {
		try (AnnotationConfigApplicationContext ctx =
				 new AnnotationConfigApplicationContext(FleetApplication.class)) {
			DispatchController controller = ctx.getBean(DispatchController.class);
			controller.dispatchAll();
		}
	}
}
