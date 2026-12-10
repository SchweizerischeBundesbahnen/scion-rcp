package ch.sbb.scion.rcp.microfrontend.model;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/IntentSelector.html">IntentSelector</a>
 */
public class IntentSelector {
  /**
   * If specified, filters intents of the given type.
   */
  private String type;
  /**
   * If specified, filters intents matching the given qualifier. You can use the asterisk wildcard (*) to match multiple intents.
   * <ul>
   * <li>Asterisk wildcard character (*) matches intents with such a qualifier property no matter of its value (except null). Use it like
   * this: <code>qualifier.set("property", "*")</code>.</li>
   * <li>Partial wildcard (**) Matches intents even if having additional properties. Use it like this:
   * <code>qualifier.set("*", "*")</code>.</li>
   * </ul>
   */
  private Qualifier qualifier;

  public static class IntentSelectorBuilder {
    private String type;
    private Qualifier qualifier;

    IntentSelectorBuilder() {
    }

    /**
     * If specified, filters intents of the given type.
     */
    public IntentSelector.IntentSelectorBuilder type(String type) {
      this.type = type;
      return this;
    }

    /**
     * If specified, filters intents matching the given qualifier. You can use the asterisk wildcard (*) to match multiple intents.
     * <ul>
     * <li>Asterisk wildcard character (*) matches intents with such a qualifier property no matter of its value (except null). Use it like
     * this: <code>qualifier.set("property", "*")</code>.</li>
     * <li>Partial wildcard (**) Matches intents even if having additional properties. Use it like this:
     * <code>qualifier.set("*", "*")</code>.</li>
     * </ul>
     */
    public IntentSelector.IntentSelectorBuilder qualifier(Qualifier qualifier) {
      this.qualifier = qualifier;
      return this;
    }

    public IntentSelector build() {
      return new IntentSelector(this.type, this.qualifier);
    }

    @Override
    public String toString() {
      return "IntentSelector.IntentSelectorBuilder(type=" + this.type + ", qualifier=" + this.qualifier + ")";
    }
  }

  public static IntentSelector.IntentSelectorBuilder builder() {
    return new IntentSelector.IntentSelectorBuilder();
  }

  /**
   * If specified, filters intents of the given type.
   */
  public String type() {
    return this.type;
  }

  /**
   * If specified, filters intents matching the given qualifier. You can use the asterisk wildcard (*) to match multiple intents.
   * <ul>
   * <li>Asterisk wildcard character (*) matches intents with such a qualifier property no matter of its value (except null). Use it like
   * this: <code>qualifier.set("property", "*")</code>.</li>
   * <li>Partial wildcard (**) Matches intents even if having additional properties. Use it like this:
   * <code>qualifier.set("*", "*")</code>.</li>
   * </ul>
   */
  public Qualifier qualifier() {
    return this.qualifier;
  }

  public IntentSelector() {
  }

  public IntentSelector(String type, Qualifier qualifier) {
    this.type = type;
    this.qualifier = qualifier;
  }

  @Override
  public String toString() {
    return "IntentSelector(type=" + this.type() + ", qualifier=" + this.qualifier() + ")";
  }
}
