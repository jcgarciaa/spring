package springboot.readinglist;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.test.web.servlet.setup.MockMvcConfigurer;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.*;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ReadingListApplication.class)
@WebAppConfiguration
public class MockMvcWebTests {
	@Autowired
	private WebApplicationContext webContext;
	private MockMvc mockMvc;

	@Before
	public void setupMockMvc() {
		mockMvc = MockMvcBuilders.webAppContextSetup(webContext).apply(springSecurity()).build();
	}

	@Test
	@WithUserDetails("charlie")
	public void homePageAuthenticatedUser() throws Exception {
		Reader sampleReader = new Reader();
		sampleReader.setUsername("charlie");
		sampleReader.setPassword("password");
		sampleReader.setFullname("Charlie Mays");

		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(view().name("readingList"))
				.andExpect(model().attribute("reader", samePropertyValuesAs(sampleReader)))
				.andExpect(model().attributeExists("books"))
				.andExpect(model().attribute("books", empty()));
	}

	@Test
	public void homePageUnauthenticatedUser() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().is3xxRedirection())
				.andExpect(header().string("Location", "http://localhost/login"));
	}

	@Test
	public void postBook() throws Exception {
		Book sampleBook = new Book();
		sampleBook.setId(1L);
		sampleBook.setReader("charlie");
		sampleBook.setTitle("BOOK TITLE");
		sampleBook.setAuthor("BOOK AUTHOR");
		sampleBook.setIsbn("1234567890");
		sampleBook.setDescription("DESCRIPTION");

		mockMvc.perform(post("/readingList")
				.contentType(MediaType.APPLICATION_FORM_URLENCODED)
				.param("title", sampleBook.getTitle())
				.param("author", sampleBook.getAuthor())
				.param("isbn", sampleBook.getIsbn())
				.param("description", sampleBook.getDescription()))
				.andExpect(status().is3xxRedirection())
				.andExpect(header().string("location", "/readingList"));

		mockMvc.perform(get("/readingList"))
				.andExpect(status().isOk())
				.andExpect(view().name("readingList"))
				.andExpect(model().attributeExists("books"))
				.andExpect(model().attribute("books", hasSize(1)))
				.andExpect(model().attribute("books", samePropertyValuesAs(sampleBook)));
	}
}
