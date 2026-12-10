package ch.sbb.scion.rcp.microfrontend.model;

import java.util.Map;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/Message.html">Message</a>
 */
public abstract class Message {
  private Map<String, Object> headers;

  public Map<String, Object> headers() {
    return this.headers;
  }

  protected Message() {
  }

  protected Message(Map<String, Object> headers) {
    this.headers = headers;
  }

  @Override
  public String toString() {
    return "Message(headers=" + this.headers() + ")";
  }
}
