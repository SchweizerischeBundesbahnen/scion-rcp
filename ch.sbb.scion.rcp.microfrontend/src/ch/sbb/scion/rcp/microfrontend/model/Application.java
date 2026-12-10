package ch.sbb.scion.rcp.microfrontend.model;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/Application.html">Application</a>
 */
public class Application {
  /**
   * Unique symbolic name of the application.
   */
  private String symbolicName;
  /**
   * Name of the application as specified in the manifest.
   */
  private String name;
  /**
   * URL to the application root.
   */
  private String baseUrl;
  /**
   * Specifies the origin where message from this application must originate from. Messages of a different origin will be rejected.
   */
  private String messageOrigin;
  /**
   * URL to the manifest of this application.
   */
  private String manifestUrl;
  /**
   * Maximum time (in milliseconds) that the host waits until the manifest for this application is loaded. This is the effective timeout,
   * i.e, either the application-specific timeout as defined in {@link ApplicationConfig#manifestLoadTimeout}, or the global timeout as
   * defined in {@link MicrofrontendPlatformConfig#manifestLoadTimeout}, otherwise `undefined`.
   */
  private Integer manifestLoadTimeout;
  /**
   * Maximum time (in milliseconds) that the host waits for this application to signal readiness. This is the effective timeout, i.e, either
   * the application-specific timeout as defined in {@link ApplicationConfig#activatorLoadTimeout}, or the global timeout as defined in
   * {@link MicrofrontendPlatformConfig#activatorLoadTimeout}, otherwise `undefined`.
   */
  private Integer activatorLoadTimeout;
  /**
   * Indicates whether or not capability scope check is disabled for this application.
   */
  private boolean scopeCheckDisabled;
  /**
   * Indicates whether or not this application can issue intents for which it has not declared a respective intention.
   */
  private boolean intentionCheckDisabled;
  /**
   * Indicates whether or not 'Intention Registration API' is disabled for this application.
   */
  private boolean intentionRegisterApiDisabled;

  public static class ApplicationBuilder {
    private String symbolicName;
    private String name;
    private String baseUrl;
    private String messageOrigin;
    private String manifestUrl;
    private Integer manifestLoadTimeout;
    private Integer activatorLoadTimeout;
    private boolean scopeCheckDisabled;
    private boolean intentionCheckDisabled;
    private boolean intentionRegisterApiDisabled;

    ApplicationBuilder() {
    }

    /**
     * Unique symbolic name of the application.
     */
    public Application.ApplicationBuilder symbolicName(String symbolicName) {
      this.symbolicName = symbolicName;
      return this;
    }

    /**
     * Name of the application as specified in the manifest.
     */
    public Application.ApplicationBuilder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * URL to the application root.
     */
    public Application.ApplicationBuilder baseUrl(String baseUrl) {
      this.baseUrl = baseUrl;
      return this;
    }

    /**
     * Specifies the origin where message from this application must originate from. Messages of a different origin will be rejected.
     */
    public Application.ApplicationBuilder messageOrigin(String messageOrigin) {
      this.messageOrigin = messageOrigin;
      return this;
    }

    /**
     * URL to the manifest of this application.
     */
    public Application.ApplicationBuilder manifestUrl(String manifestUrl) {
      this.manifestUrl = manifestUrl;
      return this;
    }

    /**
     * Maximum time (in milliseconds) that the host waits until the manifest for this application is loaded. This is the effective timeout,
     * i.e, either the application-specific timeout as defined in {@link ApplicationConfig#manifestLoadTimeout}, or the global timeout as
     * defined in {@link MicrofrontendPlatformConfig#manifestLoadTimeout}, otherwise `undefined`.
     */
    public Application.ApplicationBuilder manifestLoadTimeout(Integer manifestLoadTimeout) {
      this.manifestLoadTimeout = manifestLoadTimeout;
      return this;
    }

    /**
     * Maximum time (in milliseconds) that the host waits for this application to signal readiness. This is the effective timeout, i.e, either
     * the application-specific timeout as defined in {@link ApplicationConfig#activatorLoadTimeout}, or the global timeout as defined in
     * {@link MicrofrontendPlatformConfig#activatorLoadTimeout}, otherwise `undefined`.
     */
    public Application.ApplicationBuilder activatorLoadTimeout(Integer activatorLoadTimeout) {
      this.activatorLoadTimeout = activatorLoadTimeout;
      return this;
    }

    /**
     * Indicates whether or not capability scope check is disabled for this application.
     */
    public Application.ApplicationBuilder scopeCheckDisabled(boolean scopeCheckDisabled) {
      this.scopeCheckDisabled = scopeCheckDisabled;
      return this;
    }

    /**
     * Indicates whether or not this application can issue intents for which it has not declared a respective intention.
     */
    public Application.ApplicationBuilder intentionCheckDisabled(boolean intentionCheckDisabled) {
      this.intentionCheckDisabled = intentionCheckDisabled;
      return this;
    }

    /**
     * Indicates whether or not 'Intention Registration API' is disabled for this application.
     */
    public Application.ApplicationBuilder intentionRegisterApiDisabled(boolean intentionRegisterApiDisabled) {
      this.intentionRegisterApiDisabled = intentionRegisterApiDisabled;
      return this;
    }

    public Application build() {
      return new Application(this.symbolicName, this.name, this.baseUrl, this.messageOrigin, this.manifestUrl, this.manifestLoadTimeout, this.activatorLoadTimeout, this.scopeCheckDisabled, this.intentionCheckDisabled, this.intentionRegisterApiDisabled);
    }

    @Override
    public String toString() {
      return "Application.ApplicationBuilder(symbolicName=" + this.symbolicName + ", name=" + this.name + ", baseUrl=" + this.baseUrl + ", messageOrigin=" + this.messageOrigin + ", manifestUrl=" + this.manifestUrl + ", manifestLoadTimeout=" + this.manifestLoadTimeout + ", activatorLoadTimeout=" + this.activatorLoadTimeout + ", scopeCheckDisabled=" + this.scopeCheckDisabled + ", intentionCheckDisabled=" + this.intentionCheckDisabled + ", intentionRegisterApiDisabled=" + this.intentionRegisterApiDisabled + ")";
    }
  }

  public static Application.ApplicationBuilder builder() {
    return new Application.ApplicationBuilder();
  }

  /**
   * Unique symbolic name of the application.
   */
  public String symbolicName() {
    return this.symbolicName;
  }

  /**
   * Name of the application as specified in the manifest.
   */
  public String name() {
    return this.name;
  }

  /**
   * URL to the application root.
   */
  public String baseUrl() {
    return this.baseUrl;
  }

  /**
   * Specifies the origin where message from this application must originate from. Messages of a different origin will be rejected.
   */
  public String messageOrigin() {
    return this.messageOrigin;
  }

  /**
   * URL to the manifest of this application.
   */
  public String manifestUrl() {
    return this.manifestUrl;
  }

  /**
   * Maximum time (in milliseconds) that the host waits until the manifest for this application is loaded. This is the effective timeout,
   * i.e, either the application-specific timeout as defined in {@link ApplicationConfig#manifestLoadTimeout}, or the global timeout as
   * defined in {@link MicrofrontendPlatformConfig#manifestLoadTimeout}, otherwise `undefined`.
   */
  public Integer manifestLoadTimeout() {
    return this.manifestLoadTimeout;
  }

  /**
   * Maximum time (in milliseconds) that the host waits for this application to signal readiness. This is the effective timeout, i.e, either
   * the application-specific timeout as defined in {@link ApplicationConfig#activatorLoadTimeout}, or the global timeout as defined in
   * {@link MicrofrontendPlatformConfig#activatorLoadTimeout}, otherwise `undefined`.
   */
  public Integer activatorLoadTimeout() {
    return this.activatorLoadTimeout;
  }

  /**
   * Indicates whether or not capability scope check is disabled for this application.
   */
  public boolean scopeCheckDisabled() {
    return this.scopeCheckDisabled;
  }

  /**
   * Indicates whether or not this application can issue intents for which it has not declared a respective intention.
   */
  public boolean intentionCheckDisabled() {
    return this.intentionCheckDisabled;
  }

  /**
   * Indicates whether or not 'Intention Registration API' is disabled for this application.
   */
  public boolean intentionRegisterApiDisabled() {
    return this.intentionRegisterApiDisabled;
  }

  public Application() {
  }

  public Application(String symbolicName, String name, String baseUrl, String messageOrigin, String manifestUrl, Integer manifestLoadTimeout, Integer activatorLoadTimeout, boolean scopeCheckDisabled, boolean intentionCheckDisabled, boolean intentionRegisterApiDisabled) {
    this.symbolicName = symbolicName;
    this.name = name;
    this.baseUrl = baseUrl;
    this.messageOrigin = messageOrigin;
    this.manifestUrl = manifestUrl;
    this.manifestLoadTimeout = manifestLoadTimeout;
    this.activatorLoadTimeout = activatorLoadTimeout;
    this.scopeCheckDisabled = scopeCheckDisabled;
    this.intentionCheckDisabled = intentionCheckDisabled;
    this.intentionRegisterApiDisabled = intentionRegisterApiDisabled;
  }

  @Override
  public String toString() {
    return "Application(symbolicName=" + this.symbolicName() + ", name=" + this.name() + ", baseUrl=" + this.baseUrl() + ", messageOrigin=" + this.messageOrigin() + ", manifestUrl=" + this.manifestUrl() + ", manifestLoadTimeout=" + this.manifestLoadTimeout() + ", activatorLoadTimeout=" + this.activatorLoadTimeout() + ", scopeCheckDisabled=" + this.scopeCheckDisabled() + ", intentionCheckDisabled=" + this.intentionCheckDisabled() + ", intentionRegisterApiDisabled=" + this.intentionRegisterApiDisabled() + ")";
  }
}
