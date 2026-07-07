interface urlClass{
        bodyClass url(String url);
    }
    interface bodyClass{
        timeoutClass body(String body);
    }
    interface timeoutClass{
        methodClass timeout(int timeout);
    }
    interface methodClass{
        buildClass method(String method);
    }
    interface buildClass{
        HttpRequest build();
    }
class HttpStepBuilder implements urlClass,bodyClass,timeoutClass,methodClass,buildClass  {
  
    private String method;
    private String url;
    private String body;
    private int timeout;

  
     @Override
     public bodyClass url(String url) {
        this.url = url;
        return this;
     }
     @Override
     public timeoutClass body(String body) {
      this.body = body;
      return this;
     }
     @Override
     public methodClass timeout(int timeout) {
        this.timeout = timeout;
        return this;
     }
     @Override
     public buildClass method(String method) {
        this.method = method;
        return this;
     }
     @Override
     public HttpRequest build() {
        return new HttpRequest(method, url, body, timeout);
     }
   

}
class HttpRequest {
    private final String method;
    private final String url;
    private final String body;
    private final int timeout;

    public HttpRequest(String method, String url, String body, int timeout) {
        this.method = method;
        this.url = url;
        this.body = body;
        this.timeout = timeout;
    }

    public String getMethod() {
        return method;
    }

    public String getUrl() {
        return url;
    }

    public String getBody() {
        return body;
    }

    public int getTimeout() {
        return timeout;
    }

    @Override
    public String toString() {
        return "HttpRequest{" +
                "method='" + method + '\'' +
                ", url='" + url + '\'' +
                ", body='" + body + '\'' +
                ", timeout=" + timeout +
                '}';
    }
}

public class StepBuilder {
     public static void main(String[] args) {
           HttpRequest request = new HttpStepBuilder()
                .url("http://localhost:5173")
                .body("This is Arnab Pachal")
                .timeout(5000)
                .method("POST")
                .build();

        System.out.println(request);
     }
    }
