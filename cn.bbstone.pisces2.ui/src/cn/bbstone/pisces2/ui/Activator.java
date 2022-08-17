package cn.bbstone.pisces2.ui;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.Properties;

import org.eclipse.core.runtime.FileLocator;
import org.eclipse.core.runtime.Path;
import org.osgi.framework.Bundle;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.slf4j.LoggerFactory;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.joran.JoranConfigurator;
import ch.qos.logback.core.joran.spi.JoranException;

public class Activator implements BundleActivator {

	private static BundleContext context;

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

		configureLogbackInBundle(bundleContext.getBundle());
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

	private void configureLogbackInBundle(Bundle bundle) throws JoranException, IOException {
		LoggerContext context = (LoggerContext) LoggerFactory.getILoggerFactory();
		JoranConfigurator jc = new JoranConfigurator();
		jc.setContext(context);
		context.reset();

		// this assumes that the logback.xml file is in the root of the bundle.
		URL logbackConfigFileUrl = FileLocator.find(bundle, new Path("logback.xml"), null);
		jc.doConfigure(logbackConfigFileUrl.openStream());
	}

}
