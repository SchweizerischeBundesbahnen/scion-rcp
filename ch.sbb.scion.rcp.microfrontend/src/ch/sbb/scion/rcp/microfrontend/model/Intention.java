package ch.sbb.scion.rcp.microfrontend.model;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/Intention.html">Intention</a>
 */
public class Intention {
  /**
   * The type of capability to interact with.
   */
  private String type;
  /**
   * Qualifies the capability which to interact with. The qualifier is a dictionary of arbitrary key-value pairs to differentiate
   * capabilities of the same `type`. The intention must exactly match the qualifier of the capability, if any. The intention qualifier
   * allows using wildcards (such as `*` or `?`) to match multiple capabilities simultaneously. In the intention, the following wildcards
   * are supported: - **Asterisk wildcard character (`*`):**\ Matches capabilities with such a qualifier property no matter of its value
   * (except `null` or `undefined`). Use it like this: `{property: '*'}`. - **Optional wildcard character (?):**\ Matches capabilities
   * regardless of having or not having such a property. Use it like this: `{property: '?'}`. - **Partial wildcard (`**`):** Matches
   * capabilities even if having additional properties. Use it like this: `{'*': '*'}`.
   */
  private Qualifier qualifier;
  /**
   * Metadata about this intention (read-only, exclusively managed by the platform).
   * <p>
   * ignore
   */
  private Metadata metadata;

  public static class Metadata {
    /**
     * Unique identity of this intent declaration.
     */
    private String id;
    /**
     * Symbolic name of the application which declares this intention.
     */
    private String appSymbolicName;

    public static class MetadataBuilder {
      private String id;
      private String appSymbolicName;

      MetadataBuilder() {
      }

      public Intention.Metadata.MetadataBuilder id(String id) {
        this.id = id;
        return this;
      }

      public Intention.Metadata.MetadataBuilder appSymbolicName(String appSymbolicName) {
        this.appSymbolicName = appSymbolicName;
        return this;
      }

      public Intention.Metadata build() {
        return new Intention.Metadata(this.id, this.appSymbolicName);
      }

      @Override
      public String toString() {
        return "Intention.Metadata.MetadataBuilder(id=" + this.id + ", appSymbolicName=" + this.appSymbolicName + ")";
      }
    }

    public static Intention.Metadata.MetadataBuilder builder() {
      return new Intention.Metadata.MetadataBuilder();
    }

    public String id() {
      return this.id;
    }

    public String appSymbolicName() {
      return this.appSymbolicName;
    }

    public Metadata() {
    }

    public Metadata(String id, String appSymbolicName) {
      this.id = id;
      this.appSymbolicName = appSymbolicName;
    }

    @Override
    public String toString() {
      return "Intention.Metadata(id=" + this.id() + ", appSymbolicName=" + this.appSymbolicName() + ")";
    }
  }

  public static class IntentionBuilder {
    private String type;
    private Qualifier qualifier;
    private Metadata metadata;

    IntentionBuilder() {
    }

    /**
     * The type of capability to interact with.
     */
    public Intention.IntentionBuilder type(String type) {
      this.type = type;
      return this;
    }

    /**
     * Qualifies the capability which to interact with. The qualifier is a dictionary of arbitrary key-value pairs to differentiate
     * capabilities of the same `type`. The intention must exactly match the qualifier of the capability, if any. The intention qualifier
     * allows using wildcards (such as `*` or `?`) to match multiple capabilities simultaneously. In the intention, the following wildcards
     * are supported: - **Asterisk wildcard character (`*`):**\ Matches capabilities with such a qualifier property no matter of its value
     * (except `null` or `undefined`). Use it like this: `{property: '*'}`. - **Optional wildcard character (?):**\ Matches capabilities
     * regardless of having or not having such a property. Use it like this: `{property: '?'}`. - **Partial wildcard (`**`):** Matches
     * capabilities even if having additional properties. Use it like this: `{'*': '*'}`.
     */
    public Intention.IntentionBuilder qualifier(Qualifier qualifier) {
      this.qualifier = qualifier;
      return this;
    }

    /**
     * Metadata about this intention (read-only, exclusively managed by the platform).
     * <p>
     * ignore
     */
    public Intention.IntentionBuilder metadata(Metadata metadata) {
      this.metadata = metadata;
      return this;
    }

    public Intention build() {
      return new Intention(this.type, this.qualifier, this.metadata);
    }

    @Override
    public String toString() {
      return "Intention.IntentionBuilder(type=" + this.type + ", qualifier=" + this.qualifier + ", metadata=" + this.metadata + ")";
    }
  }

  public static Intention.IntentionBuilder builder() {
    return new Intention.IntentionBuilder();
  }

  /**
   * The type of capability to interact with.
   */
  public String type() {
    return this.type;
  }

  /**
   * Qualifies the capability which to interact with. The qualifier is a dictionary of arbitrary key-value pairs to differentiate
   * capabilities of the same `type`. The intention must exactly match the qualifier of the capability, if any. The intention qualifier
   * allows using wildcards (such as `*` or `?`) to match multiple capabilities simultaneously. In the intention, the following wildcards
   * are supported: - **Asterisk wildcard character (`*`):**\ Matches capabilities with such a qualifier property no matter of its value
   * (except `null` or `undefined`). Use it like this: `{property: '*'}`. - **Optional wildcard character (?):**\ Matches capabilities
   * regardless of having or not having such a property. Use it like this: `{property: '?'}`. - **Partial wildcard (`**`):** Matches
   * capabilities even if having additional properties. Use it like this: `{'*': '*'}`.
   */
  public Qualifier qualifier() {
    return this.qualifier;
  }

  /**
   * Metadata about this intention (read-only, exclusively managed by the platform).
   * <p>
   * ignore
   */
  public Metadata metadata() {
    return this.metadata;
  }

  public Intention() {
  }

  public Intention(String type, Qualifier qualifier, Metadata metadata) {
    this.type = type;
    this.qualifier = qualifier;
    this.metadata = metadata;
  }

  @Override
  public String toString() {
    return "Intention(type=" + this.type() + ", qualifier=" + this.qualifier() + ", metadata=" + this.metadata() + ")";
  }
}
