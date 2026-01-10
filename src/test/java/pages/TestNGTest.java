package pages;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import io.github.cdimascio.dotenv.Dotenv;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

@Test
public class TestNGTest {

private OpenAIClient client;

@BeforeTest
  public void Setup(){
    Dotenv de= Dotenv.load();
    String api_key=de.get("OPENAI_API_KEY");
    client=OpenAIOkHttpClient.builder().apiKey(api_key).build();
    }


    public void testLogin(){
        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                .addUserMessage("Get Page Source from https://bcbs.hubengage.com/manage/ & Get all the Locators like Id, Name, Xpath &CSS")
                .model(ChatModel.GPT_4O)
                .build();
        ChatCompletion chatCompletion = client.chat().completions().create(params);
String message=chatCompletion.choices().get(0).message().content().toString();
        System.out.println("Message From GPT :"+message);

    }

}
