package ChainOfResponsibilityPattern;

public class ChainOfResponsibilityPattern {
    
    // ================= HANDLER INTERFACE =================
    interface Handler {
        void setNext(Handler handler);
        void handleRequest(String request);
    }

    // ================= CONCRETE HANDLERS =================
    static class ConcreteHandler1 implements Handler {
        private Handler next;

        @Override
        public void setNext(Handler handler) {
            this.next = handler;
        }

        @Override
        public void handleRequest(String request) {
            if (request.equals("Request A")) {
                System.out.println("ConcreteHandler1 handled: " + request);
            } else if (next != null) {
                next.handleRequest(request);
            }
        }
    }

    static class ConcreteHandler2 implements Handler {
        private Handler next;

        @Override
        public void setNext(Handler handler) {
            this.next = handler;
        }

        @Override
        public void handleRequest(String request) {
            if (request.equals("Request B")) {
                System.out.println("ConcreteHandler2 handled: " + request);
            } else if (next != null) {
                next.handleRequest(request);
            }
        }
    }

    static class ConcreteHandler3 implements Handler {
        private Handler next;

        @Override
        public void setNext(Handler handler) {
            this.next = handler;
        }

        @Override
        public void handleRequest(String request) {
            if (request.equals("Request C")) {
                System.out.println("ConcreteHandler3 handled: " + request);
            } else if (next != null) {
                next.handleRequest(request);
            }
        }
    }
    public static void main(String[] args) {

        // Create handlers
        Handler handler1 = new ConcreteHandler1();
        Handler handler2 = new ConcreteHandler2();
        Handler handler3 = new ConcreteHandler3();

        // Set up the chain of responsibility
        handler1.setNext(handler2);
        handler2.setNext(handler3);

        // Send requests to the chain
        handler1.handleRequest("Request A");
        handler1.handleRequest("Request B");
        handler1.handleRequest("Request C");
    }
}
