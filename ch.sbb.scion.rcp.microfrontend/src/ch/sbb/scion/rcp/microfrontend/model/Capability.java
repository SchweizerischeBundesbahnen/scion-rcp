package ch.sbb.scion.rcp.microfrontend.model;

import java.util.List;
import com.google.gson.annotations.SerializedName;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/Capability.html">Capability</a>
 */
public class Capability {
  /**
   * Categorizes the capability in terms of its functional semantics (e.g., `microfrontend` if providing a microfrontend). It can be an
   * arbitrary `string` literal and has no meaning to the platform.
   */
  private String type;
  /**
   * The qualifier is a dictionary of arbitrary key-value pairs to differentiate capabilities of the same `type` and is like an abstract
   * description of the capability. It should include enough information to uniquely identify the capability. Intents must exactly match the
   * qualifier of the capability, if any. The capability qualifier allows using wildcards (such as `*` or `?`) to match multiple intents
   * simultaneously. - **Asterisk wildcard character (`*`):** Intents must contain such a property, but any value is allowed (except `null`
   * or `undefined`). Use it like this: `{property: '*'}` - **Optional wildcard character (?):**\ Intents can contain such a property. Use
   * it like this: `{property: '?'}`.
   */
  private Qualifier qualifier;
  /**
   * Specifies parameters which the intent issuer can/must pass along with the intent. Parameters are part of the contract between the
   * intent publisher and the capability provider. They do not affect the intent routing, unlike the qualifier.
   */
  private List<ParamDefinition> params;
  /**
   * Controls if this capability is visible to other micro applications. If private, which is by default, the capability is not visible to
   * other micro applications; thus, it can only be invoked or looked up by the providing micro application.
   */
  @SerializedName("private")
  private Boolean isPrivate;
  /**
   * A short description to explain the capability.
   */
  private String description;
  /**
   * Arbitrary metadata to be associated with the capability.
   */
  private Properties properties;
  /**
   * Metadata about the capability (read-only, exclusively managed by the platform).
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

      /**
       * Unique identity of this intent declaration.
       */
      public Capability.Metadata.MetadataBuilder id(String id) {
        this.id = id;
        return this;
      }

      /**
       * Symbolic name of the application which declares this intention.
       */
      public Capability.Metadata.MetadataBuilder appSymbolicName(String appSymbolicName) {
        this.appSymbolicName = appSymbolicName;
        return this;
      }

      public Capability.Metadata build() {
        return new Capability.Metadata(this.id, this.appSymbolicName);
      }

      @Override
      public String toString() {
        return "Capability.Metadata.MetadataBuilder(id=" + this.id + ", appSymbolicName=" + this.appSymbolicName + ")";
      }
    }

    public static Capability.Metadata.MetadataBuilder builder() {
      return new Capability.Metadata.MetadataBuilder();
    }

    /**
     * Unique identity of this intent declaration.
     */
    public String id() {
      return this.id;
    }

    /**
     * Symbolic name of the application which declares this intention.
     */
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
      return "Capability.Metadata(id=" + this.id() + ", appSymbolicName=" + this.appSymbolicName() + ")";
    }
  }

  /**
   * @see "https://scion-microfrontend-platform-api.vercel.app/interfaces/ParamDefinition.html"
   */
  public static class ParamDefinition {
    /**
     * Specifies the name of the parameter.
     */
    private String name;
    /**
     * Describes the parameter and its usage in more detail.
     */
    private String description;
    /**
     * Specifies whether the parameter must be passed along with the intent.
     */
    private Boolean required;

    public static class ParamDefinitionBuilder {
      private String name;
      private String description;
      private Boolean required;

      ParamDefinitionBuilder() {
      }

      public Capability.ParamDefinition.ParamDefinitionBuilder name(String name) {
        this.name = name;
        return this;
      }

      public Capability.ParamDefinition.ParamDefinitionBuilder description(String description) {
        this.description = description;
        return this;
      }

      public Capability.ParamDefinition.ParamDefinitionBuilder required(Boolean required) {
        this.required = required;
        return this;
      }

      public Capability.ParamDefinition build() {
        return new Capability.ParamDefinition(this.name, this.description, this.required);
      }

      @Override
      public String toString() {
        return "Capability.ParamDefinition.ParamDefinitionBuilder(name=" + this.name + ", description=" + this.description + ", required=" + this.required + ")";
      }
    }

    public static Capability.ParamDefinition.ParamDefinitionBuilder builder() {
      return new Capability.ParamDefinition.ParamDefinitionBuilder();
    }

    public String name() {
      return this.name;
    }

    public String description() {
      return this.description;
    }

    public Boolean required() {
      return this.required;
    }

    public ParamDefinition() {
    }

    public ParamDefinition(String name, String description, Boolean required) {
      this.name = name;
      this.description = description;
      this.required = required;
    }

    @Override
    public String toString() {
      return "Capability.ParamDefinition(name=" + this.name() + ", description=" + this.description() + ", required=" + this.required() + ")";
    }
  }

  public static class CapabilityBuilder {
    private String type;
    private Qualifier qualifier;
    private List<ParamDefinition> params;
    private Boolean isPrivate;
    private String description;
    private Properties properties;
    private Metadata metadata;

    CapabilityBuilder() {
    }

    /**
     * Categorizes the capability in terms of its functional semantics (e.g., `microfrontend` if providing a microfrontend). It can be an
     * arbitrary `string` literal and has no meaning to the platform.
     */
    public Capability.CapabilityBuilder type(String type) {
      this.type = type;
      return this;
    }

    /**
     * The qualifier is a dictionary of arbitrary key-value pairs to differentiate capabilities of the same `type` and is like an abstract
     * description of the capability. It should include enough information to uniquely identify the capability. Intents must exactly match the
     * qualifier of the capability, if any. The capability qualifier allows using wildcards (such as `*` or `?`) to match multiple intents
     * simultaneously. - **Asterisk wildcard character (`*`):** Intents must contain such a property, but any value is allowed (except `null`
     * or `undefined`). Use it like this: `{property: '*'}` - **Optional wildcard character (?):**\ Intents can contain such a property. Use
     * it like this: `{property: '?'}`.
     */
    public Capability.CapabilityBuilder qualifier(Qualifier qualifier) {
      this.qualifier = qualifier;
      return this;
    }

    /**
     * Specifies parameters which the intent issuer can/must pass along with the intent. Parameters are part of the contract between the
     * intent publisher and the capability provider. They do not affect the intent routing, unlike the qualifier.
     */
    public Capability.CapabilityBuilder params(List<ParamDefinition> params) {
      this.params = params;
      return this;
    }

    /**
     * Controls if this capability is visible to other micro applications. If private, which is by default, the capability is not visible to
     * other micro applications; thus, it can only be invoked or looked up by the providing micro application.
     */
    public Capability.CapabilityBuilder isPrivate(Boolean isPrivate) {
      this.isPrivate = isPrivate;
      return this;
    }

    /**
     * A short description to explain the capability.
     */
    public Capability.CapabilityBuilder description(String description) {
      this.description = description;
      return this;
    }

    /**
     * Arbitrary metadata to be associated with the capability.
     */
    public Capability.CapabilityBuilder properties(Properties properties) {
      this.properties = properties;
      return this;
    }

    /**
     * Metadata about the capability (read-only, exclusively managed by the platform).
     * <p>
     * ignore
     */
    public Capability.CapabilityBuilder metadata(Metadata metadata) {
      this.metadata = metadata;
      return this;
    }

    public Capability build() {
      return new Capability(this.type, this.qualifier, this.params, this.isPrivate, this.description, this.properties, this.metadata);
    }

    @Override
    public String toString() {
      return "Capability.CapabilityBuilder(type=" + this.type + ", qualifier=" + this.qualifier + ", params=" + this.params + ", isPrivate=" + this.isPrivate + ", description=" + this.description + ", properties=" + this.properties + ", metadata=" + this.metadata + ")";
    }
  }

  public static Capability.CapabilityBuilder builder() {
    return new Capability.CapabilityBuilder();
  }

  /**
   * Categorizes the capability in terms of its functional semantics (e.g., `microfrontend` if providing a microfrontend). It can be an
   * arbitrary `string` literal and has no meaning to the platform.
   */
  public String type() {
    return this.type;
  }

  /**
   * The qualifier is a dictionary of arbitrary key-value pairs to differentiate capabilities of the same `type` and is like an abstract
   * description of the capability. It should include enough information to uniquely identify the capability. Intents must exactly match the
   * qualifier of the capability, if any. The capability qualifier allows using wildcards (such as `*` or `?`) to match multiple intents
   * simultaneously. - **Asterisk wildcard character (`*`):** Intents must contain such a property, but any value is allowed (except `null`
   * or `undefined`). Use it like this: `{property: '*'}` - **Optional wildcard character (?):**\ Intents can contain such a property. Use
   * it like this: `{property: '?'}`.
   */
  public Qualifier qualifier() {
    return this.qualifier;
  }

  /**
   * Specifies parameters which the intent issuer can/must pass along with the intent. Parameters are part of the contract between the
   * intent publisher and the capability provider. They do not affect the intent routing, unlike the qualifier.
   */
  public List<ParamDefinition> params() {
    return this.params;
  }

  /**
   * Controls if this capability is visible to other micro applications. If private, which is by default, the capability is not visible to
   * other micro applications; thus, it can only be invoked or looked up by the providing micro application.
   */
  public Boolean isPrivate() {
    return this.isPrivate;
  }

  /**
   * A short description to explain the capability.
   */
  public String description() {
    return this.description;
  }

  /**
   * Arbitrary metadata to be associated with the capability.
   */
  public Properties properties() {
    return this.properties;
  }

  /**
   * Metadata about the capability (read-only, exclusively managed by the platform).
   * <p>
   * ignore
   */
  public Metadata metadata() {
    return this.metadata;
  }

  public Capability() {
  }

  public Capability(String type, Qualifier qualifier, List<ParamDefinition> params, Boolean isPrivate, String description, Properties properties, Metadata metadata) {
    this.type = type;
    this.qualifier = qualifier;
    this.params = params;
    this.isPrivate = isPrivate;
    this.description = description;
    this.properties = properties;
    this.metadata = metadata;
  }

  @Override
  public String toString() {
    return "Capability(type=" + this.type() + ", qualifier=" + this.qualifier() + ", params=" + this.params() + ", isPrivate=" + this.isPrivate() + ", description=" + this.description() + ", properties=" + this.properties() + ", metadata=" + this.metadata() + ")";
  }
}
