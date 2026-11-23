package org.test.bookpub;

import org.jspecify.annotations.Nullable;
import org.springframework.format.Formatter;
import org.test.bookpub.entity.Book;
import org.test.bookpub.repository.BookRepository;

import java.text.ParseException;
import java.util.Locale;

public class BookFormatter implements Formatter<Book> {
	private BookRepository bookRepository;
	public BookFormatter(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	@Override
	public @Nullable Book parse(String bookIdentifier, Locale locale) throws ParseException {
		Book book = bookRepository.findBookByIsbn(bookIdentifier);
		return book != null ? book : bookRepository.findById(Long.valueOf(bookIdentifier)).orElse(null);
	}
	@Override
	public String print(Book book, Locale locale) {
		return book.getIsbn();
	}
}
