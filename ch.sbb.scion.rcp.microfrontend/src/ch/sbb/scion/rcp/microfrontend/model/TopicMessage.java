package ch.sbb.scion.rcp.microfrontend.model;

import java.util.Map;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/TopicMessage.html">TopicMessage</a>
 */
public class TopicMessage<T> extends Message {
  private String topic;
  private T body;
  private Map<String, Object> params;
  private boolean retain;

  private TopicMessage(final Map<String, Object> headers, final String topic, final T body, final Map<String, Object> params, final boolean retain) {
    super(headers);
    this.topic = topic;
    this.body = body;
    this.params = params;
    this.retain = retain;
  }

  public static class TopicMessageBuilder<T> {
    private Map<String, Object> headers;
    private String topic;
    private T body;
    private Map<String, Object> params;
    private boolean retain;

    TopicMessageBuilder() {
    }

    public TopicMessage.TopicMessageBuilder<T> headers(Map<String, Object> headers) {
      this.headers = headers;
      return this;
    }

    public TopicMessage.TopicMessageBuilder<T> topic(String topic) {
      this.topic = topic;
      return this;
    }

    public TopicMessage.TopicMessageBuilder<T> body(T body) {
      this.body = body;
      return this;
    }

    public TopicMessage.TopicMessageBuilder<T> params(Map<String, Object> params) {
      this.params = params;
      return this;
    }

    public TopicMessage.TopicMessageBuilder<T> retain(boolean retain) {
      this.retain = retain;
      return this;
    }

    public TopicMessage<T> build() {
      return new TopicMessage<T>(this.headers, this.topic, this.body, this.params, this.retain);
    }

    @Override
    public String toString() {
      return "TopicMessage.TopicMessageBuilder(headers=" + this.headers + ", topic=" + this.topic + ", body=" + this.body + ", params=" + this.params + ", retain=" + this.retain + ")";
    }
  }

  public static <T> TopicMessage.TopicMessageBuilder<T> builder() {
    return new TopicMessage.TopicMessageBuilder<T>();
  }

  public String topic() {
    return this.topic;
  }

  public T body() {
    return this.body;
  }

  public Map<String, Object> params() {
    return this.params;
  }

  public boolean retain() {
    return this.retain;
  }

  public TopicMessage() {
  }

  @Override
  public String toString() {
    return "TopicMessage(super=" + super.toString() + ", topic=" + this.topic() + ", body=" + this.body() + ", params=" + this.params() + ", retain=" + this.retain() + ")";
  }
}
