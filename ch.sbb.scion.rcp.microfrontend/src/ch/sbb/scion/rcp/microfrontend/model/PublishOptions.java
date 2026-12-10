package ch.sbb.scion.rcp.microfrontend.model;

import java.util.Map;
import com.google.gson.annotations.SerializedName;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/PublishOptions.html">PublishOptions</a>
 */
public class PublishOptions {
  private Map<String, ?> headers;
  @SerializedName("retain")
  private Boolean isRetain;

  public PublishOptions(final Map<String, ?> headers) {
    this.headers = headers;
  }

  public PublishOptions(final boolean retain) {
    this.isRetain = Boolean.valueOf(retain);
  }

  public Map<String, ?> headers() {
    return this.headers;
  }

  public Boolean isRetain() {
    return this.isRetain;
  }

  public PublishOptions() {
  }

  public PublishOptions(Map<String, ?> headers, Boolean isRetain) {
    this.headers = headers;
    this.isRetain = isRetain;
  }

  @Override
  public String toString() {
    return "PublishOptions(headers=" + this.headers() + ", isRetain=" + this.isRetain() + ")";
  }
}
