package cn.bbstone.pisces2.ui.preference;

import org.eclipse.core.runtime.preferences.AbstractPreferenceInitializer;
import org.eclipse.core.runtime.preferences.IEclipsePreferences;
import org.eclipse.core.runtime.preferences.IEclipsePreferences.PreferenceChangeEvent;
import org.eclipse.core.runtime.preferences.InstanceScope;
import org.osgi.service.prefs.BackingStoreException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.bbstone.pisces2.ui.Activator;

public class DefaultValuesInitializer extends AbstractPreferenceInitializer {
	private static Logger log = LoggerFactory.getLogger(DefaultValuesInitializer.class);
	

	public static final String NODE_PATH = "cn.bbstone.pisces2.ui"; //FrameworkUtil.getBundle(DefaultValuesInitializer.class).getSymbolicName();
	
	public DefaultValuesInitializer() {
		log.info("DefaultValuesInitializer constructed.");
		
	}

	@Override
	public void initializeDefaultPreferences() {
		// cn.bbstone.pisces2.ui
//		String symbolicName = FrameworkUtil.getBundle(getClass()).getSymbolicName();
//		System.out.println("symbolicName: " + NODE_PATH);
		log.info("symbolicName: {}", NODE_PATH);
		
		IEclipsePreferences preferences = InstanceScope.INSTANCE.getNode(NODE_PATH);
//		IEclipsePreferences preferences = DefaultScope.INSTANCE.getNode(NODE_PATH);
		if (preferences != null) {
			// NOTICE!!!: DefaultScope will not trigger PreferenceChangeEvent
			preferences.addPreferenceChangeListener(new IEclipsePreferences.IPreferenceChangeListener() {
				@Override
				public void preferenceChange(PreferenceChangeEvent event) {
					if("port".equals(event.getKey()) ) {
//						System.out.println("Key: port, Value: old: " + event.getOldValue() + ", new: " + event.getNewValue());
						log.info("Key: port, Value: old: {} , new: {}", event.getOldValue(), event.getNewValue());
					}
				}
			});
			// initial the default value of 
			// TODO load default values from config.properties.default template
			String filter = (String)Activator.getProp("fli.filter");
			String port = (String)Activator.getProp("server.port");
			String host = (String)Activator.getProp("server.host");
			String rootPath = (String)Activator.getProp("server.dir");
			preferences.put("port", port); //"8899");
			preferences.put("host", host); //"localhost");
			preferences.put("fileFilter", filter); //".DS_Store,.mvn,.git");
			preferences.put("rootPath", rootPath); //"/Users/bbstone/workdir/assets");
			preferences.put("runMode", "server"); // default Pi2 run as server
			
//			preferences.put("prefCombo", "value2");
//			preferences.put("prefColor", StringConverter.asString(new RGB(0, 255, 0)));
//			preferences.putBoolean("prefBoolean", true);
//			preferences.put("prefString", "Default string value");

			
			try {
				preferences.flush();
			} catch (BackingStoreException e) {
			}
		}

	}

}
