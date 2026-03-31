package q3;

import q1.NotificationService;

//TODO: Remove direct dependency on SMSService
//Depend on NotificationService abstraction
//Use constructor injection
public class AppointmentManager {
    private SMSService smsService = new SMSService();

    public AppointmentManager(NotificationService smsService) {
    }

    public void notifyPatient(String message) {
        smsService.sendSMS(message);
    }
}

