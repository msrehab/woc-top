package it.unibo.msrehab;


import org.simplejavamail.api.email.Email;
import org.simplejavamail.api.mailer.Mailer;
import org.simplejavamail.api.mailer.config.TransportStrategy;
import org.simplejavamail.email.EmailBuilder;
import org.simplejavamail.mailer.MailerBuilder;


public class MailTest
{
    static String appPassword = "eioazsyyhtmtgwjo";

    public static void main(String[] args) throws Exception
    {
        useSimpleMail();
    }

    public static void useSimpleMail() throws Exception
    {
        Email email = EmailBuilder.startingBlank()
                .from("msrehabmail@gmail.com")
                .to("msrehabmail@gmail.com")
                .withSubject("Email with Plain Text!")
                .withPlainText("This is a test email sent using SJM.")
                .buildEmail();

        Mailer mailer = MailerBuilder
                .withSMTPServer("smtp.gmail.com", 587, "msrehabmail@gmail.com", appPassword)
                .withTransportStrategy(TransportStrategy.SMTP_TLS)
                .withSessionTimeout(120000)
                .buildMailer();

        mailer.sendMail(email).thenRun(() ->
        {
            try
            {
                mailer.close();
            }
            catch (Exception ignored){}
        });

    }

}

