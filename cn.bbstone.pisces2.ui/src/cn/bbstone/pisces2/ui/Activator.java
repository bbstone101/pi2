package cn.bbstone.pisces2.ui;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.Properties;

import org.eclipse.core.runtime.FileLocator;
import org.eclipse.core.runtime.Path;
import org.eclipse.core.runtime.Platform;
import org.osgi.framework.Bundle;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;
import org.slf4j.LoggerFactory;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.PatternLayout;
import ch.qos.logback.classic.joran.JoranConfigurator;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.encoder.LayoutWrappingEncoder;
import ch.qos.logback.core.joran.spi.JoranException;
import cn.bbstone.e4.ui.log.appender.E4LogbackAppender;

public class Activator implements BundleActivator {

//	@Inject
//	private E4LogbackAppender<ILoggingEvent> e4LogbackAppender;
	
	private static BundleContext context;
	
//	private static LoggerContext loggerContext;

	/** Bundle in BundleContext of most recent start() call */
	private static Bundle bundle;

	static BundleContext getContext() {
		return context;
	}

	private static final String configFile = "conf/config.properties";
	public static Properties properties = new Properties();

	@Override
	public void start(BundleContext bundleContext) throws Exception {
		setContext(bundleContext);
		setBundle(bundleContext.getBundle());

		URL url = bundleContext.getBundle().getResource(configFile);
		URL fileUrl = FileLocator.toFileURL(url);
		File file = new File(fileUrl.getPath());
		properties.load(new FileReader(file));

//		context.registerService(ConfigPropertiesService.class.getSimpleName(), ConfigPropertiesService.class, properties);
//		PropertiesConfiguration configs = new PropertiesConfiguration();
//		configs.read(new FileReader(file));

//		preloadClass();
//		bundle.loadClass("cn.bbstone.e4.ui.log.appender.E4LogbackAppender");

		configureLogbackInBundle(bundleContext.getBundle());
		
		// create instance of class
//		IEclipseContext localCtx = EclipseContextFactory.create();
//		E4LogbackAppender<ILoggingEvent> e4Appender =  ContextInjectionFactory.make(E4LogbackAppender.class, localCtx);
//		localCtx.set(E4LogbackAppender.class.getName(), e4Appender);
		
//		E4LogbackAppender<ILoggingEvent> e4Appender = new E4LogbackAppender<ILoggingEvent>();
//		ServiceRegistration<?> sr = bundleContext.registerService(E4LogbackAppender.class, e4Appender, null);
		
//		IEclipseContext eclipseContext = EclipseContextFactory.getServiceContext(bundleContext);
//		E4LogbackAppender<ILoggingEvent> e4Appender =  ContextInjectionFactory.make(E4LogbackAppender.class, eclipseContext);
//		eclipseContext.set(E4LogbackAppender.class.getName(), e4Appender);
		
//		@SuppressWarnings("unchecked")
//		E4LogbackAppender<ILoggingEvent> appender = (E4LogbackAppender<ILoggingEvent>)localCtx.get("e4LogbackAppender");
//		bundleContext.registerService(null, null, null)
		
//		addCustomizeAppender(loggerContext, e4LogbackAppender);
		
//		addCustomizeAppender(loggerContext, e4Appender);
	}

	@Override
	public void stop(BundleContext bundleContext) throws Exception {
		Activator.context = null;
	}

	/**
	 * Set bundle context singleton. Keeps Findbugs happy when set by method call
	 * from non-static class member.
	 * 
	 * @return BundleContext
	 */
	static void setContext(BundleContext bundleContext) {
		context = bundleContext;
	}

	/**
	 * Set bundle singleton. Keeps Findbugs happy when set by method call from
	 * non-static class member.
	 * 
	 * @return Bundle
	 */
	static void setBundle(Bundle value) {
		bundle = value;
	}

	static public Bundle getBundle() {
		return bundle;
	}

	public static Object getProp(String key) {
		return properties.get(key);
	}

	private LoggerContext configureLogbackInBundle(Bundle bundle) throws JoranException, IOException {
		LoggerContext loggerContext = (LoggerContext) LoggerFactory.getILoggerFactory();
		JoranConfigurator jc = new JoranConfigurator();
		jc.setContext(loggerContext);
		loggerContext.reset();

		// this assumes that the logback.xml file is in the root of the bundle.
		URL logbackConfigFileUrl = FileLocator.find(bundle, new Path("logback.xml"), null);

		// following doConfigure will used classLoader of bundle(ch.qos.logback.core),
		// so class not define in this bundle will not found
		jc.doConfigure(logbackConfigFileUrl.openStream());

		// ***** NOTICE: ******
		// class loader(which load logback.xml) of bundle(Bundle-SymbolicName:
		// ch.qos.logback.core) cannot load class in
		// bundle(Bundle-SymbolicName: cn.bbstone.e4.ui.log) class
		// cn.bbstone.e4.ui.log.appender.E4LogbackAppender,
		// because the two bundle has different class loader, refer:
		// https://www.vogella.com/tutorials/OSGi/article.html#specifying-the-api-of-a-plug-in-and-its-dependencies

		// TODO load E4LogbackAppender
//		addCustomizeAppender(context);
		
		return loggerContext;
	}

	public static void addCustomizeAppender(LoggerContext context, E4LogbackAppender<ILoggingEvent> e4Appender) {
//		E4LogbackAppender<ILoggingEvent> e4Appender = new E4LogbackAppender<ILoggingEvent>();
		e4Appender.setContext(context);
		e4Appender.setName("console-logview");
		LayoutWrappingEncoder<ILoggingEvent> encoder = new LayoutWrappingEncoder<ILoggingEvent>();
		encoder.setContext(context);

		PatternLayout layout = new PatternLayout();
		layout.setPattern("%d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{50}:%line - %msg%n");
//      layout.setPattern("%d{HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n");
//      TTLLLayout layout = new TTLLLayout();

		layout.setContext(context);
		layout.start();
		encoder.setLayout(layout);

		e4Appender.setEncoder(encoder);
		e4Appender.start();
		
		Logger rootLogger = context.getLogger(Logger.ROOT_LOGGER_NAME);
		rootLogger.addAppender(e4Appender);
	}

	private void preloadClass() {
		try {
			Bundle bundle = Platform.getBundle("ch.qos.logback.core");
			Class clazz = bundle.loadClass("cn.bbstone.e4.ui.log.appender.E4LogbackAppender");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static BundleContext getBundleContext() {
		return context;
	}

}
