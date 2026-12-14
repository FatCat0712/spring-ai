package com.javatechie.spring_openai_demo;

import com.javatechie.spring_openai_demo.service.ChatService;
import org.junit.jupiter.api.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.evaluation.FactCheckingEvaluator;
import org.springframework.ai.chat.evaluation.RelevancyEvaluator;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.document.Document;
import org.springframework.ai.evaluation.EvaluationRequest;
import org.springframework.ai.evaluation.EvaluationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;

@SpringBootTest
@TestPropertySource(properties = {
	"spring.ai.openai.api-key=${OPENAI_API_KEY:test-key}",
	"spring.ai.openai.chat.model=gpt-5.4",
	"logging.level.org.springframework.ai=DEBUG"
})
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class SpringOpenaiDemoApplicationTests {

	@Autowired
	private ChatService chatService;

	@Autowired
	private ChatModel chatModel;

	// Evaluator to check if the AI response is relevant to the question
	private RelevancyEvaluator relevancyEvaluator;

	// Evaluator to check if the AI response is factually correct based on a given document
	private FactCheckingEvaluator factCheckingEvaluator;

	@BeforeAll
	void init() {
		ChatClient.Builder chatClientBuilder = ChatClient.builder(chatModel)
				.defaultAdvisors(new SimpleLoggerAdvisor());
		this.relevancyEvaluator = new RelevancyEvaluator(chatClientBuilder);
		this.factCheckingEvaluator = FactCheckingEvaluator.builder(chatClientBuilder).build();
	}

	@Test
	@DisplayName("Should return answer for valid questions")
	@Timeout(30)
	public void testShouldReturnRelevantAnswer() {
		//given
		String question = "What is the capital of France";

		//when
		String aiResponse = chatService.chatWithAI(question);

		EvaluationResponse evaluationResponse = relevancyEvaluator
				.evaluate(new EvaluationRequest(question, aiResponse));

		System.out.println("Response" + evaluationResponse);
		System.out.println("Score" + evaluationResponse.getScore());

		Assertions.assertTrue(evaluationResponse.isPass());
		Assertions.assertTrue(evaluationResponse.getScore() > 0.8);
	}

	@Test
	@DisplayName("Should return incorrect answer for valid question")
	@Timeout(30)
	public void testShouldReturnIrrelevantAnswer() {
		// given
		String question = "What is the capital of France ?";
		String aiResponse = "The capital of France is a delicious croissant";

		// when
		// String aiResponse = chatService.chatWithAI(question);

		EvaluationResponse evaluationResponse = relevancyEvaluator
				.evaluate(new EvaluationRequest(question, aiResponse));

		System.out.println("Response: " + evaluationResponse);
		System.out.println("Score: " + evaluationResponse.getScore());

		Assertions.assertFalse(evaluationResponse.isPass());
		Assertions.assertTrue(evaluationResponse.getScore() < 0.8);
	}

	@Test
	@DisplayName("Should pass fact check for correct answer")
	public void testShouldPassFactCheck() {
		//given
		String question = "Who is the CEO of Tesla ?";
		String aiResponse = chatService.chatWithAI(question);

		String document = "Elon Musk is the CEO of Tesla";

		EvaluationResponse evaluationResponse = factCheckingEvaluator
				.evaluate(new EvaluationRequest(question, List.of(new Document(document)), aiResponse));

		System.out.println("Fact checking score: " + evaluationResponse.getScore());

		Assertions.assertTrue(evaluationResponse.isPass());
	}



}
