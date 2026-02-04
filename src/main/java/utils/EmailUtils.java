package utils;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class EmailUtils {
    private static final String FROM_EMAIL = "kaiznhim111@gmail.com";
    private static final String PASSWORD = "ezci oucg kxgr tkpq"; // Sử dụng App Password

    public static void sendEmail(String to, String subject, String body) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
       
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, PASSWORD);
            }
        });
       
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(FROM_EMAIL));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject);
        message.setContent(body, "text/html; charset=utf-8");
       
        Transport.send(message);
    }
   
    public static void sendWelcomeEmail(String to, String fullname) {
        try {
            String subject = "Welcome to OE Entertainment!";
            String body = "<html><body style='font-family: Arial, sans-serif;'>" +
                    "<h2 style='color: #e50914;'>Chào mừng đến với OE Entertainment!</h2>" +
                    "<p>Xin chào <strong>" + fullname + "</strong>,</p>" +
                    "<p>Cảm ơn bạn đã đăng ký tài khoản tại OE Entertainment.</p>" +
                    "<p>Bạn có thể bắt đầu xem các video hài hước và chia sẻ với bạn bè ngay bây giờ!</p>" +
                    "<p><a href='http://localhost:8080/asm' style='background: #e50914; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px;'>Khám phá ngay</a></p>" +
                    "<hr>" +
                    "<p style='color: #999; font-size: 12px;'>OE Entertainment - Mang tiếng cười đến mọi nhà</p>" +
                    "</body></html>";
            sendEmail(to, subject, body);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
   
    public static void sendForgotPasswordEmail(String to, String fullname, String username, String password) {
        try {
            String subject = "Your Password Recovery - OE Entertainment";
            String body = "<html><body style='font-family: Arial, sans-serif;'>" +
                    "<h2 style='color: #e50914;'>Khôi phục mật khẩu</h2>" +
                    "<p>Xin chào <strong>" + fullname + "</strong>,</p>" +
                    "<p>Bạn đã yêu cầu khôi phục mật khẩu. Dưới đây là thông tin đăng nhập của bạn:</p>" +
                    "<div style='background: #f5f5f5; padding: 15px; border-left: 4px solid #e50914;'>" +
                    "<p><strong>Tên đăng nhập (Username):</strong> " + username + "</p>" +
                    "<p><strong>Email:</strong> " + to + "</p>" +
                    "<p><strong>Mật khẩu:</strong> " + password + "</p>" +
                    "</div>" +
                    "<p>Vui lòng đổi mật khẩu sau khi đăng nhập để tăng cường bảo mật.</p>" +
                    "<p><a href='http://localhost:8080/asm/login' style='background: #e50914; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px;'>Đăng nhập ngay</a></p>" +
                    "<hr>" +
                    "<p style='color: #999; font-size: 12px;'>OE Entertainment - Mang tiếng cười đến mọi nhà</p>" +
                    "</body></html>";
            sendEmail(to, subject, body);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
   
    public static void sendShareEmail(String to, String senderName, String videoTitle, String videoId) {
        try {
            String subject = senderName + " shared a video with you!";
            String videoUrl = "http://localhost:8080/asm/detail?id=" + videoId;
            String body = "<html><body style='font-family: Arial, sans-serif;'>" +
                    "<h2 style='color: #e50914;'>Bạn có một video được chia sẻ!</h2>" +
                    "<p><strong>" + senderName + "</strong> đã chia sẻ video \"" + videoTitle + "\" với bạn.</p>" +
                    "<div style='background: #f5f5f5; padding: 15px; margin: 20px 0;'>" +
                    "<h3>" + videoTitle + "</h3>" +
                    "<p><a href='" + videoUrl + "' style='background: #e50914; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px;'>Xem ngay</a></p>" +
                    "</div>" +
                    "<p>Truy cập OE Entertainment để xem thêm nhiều video hài hước khác!</p>" +
                    "<hr>" +
                    "<p style='color: #999; font-size: 12px;'>OE Entertainment - Mang tiếng cười đến mọi nhà</p>" +
                    "</body></html>";
            sendEmail(to, subject, body);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}