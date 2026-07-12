package com.example.demo.service.event;

import com.example.demo.endpoint.event.model.RegisterCreated;
import com.example.demo.mail.Email;
import com.example.demo.mail.Mailer;
import com.example.demo.service.CourseService;
import com.example.demo.service.UserService;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class RegisterCreatedService implements Consumer<RegisterCreated> {
  private final UserService userService;
  private final CourseService courseService;
  private final Mailer mailer;

  @Override
  @SneakyThrows
  public void accept(RegisterCreated registerCreated) {
    sendCourseConfirmationEmailToUser(
        registerCreated.getRegister().user().id(), registerCreated.getRegister().course().id());
  }

  private void sendCourseConfirmationEmailToUser(UUID userId, UUID courseId)
      throws AddressException {
    var user = userService.getById(userId);
    var course = courseService.getById(courseId);
    var to = user.email();
    var subject = "Subscription confirmation: %s".formatted(course.title());
    var htmlBody =
        """
<html>
    <body>
        <p>Hello %s,</p>
        <p>Your subscription to the course <strong>%s</strong> has been successfully confirmed.</p>
        <p>We're excited to have you with us and hope you enjoy the course.</p>
        <p>Best regards,<br>
        The Team</p>
    </body>
</html>
"""
            .formatted(user.firstName(), course.title());
    var email =
        new Email(new InternetAddress(to), List.of(), List.of(), subject, htmlBody, List.of());
    mailer.accept(email);
  }
}
