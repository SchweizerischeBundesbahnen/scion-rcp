package ch.sbb.scion.rcp.microfrontend.model;

import java.util.Map;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/Intent.html">Intent</a>
 */
public class Intent {
  private String type;
  private Qualifier qualifier;
  private Map<String, Object> params;

  public static class IntentBuilder {
    private String type;
    private Qualifier qualifier;
    private Map<String, Object> params;

    IntentBuilder() {
    }

    public Intent.IntentBuilder type(String type) {
      this.type = type;
      return this;
    }

    public Intent.IntentBuilder qualifier(Qualifier qualifier) {
      this.qualifier = qualifier;
      return this;
    }

    public Intent.IntentBuilder params(Map<String, Object> params) {
      this.params = params;
      return this;
    }

    public Intent build() {
      return new Intent(this.type, this.qualifier, this.params);
    }

    @Override
    public String toString() {
      return "Intent.IntentBuilder(type=" + this.type + ", qualifier=" + this.qualifier + ", params=" + this.params + ")";
    }
  }

  public static Intent.IntentBuilder builder() {
    return new Intent.IntentBuilder();
  }

  public String type() {
    return this.type;
  }

  public Qualifier qualifier() {
    return this.qualifier;
  }

  public Map<String, Object> params() {
    return this.params;
  }

  public Intent() {
  }

  public Intent(String type, Qualifier qualifier, Map<String, Object> params) {
    this.type = type;
    this.qualifier = qualifier;
    this.params = params;
  }

  @Override
  public String toString() {
    return "Intent(type=" + this.type() + ", qualifier=" + this.qualifier() + ", params=" + this.params() + ")";
  }
}
