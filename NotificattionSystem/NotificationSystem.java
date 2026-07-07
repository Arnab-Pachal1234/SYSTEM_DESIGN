package NotificattionSystem;

import java.util.*;



public class NotificationSystem {

    // ================= NOTIFICATION =================

    public interface INotification {
        String getContent();
    }

     class SimpleNotification implements INotification {

        private String text;

        SimpleNotification(String text) {
            this.text = text;
        }

        @Override
        public String getContent() {
            return text;
        }
    }

    // ================= DECORATOR =================

   abstract class InotificationDecorator
            implements INotification {

        protected INotification noti;

        InotificationDecorator(INotification curr) {
            this.noti = curr;
        }
    }

  class TimeStampDecorator
            extends InotificationDecorator {

        TimeStampDecorator(INotification curr) {
            super(curr);
        }

        @Override
        public String getContent() {

            String prev = noti.getContent();

            return prev + " [12-PM]";
        }
    }

   class SignatureDecorator
            extends InotificationDecorator {

        SignatureDecorator(INotification curr) {
            super(curr);
        }

        @Override
        public String getContent() {

            String prev = noti.getContent();

            return prev + " @Arnab";
        }
    }

    // ================= OBSERVER =================

    interface Iobserver {
        void update(INotification not);
    }

 abstract class Observer implements Iobserver {

        protected String name;

        Observer(String s) {
            this.name = s;
        }
    }

    class Logger extends Observer {

        StringBuilder text;

        Logger(String n) {
            super(n);
            this.text = new StringBuilder();
        }

        @Override
        public void update(INotification i) {

            System.out.println(
                    "\nThis is for " + super.name
            );

            text.append(i.getContent()).append("\n");

            System.out.println(
                    "Logging : \n" + text.toString()
            );
        }
    }
 class NotificaionEngine extends Observer {

        StringBuilder text;
        IStrategy sms = new SMSService();
        IStrategy email =new EmailService();
        NotificaionEngine(String n) {
            super(n);
            this.text = new StringBuilder();
        }

        @Override
        public void update(INotification i) {
             System.out.println(
                    "\nThis is for " + super.name
            );

            sms.sendNotification(i);
            email.sendNotification(i);
           
        }
    }

    // ================= STRATEGY =================

    interface IStrategy {
        void sendNotification(INotification n);
    }

     class EmailService implements IStrategy {

        @Override
        public void sendNotification(INotification i) {

            System.out.println(
                    "\nSending By Email : "
            );

            System.out.println(i.getContent());
        }
    }

    class SMSService implements IStrategy {

        @Override
        public void sendNotification(INotification n) {

            System.out.println(
                    "\nSending By SMS : "
            );

            System.out.println(n.getContent());
        }
    }

 
    // ================= OBSERVABLE =================

    interface IObservable {

        void add(Iobserver i);

        void remove(Iobserver i);

        void Notify();
    }

class NotificationObservable
            implements IObservable {

        private List<Iobserver> observers;

        private INotification currNotification;

        NotificationObservable() {

            currNotification = null;

            observers = new ArrayList<>();
        }

        @Override
        public void add(Iobserver i) {

            if (!observers.contains(i)) {

                observers.add(i);

                System.out.println(
                        "Observer Added"
                );
            }
        }

        @Override
        public void remove(Iobserver i) {

            if (observers.contains(i)) {

                observers.remove(i);

                System.out.println(
                        "Observer Removed"
                );
            }
        }

        @Override
        public void Notify() {

            for (Iobserver i : observers) {

                i.update(currNotification);
            }
        }

        public INotification getNotification() {
            return currNotification;
        }

        public void setNotification(
                INotification curr
        ) {

            this.currNotification = curr;

            Notify();
        }
    }

    // ================= SERVICE =================

    class NotificationService {

        private List<INotification> list;

        NotificationObservable not;

        NotificationService(
                NotificationObservable not
        ) {

            this.not = not;

            list = new ArrayList<>();
        }

        void sendNotification(
                INotification curr
        ) {

            list.add(curr);

            not.setNotification(curr);
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

         NotificationSystem main =
            new NotificationSystem();

    // ================= CREATE OBSERVABLE =================

    NotificationObservable observable =
            main.new NotificationObservable();

    // ================= CREATE OBSERVERS =================

    Logger logger =
            main.new Logger("Arnab");

    NotificaionEngine engine =
            main.new NotificaionEngine(
                    "Arnab"
            );

    // ================= REGISTER OBSERVERS =================

    observable.add(logger);

    observable.add(engine);

    // ================= CREATE BASIC NOTIFICATION =================

    INotification notification =
            main.new SimpleNotification(
                    "Server Down"
            );

    // ================= APPLY DECORATORS =================

    notification =
            main.new TimeStampDecorator(
                    notification
            );

    notification =
            main.new SignatureDecorator(
                    notification
            );

    // ================= CREATE SERVICE =================

    NotificationService service =
            main.new NotificationService(
                    observable
            );

    // ================= SEND NOTIFICATION =================

    service.sendNotification(notification);

    }
}