package ch.sbb.scion.rcp.microfrontend.model;

import java.util.List;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/Manifest.html">Manifest</a>
 */
public class Manifest {
  /**
   * The name of the application, e.g. displayed in the DevTools.
   */
  private String name;
  /**
   * URL to the application root. The URL can be fully qualified, or a path relative to the origin under which serving the manifest file. If
   * not specified, the origin of the manifest file acts as the base URL. The platform uses the base URL to resolve microfrontends such as
   * activator endpoints. For a Single Page Application that uses hash-based routing, you typically specify the hash symbol (`#`) as the
   * base URL.
   */
  private String baseUrl;
  /**
   * Functionality which this application intends to use.
   */
  private List<Intention> intentions;
  /**
   * Functionality which this application provides that qualified apps can call via intent.
   */
  private List<Capability> capabilities;

  public static class ManifestBuilder {
    private String name;
    private String baseUrl;
    private List<Intention> intentions;
    private List<Capability> capabilities;

    ManifestBuilder() {
    }

    /**
     * The name of the application, e.g. displayed in the DevTools.
     */
    public Manifest.ManifestBuilder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * URL to the application root. The URL can be fully qualified, or a path relative to the origin under which serving the manifest file. If
     * not specified, the origin of the manifest file acts as the base URL. The platform uses the base URL to resolve microfrontends such as
     * activator endpoints. For a Single Page Application that uses hash-based routing, you typically specify the hash symbol (`#`) as the
     * base URL.
     */
    public Manifest.ManifestBuilder baseUrl(String baseUrl) {
      this.baseUrl = baseUrl;
      return this;
    }

    /**
     * Functionality which this application intends to use.
     */
    public Manifest.ManifestBuilder intentions(List<Intention> intentions) {
      this.intentions = intentions;
      return this;
    }

    /**
     * Functionality which this application provides that qualified apps can call via intent.
     */
    public Manifest.ManifestBuilder capabilities(List<Capability> capabilities) {
      this.capabilities = capabilities;
      return this;
    }

    public Manifest build() {
      return new Manifest(this.name, this.baseUrl, this.intentions, this.capabilities);
    }

    @Override
    public String toString() {
      return "Manifest.ManifestBuilder(name=" + this.name + ", baseUrl=" + this.baseUrl + ", intentions=" + this.intentions + ", capabilities=" + this.capabilities + ")";
    }
  }

  public static Manifest.ManifestBuilder builder() {
    return new Manifest.ManifestBuilder();
  }

  /**
   * The name of the application, e.g. displayed in the DevTools.
   */
  public String name() {
    return this.name;
  }

  /**
   * URL to the application root. The URL can be fully qualified, or a path relative to the origin under which serving the manifest file. If
   * not specified, the origin of the manifest file acts as the base URL. The platform uses the base URL to resolve microfrontends such as
   * activator endpoints. For a Single Page Application that uses hash-based routing, you typically specify the hash symbol (`#`) as the
   * base URL.
   */
  public String baseUrl() {
    return this.baseUrl;
  }

  /**
   * Functionality which this application intends to use.
   */
  public List<Intention> intentions() {
    return this.intentions;
  }

  /**
   * Functionality which this application provides that qualified apps can call via intent.
   */
  public List<Capability> capabilities() {
    return this.capabilities;
  }

  public Manifest() {
  }

  public Manifest(String name, String baseUrl, List<Intention> intentions, List<Capability> capabilities) {
    this.name = name;
    this.baseUrl = baseUrl;
    this.intentions = intentions;
    this.capabilities = capabilities;
  }

  @Override
  public String toString() {
    return "Manifest(name=" + this.name() + ", baseUrl=" + this.baseUrl() + ", intentions=" + this.intentions() + ", capabilities=" + this.capabilities() + ")";
  }
}
