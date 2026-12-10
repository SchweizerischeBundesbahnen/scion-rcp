package ch.sbb.scion.rcp.microfrontend.model;

import java.util.Map;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/RequestOptions.html">RequestOptions</a>
 */
public final class RequestOptions extends PublishOptions {
  public RequestOptions(final Map<String, ?> headers) {
    super(headers);
  }

  public RequestOptions(final Map<String, ?> headers, final Boolean retain) {
    super(headers, retain);
  }

  public RequestOptions() {
  }

  @Override
  public String toString() {
    return "RequestOptions(super=" + super.toString() + ")";
  }
}
