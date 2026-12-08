package example.messaging;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sqs.SqsClient;

@Configuration
public class AwsClients {
    @Bean SnsClient snsClient() { return SnsClient.builder().region(Region.of(required("AWS_REGION"))).build(); }
    @Bean SqsClient sqsClient() { return SqsClient.builder().region(Region.of(required("AWS_REGION"))).build(); }
    private static String required(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) throw new IllegalStateException(name + " is required");
        return value;
    }
}
