package builder_pattern;

class HttpRequest {
    private final String url;
    private final String method;
    private final String body;

    private HttpRequest(Builder b) {
        this.url = b.url;
        this.method = b.method;
        this.body = b.body;
    }

    @Override
    public String toString() {
        return this.method + " " + this.url + " " + this.body;
    }

    public static class Builder {
        private final String url;
        private String method = "GET";
        private String body;

        public Builder(String url) {
            this.url = url;
        }

        public Builder method(String method) {
            this.method = method;
            return this;
        }

        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public HttpRequest build() {
            if(url == null) {
                throw new IllegalStateException("url is required");
            }
            return new HttpRequest(this);
        }

    }

}

public class BuilderPattern {
    public static void main(String[] args) {
        HttpRequest req = new HttpRequest.Builder("https://api.com")
                            .method("POST")
                            .body("random body")
                            .build();
        System.out.println(req);
    }
}
