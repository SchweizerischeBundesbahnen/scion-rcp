package ch.sbb.scion.rcp.microfrontend.model;

import java.util.Map;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/IntentMessage.html">IntentMessage</a>
 */
public class IntentMessage<T> extends Message {
  private Intent intent;
  private T body;
  private Capability capability;

  public IntentMessage(final Map<String, Object> headers, final Intent intent, final T body, final Capability capability) {
    super(headers);
    this.intent = intent;
    this.body = body;
    this.capability = capability;
  }

  public static class IntentMessageBuilder<T> {
    private Map<String, Object> headers;
    private Intent intent;
    private T body;
    private Capability capability;

    IntentMessageBuilder() {
    }

    public IntentMessage.IntentMessageBuilder<T> headers(Map<String, Object> headers) {
      this.headers = headers;
      return this;
    }

    public IntentMessage.IntentMessageBuilder<T> intent(Intent intent) {
      this.intent = intent;
      return this;
    }

    public IntentMessage.IntentMessageBuilder<T> body(T body) {
      this.body = body;
      return this;
    }

    public IntentMessage.IntentMessageBuilder<T> capability(Capability capability) {
      this.capability = capability;
      return this;
    }

    public IntentMessage<T> build() {
      return new IntentMessage<T>(this.headers, this.intent, this.body, this.capability);
    }

    @Override
    public String toString() {
      return "IntentMessage.IntentMessageBuilder(headers=" + this.headers + ", intent=" + this.intent + ", body=" + this.body + ", capability=" + this.capability + ")";
    }
  }

  public static <T> IntentMessage.IntentMessageBuilder<T> builder() {
    return new IntentMessage.IntentMessageBuilder<T>();
  }

  public Intent intent() {
    return this.intent;
  }

  public T body() {
    return this.body;
  }

  public Capability capability() {
    return this.capability;
  }

  public IntentMessage() {
  }

  @Override
  public String toString() {
    return "IntentMessage(super=" + super.toString() + ", intent=" + this.intent() + ", body=" + this.body() + ", capability=" + this.capability() + ")";
  }
}
