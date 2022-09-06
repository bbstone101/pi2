package cn.bbstone.pisces2.ui.base.util;

import org.eclipse.core.runtime.preferences.DefaultScope;
import org.eclipse.core.runtime.preferences.IEclipsePreferences;
import org.osgi.framework.FrameworkUtil;

/**
 * current util class belongs to bundle as the preferences node bundle
 * 
 * @author bbstone
 *
 */
public class PreferenceUtil {

	public static IEclipsePreferences getPreference() {
		return getPreference(PreferenceUtil.class);
	}

	public static IEclipsePreferences getPreference(Class<?> clazz) {
		IEclipsePreferences preferences = DefaultScope.INSTANCE
				.getNode(FrameworkUtil.getBundle(clazz).getSymbolicName());
		return preferences;
	}

}
