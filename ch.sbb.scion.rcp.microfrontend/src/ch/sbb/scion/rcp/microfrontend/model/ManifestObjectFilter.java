package ch.sbb.scion.rcp.microfrontend.model;

/**
 * @see "https://scion-microfrontend-platform-api.vercel.app/interfaces/ManifestObjectFilter.html"
 */
public class ManifestObjectFilter {
  /**
   * Manifest objects of the given identity.
   */
  private String id;
  /**
   * Manifest objects of the given function type.
   */
  private String type;
  /**
   * Manifest objects matching the given qualifier.
   */
  private Qualifier qualifier;
  /**
   * Manifest objects provided by the given app.
   */
  private String appSymbolicName;

  public static class ManifestObjectFilterBuilder {
    private String id;
    private String type;
    private Qualifier qualifier;
    private String appSymbolicName;

    ManifestObjectFilterBuilder() {
    }

    /**
     * Manifest objects of the given identity.
     */
    public ManifestObjectFilter.ManifestObjectFilterBuilder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Manifest objects of the given function type.
     */
    public ManifestObjectFilter.ManifestObjectFilterBuilder type(String type) {
      this.type = type;
      return this;
    }

    /**
     * Manifest objects matching the given qualifier.
     */
    public ManifestObjectFilter.ManifestObjectFilterBuilder qualifier(Qualifier qualifier) {
      this.qualifier = qualifier;
      return this;
    }

    /**
     * Manifest objects provided by the given app.
     */
    public ManifestObjectFilter.ManifestObjectFilterBuilder appSymbolicName(String appSymbolicName) {
      this.appSymbolicName = appSymbolicName;
      return this;
    }

    public ManifestObjectFilter build() {
      return new ManifestObjectFilter(this.id, this.type, this.qualifier, this.appSymbolicName);
    }

    @Override
    public String toString() {
      return "ManifestObjectFilter.ManifestObjectFilterBuilder(id=" + this.id + ", type=" + this.type + ", qualifier=" + this.qualifier + ", appSymbolicName=" + this.appSymbolicName + ")";
    }
  }

  public static ManifestObjectFilter.ManifestObjectFilterBuilder builder() {
    return new ManifestObjectFilter.ManifestObjectFilterBuilder();
  }

  /**
   * Manifest objects of the given identity.
   */
  public String id() {
    return this.id;
  }

  /**
   * Manifest objects of the given function type.
   */
  public String type() {
    return this.type;
  }

  /**
   * Manifest objects matching the given qualifier.
   */
  public Qualifier qualifier() {
    return this.qualifier;
  }

  /**
   * Manifest objects provided by the given app.
   */
  public String appSymbolicName() {
    return this.appSymbolicName;
  }

  public ManifestObjectFilter() {
  }

  public ManifestObjectFilter(String id, String type, Qualifier qualifier, String appSymbolicName) {
    this.id = id;
    this.type = type;
    this.qualifier = qualifier;
    this.appSymbolicName = appSymbolicName;
  }

  @Override
  public String toString() {
    return "ManifestObjectFilter(id=" + this.id() + ", type=" + this.type() + ", qualifier=" + this.qualifier() + ", appSymbolicName=" + this.appSymbolicName() + ")";
  }
}
