package ch.sbb.scion.rcp.microfrontend.model;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/interfaces/ApplicationConfig.html">ApplicationConfig</a>
 */
public class ApplicationConfig {
  /**
   * Unique symbolic name of this micro application. The symbolic name must be unique and contain only lowercase alphanumeric characters and
   * hyphens.
   */
  private String symbolicName;
  /**
   * URL to the application manifest.
   */
  private String manifestUrl;
  /**
   * Specifies the origin that messages from this application must have. Messages of a different origin will be rejected. If not explicitly
   * set, the origin is derived from the manifest URL or the base URL as specified in the manifest file. The explicit setting of an origin
   * is required, for example, when bridging messages.
   */
  private String messageOrigin;
  /**
   * Maximum time (in milliseconds) that the host waits until the manifest for this application is loaded. If set, overrides the global
   * timeout as configured in {@link MicrofrontendPlatformConfig#manifestLoadTimeout}.
   */
  private Long manifestLoadTimeout;
  /**
   * Maximum time (in milliseconds) for this application to signal readiness. If activating this application takes longer, the host logs an
   * error and continues startup. If set, overrides the global timeout as configured in
   * {@link MicrofrontendPlatformConfig#activatorLoadTimeout}.
   */
  private Long activatorLoadTimeout;
  /**
   * Excludes this micro application from registration, e.g. to not register it in a specific environment.
   */
  private Boolean exclude;
  /**
   * Controls whether this micro application can interact with private capabilities of other micro applications. By default, scope check is
   * enabled. Disabling scope check is strongly discouraged.
   */
  private Boolean scopeCheckDisabled;
  /**
   * Controls whether this micro application can interact with the capabilities of other apps without having to declare respective
   * intentions. By default, intention check is enabled. Disabling intention check is strongly discouraged.
   */
  private Boolean intentionCheckDisabled;
  /**
   * Controls whether this micro application can register and unregister intentions dynamically at runtime. By default, this API is
   * disabled. Enabling this API is strongly discouraged.
   */
  private Boolean intentionRegisterApiDisabled;

  public static class ApplicationConfigBuilder {
    private String symbolicName;
    private String manifestUrl;
    private String messageOrigin;
    private Long manifestLoadTimeout;
    private Long activatorLoadTimeout;
    private Boolean exclude;
    private Boolean scopeCheckDisabled;
    private Boolean intentionCheckDisabled;
    private Boolean intentionRegisterApiDisabled;

    ApplicationConfigBuilder() {
    }

    /**
     * Unique symbolic name of this micro application. The symbolic name must be unique and contain only lowercase alphanumeric characters and
     * hyphens.
     */
    public ApplicationConfig.ApplicationConfigBuilder symbolicName(String symbolicName) {
      this.symbolicName = symbolicName;
      return this;
    }

    /**
     * URL to the application manifest.
     */
    public ApplicationConfig.ApplicationConfigBuilder manifestUrl(String manifestUrl) {
      this.manifestUrl = manifestUrl;
      return this;
    }

    /**
     * Specifies the origin that messages from this application must have. Messages of a different origin will be rejected. If not explicitly
     * set, the origin is derived from the manifest URL or the base URL as specified in the manifest file. The explicit setting of an origin
     * is required, for example, when bridging messages.
     */
    public ApplicationConfig.ApplicationConfigBuilder messageOrigin(String messageOrigin) {
      this.messageOrigin = messageOrigin;
      return this;
    }

    /**
     * Maximum time (in milliseconds) that the host waits until the manifest for this application is loaded. If set, overrides the global
     * timeout as configured in {@link MicrofrontendPlatformConfig#manifestLoadTimeout}.
     */
    public ApplicationConfig.ApplicationConfigBuilder manifestLoadTimeout(Long manifestLoadTimeout) {
      this.manifestLoadTimeout = manifestLoadTimeout;
      return this;
    }

    /**
     * Maximum time (in milliseconds) for this application to signal readiness. If activating this application takes longer, the host logs an
     * error and continues startup. If set, overrides the global timeout as configured in
     * {@link MicrofrontendPlatformConfig#activatorLoadTimeout}.
     */
    public ApplicationConfig.ApplicationConfigBuilder activatorLoadTimeout(Long activatorLoadTimeout) {
      this.activatorLoadTimeout = activatorLoadTimeout;
      return this;
    }

    /**
     * Excludes this micro application from registration, e.g. to not register it in a specific environment.
     */
    public ApplicationConfig.ApplicationConfigBuilder exclude(Boolean exclude) {
      this.exclude = exclude;
      return this;
    }

    /**
     * Controls whether this micro application can interact with private capabilities of other micro applications. By default, scope check is
     * enabled. Disabling scope check is strongly discouraged.
     */
    public ApplicationConfig.ApplicationConfigBuilder scopeCheckDisabled(Boolean scopeCheckDisabled) {
      this.scopeCheckDisabled = scopeCheckDisabled;
      return this;
    }

    /**
     * Controls whether this micro application can interact with the capabilities of other apps without having to declare respective
     * intentions. By default, intention check is enabled. Disabling intention check is strongly discouraged.
     */
    public ApplicationConfig.ApplicationConfigBuilder intentionCheckDisabled(Boolean intentionCheckDisabled) {
      this.intentionCheckDisabled = intentionCheckDisabled;
      return this;
    }

    /**
     * Controls whether this micro application can register and unregister intentions dynamically at runtime. By default, this API is
     * disabled. Enabling this API is strongly discouraged.
     */
    public ApplicationConfig.ApplicationConfigBuilder intentionRegisterApiDisabled(Boolean intentionRegisterApiDisabled) {
      this.intentionRegisterApiDisabled = intentionRegisterApiDisabled;
      return this;
    }

    public ApplicationConfig build() {
      return new ApplicationConfig(this.symbolicName, this.manifestUrl, this.messageOrigin, this.manifestLoadTimeout, this.activatorLoadTimeout, this.exclude, this.scopeCheckDisabled, this.intentionCheckDisabled, this.intentionRegisterApiDisabled);
    }

    @Override
    public String toString() {
      return "ApplicationConfig.ApplicationConfigBuilder(symbolicName=" + this.symbolicName + ", manifestUrl=" + this.manifestUrl + ", messageOrigin=" + this.messageOrigin + ", manifestLoadTimeout=" + this.manifestLoadTimeout + ", activatorLoadTimeout=" + this.activatorLoadTimeout + ", exclude=" + this.exclude + ", scopeCheckDisabled=" + this.scopeCheckDisabled + ", intentionCheckDisabled=" + this.intentionCheckDisabled + ", intentionRegisterApiDisabled=" + this.intentionRegisterApiDisabled + ")";
    }
  }

  public static ApplicationConfig.ApplicationConfigBuilder builder() {
    return new ApplicationConfig.ApplicationConfigBuilder();
  }

  /**
   * Unique symbolic name of this micro application. The symbolic name must be unique and contain only lowercase alphanumeric characters and
   * hyphens.
   */
  public String symbolicName() {
    return this.symbolicName;
  }

  /**
   * URL to the application manifest.
   */
  public String manifestUrl() {
    return this.manifestUrl;
  }

  /**
   * Specifies the origin that messages from this application must have. Messages of a different origin will be rejected. If not explicitly
   * set, the origin is derived from the manifest URL or the base URL as specified in the manifest file. The explicit setting of an origin
   * is required, for example, when bridging messages.
   */
  public String messageOrigin() {
    return this.messageOrigin;
  }

  /**
   * Maximum time (in milliseconds) that the host waits until the manifest for this application is loaded. If set, overrides the global
   * timeout as configured in {@link MicrofrontendPlatformConfig#manifestLoadTimeout}.
   */
  public Long manifestLoadTimeout() {
    return this.manifestLoadTimeout;
  }

  /**
   * Maximum time (in milliseconds) for this application to signal readiness. If activating this application takes longer, the host logs an
   * error and continues startup. If set, overrides the global timeout as configured in
   * {@link MicrofrontendPlatformConfig#activatorLoadTimeout}.
   */
  public Long activatorLoadTimeout() {
    return this.activatorLoadTimeout;
  }

  /**
   * Excludes this micro application from registration, e.g. to not register it in a specific environment.
   */
  public Boolean exclude() {
    return this.exclude;
  }

  /**
   * Controls whether this micro application can interact with private capabilities of other micro applications. By default, scope check is
   * enabled. Disabling scope check is strongly discouraged.
   */
  public Boolean scopeCheckDisabled() {
    return this.scopeCheckDisabled;
  }

  /**
   * Controls whether this micro application can interact with the capabilities of other apps without having to declare respective
   * intentions. By default, intention check is enabled. Disabling intention check is strongly discouraged.
   */
  public Boolean intentionCheckDisabled() {
    return this.intentionCheckDisabled;
  }

  /**
   * Controls whether this micro application can register and unregister intentions dynamically at runtime. By default, this API is
   * disabled. Enabling this API is strongly discouraged.
   */
  public Boolean intentionRegisterApiDisabled() {
    return this.intentionRegisterApiDisabled;
  }

  public ApplicationConfig() {
  }

  public ApplicationConfig(String symbolicName, String manifestUrl, String messageOrigin, Long manifestLoadTimeout, Long activatorLoadTimeout, Boolean exclude, Boolean scopeCheckDisabled, Boolean intentionCheckDisabled, Boolean intentionRegisterApiDisabled) {
    this.symbolicName = symbolicName;
    this.manifestUrl = manifestUrl;
    this.messageOrigin = messageOrigin;
    this.manifestLoadTimeout = manifestLoadTimeout;
    this.activatorLoadTimeout = activatorLoadTimeout;
    this.exclude = exclude;
    this.scopeCheckDisabled = scopeCheckDisabled;
    this.intentionCheckDisabled = intentionCheckDisabled;
    this.intentionRegisterApiDisabled = intentionRegisterApiDisabled;
  }

  @Override
  public String toString() {
    return "ApplicationConfig(symbolicName=" + this.symbolicName() + ", manifestUrl=" + this.manifestUrl() + ", messageOrigin=" + this.messageOrigin() + ", manifestLoadTimeout=" + this.manifestLoadTimeout() + ", activatorLoadTimeout=" + this.activatorLoadTimeout() + ", exclude=" + this.exclude() + ", scopeCheckDisabled=" + this.scopeCheckDisabled() + ", intentionCheckDisabled=" + this.intentionCheckDisabled() + ", intentionRegisterApiDisabled=" + this.intentionRegisterApiDisabled() + ")";
  }
}
