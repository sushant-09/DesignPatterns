package creational.factory;

public class NotificationFactory {

    public static Notification createNotification(NotificationType notificationType){
        if(notificationType == NotificationType.PUSH){
            return new PushNotification();
        }
        else if (notificationType == NotificationType.EMAIL) {
            return new EmailNotification();
        }
        else if (notificationType == NotificationType.SMS){
            return new SmsNotification();
        }
        throw new IllegalArgumentException("Unsupported notification type: " + notificationType);
    }

}
