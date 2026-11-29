package in.coderarmy;

import in.coderarmy.model.Parrot;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.function.Supplier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
	public static void main(String[] args) {
		var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

//		Parrot p = context.getBean("parrot1", Parrot.class);
//		System.out.println(p.getName());
//
//
//		String s = context.getBean(String.class);
//		System.out.println(s);
//
//		Parrot p2 = context.getBean("parrot2", Parrot.class);
//		System.out.println(p2.getName());

		Parrot x = new Parrot();
		x.setName("Kiki");
		Supplier<Parrot> parrotSupplier = () -> x;
		context.registerBean("kiki", Parrot.class, parrotSupplier);

		Parrot myParrot = context.getBean(Parrot.class);
		System.out.println(myParrot.getName());
	}
}