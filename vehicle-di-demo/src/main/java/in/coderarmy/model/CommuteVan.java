package in.coderarmy.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("CommuteVan")
public class CommuteVan extends Vehicle {

	@Autowired
	public CommuteVan(@Qualifier("dieselEngine") Engine engine) {
		super("City Shuttle Van", engine);
	}
}
