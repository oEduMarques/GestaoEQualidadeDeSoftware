package email;

import static org.mockito.Mockito.mock;

public class EmailManagerTeste {
    EmailService mockEmailService = mock(EmailService.class);

    EmailManager emailManager = new EmailManager(mockEmailService);

    emailManager.sendWelcomeEmail("dickvigarista@gmail.com");
}
