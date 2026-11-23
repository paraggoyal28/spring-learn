package org.test.bookpub;

import org.springframework.util.StringUtils;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.test.bookpub.model.ISBN;

import java.beans.PropertyEditorSupport;

public class IsbnEditor extends PropertyEditorSupport {
	@Override
	public void setAsText(String text) throws IllegalArgumentException {
		if (StringUtils.hasText(text)) {
			setValue(new ISBN(text.trim()));
		} else {
			setValue(null);
		}
	}

	@Override
	public String getAsText() {
		ISBN isbn = (ISBN) getValue();
		if (isbn != null) {
			return isbn.getIsbn();
		} else {
			return "";
		}
	}

	@InitBinder
	public void initBinder(WebDataBinder binder) {
		binder.registerCustomEditor(ISBN.class, new IsbnEditor());
	}
}
