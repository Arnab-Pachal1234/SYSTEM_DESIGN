package BuidlerDesignPattern;

class HttpBuilder {
    private String method;
    private String url;
    private String body;
    private int timeout;

    public HttpBuilder method(String method) {
        this.method = method;
        return this;
    }

    public HttpBuilder url(String url) {
        this.url = url;
        return this;
    }

    public HttpBuilder body(String body) {
        this.body = body;
        return this;
    }

    public HttpBuilder timeout(int timeout) {
        this.timeout = timeout;
        return this;
    }

    public HttpRequest build() {
        if (this.method == null) {
            throw new IllegalStateException("Method Not Defined");
        }
        if(this.url == null) {
            throw new IllegalStateException("Url Not Defined");
        }
        if(this.timeout <= 0) {
            throw new IllegalStateException("timeout can not be less than or equals zero");
        }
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

class Director{
   
    public HttpRequest createGetRequest(String url){
        return new HttpBuilder()
                .method("GET")
                .url(url).timeout(30).build();
    }
    public HttpRequest createPostRequest(String u,String body){
        return new HttpBuilder().method("POST").url(u).body(body).timeout(20).build();
    }
}

public class BuilderWithDirector {
    public static void main(String[] args) {
       HttpRequest get1 = new Director().createGetRequest("https://example.com");
       HttpRequest post1 = new Director().createPostRequest("https://example.com","This is my body");
       System.out.println(get1);
       System.out.println(post1);
    }

    }
