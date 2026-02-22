package com.mtm.runner;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.mtm.entity.Author;
import com.mtm.entity.Book;
import com.mtm.repository.AuthorRepository;
import com.mtm.repository.BookRepository;
@Component
public class MyRunner implements CommandLineRunner {

	
	@Autowired
	BookRepository bookRepo;
	
	@Autowired
	AuthorRepository authorRepo;
	
	@Override
	@Transactional
	public void run(String... args) throws Exception {
		/*
		Book b1 = new Book();
		b1.setBookId(1); b1.setBookName("java beginner");
		
		
		Author a1 = new Author();
		a1.setAuthorId(101); a1.setAuthorName("A");
		 
		Author a2 = new Author();
		a2.setAuthorId(102); a2.setAuthorName("B");
		
		Set<Author> authors= new HashSet<>();
		authors.add(a1);
		authors.add(a2);
		b1.setAuthors(authors);
		bookRepo.save(b1);
		 */
		//add a new book to the collection of books of an author
		/*
		Book b2 = new Book();
		b2.setBookId(2); b2.setBookName("Learn Boot");
		Author a=authorRepo.findById(101).get();
		Set<Book> books =a.getBooks();
		books.add(b2);
		*/
	
		//add a new author to the collection of authors of a book
		
		Author a3 = new Author();
		a3.setAuthorId(103); a3.setAuthorName("C");
		Book b = bookRepo.findById(1).get();
		Set<Author> authors= b.getAuthors();
		authors.add(a3);
		
		//delete an author with id 101	
		//authorRepo.deleteById(101);
	}

}
