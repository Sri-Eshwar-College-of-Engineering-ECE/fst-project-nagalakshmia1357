package com.rental.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import com.rental.entity.RentPayment;
import com.rental.repository.RentPaymentRepository;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final JavaMailSender mailSender;
    private final RentPaymentRepository paymentRepository;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setFrom(fromEmail);
            msg.setTo(to);
            msg.setSubject(subject);
            msg.setText(body);
            mailSender.send(msg);
            log.info("Email sent to {}", to);
        } catch (Exception e) {
            log.error("Failed to send email to {}: {}", to, e.getMessage());
        }
    }

    public void sendWhatsApp(String toPhone, String message) {
        log.info("[WhatsApp] To: {} | Message: {}", toPhone, message);
    }

    public void sendSms(String toPhone, String message) {
        log.info("[SMS] To: {} | Message: {}", toPhone, message);
    }

    @Scheduled(cron = "0 0 9 * * *")
    public void sendRentReminders() {
        LocalDate reminderDate = LocalDate.now().plusDays(3);
        List<RentPayment> upcoming = paymentRepository.findPaymentsDueBetween(LocalDate.now(), reminderDate);
        upcoming.stream()
                .filter(p -> p.getStatus() == RentPayment.PaymentStatus.PENDING)
                .forEach(p -> {
                    String tenantEmail = p.getLease().getTenant().getUser().getEmail();
                    String tenantPhone = p.getLease().getTenant().getUser().getPhone();
                    String msg = String.format(
                            "Reminder: Your rent of %.2f is due on %s. Please pay on time.",
                            p.getAmountDue(), p.getDueDate());
                    sendEmail(tenantEmail, "Rent Due Reminder", msg);
                    if (tenantPhone != null) sendWhatsApp(tenantPhone, msg);
                });
        log.info("Sent {} rent reminders", upcoming.size());
    }
}
