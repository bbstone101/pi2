package cn.bbstone.pisces2.ui.base;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.eclipse.core.runtime.preferences.IEclipsePreferences;

public class Pi2ContextUtil {
	
	private static Map<String, Object> contextMap = new ConcurrentHashMap<>();
	
	
	public static String getRunAs() {
//		if (contextMap.get(CtxKey.RUN_AS_KEY))
		return String.valueOf(contextMap.get(CtxKey.RUN_AS_KEY));
	}
	
	// 
	public static void setRunAs(String runAs) {
		contextMap.put(CtxKey.RUN_AS_KEY, runAs);
	}
	
	public static RunMode getRunMode() {
		return (RunMode)contextMap.get(CtxKey.RUN_MODE_KEY);
	}
	
	public static void setRunMode(RunMode runMode) {
		contextMap.put(CtxKey.RUN_MODE_KEY, runMode);
	}
	
	public static void setRunning(Boolean isRunning) {
		contextMap.put(CtxKey.IS_RUNNING_KEY, isRunning);
	}
	
	public static Boolean isRunning() {
		Object val = contextMap.get(CtxKey.IS_RUNNING_KEY);
		if (val != null) {
			return (Boolean) val;
		}
		return false;
	}
	
	public static void setAnyClientConnected(Boolean connected) {
		contextMap.put(CtxKey.ANY_CLIENT_CONNECTED_KEY, connected);
	}
	
	public static boolean isAnyClientConnected() {
		Object val = contextMap.get(CtxKey.ANY_CLIENT_CONNECTED_KEY);
		if (val != null) {
			return (Boolean) val;
		}
		return false;
	}
	
	
	public static void setPreference(IEclipsePreferences preferences) {
		contextMap.put(CtxKey.PREFERENCE_KEY, preferences);
	}
	
	public static IEclipsePreferences getPreference() {
		Object val = contextMap.get(CtxKey.PREFERENCE_KEY);
		if (val == null) return null;
		return (IEclipsePreferences)val;
	}
	
	
	
	
	
	
	public static final class CtxKey {
		public static final String RUN_AS_KEY = "RUN_AS_KEY";
		public static final String RUN_MODE_KEY = "RUN_MODE_KEY";
		
		public static final String IS_RUNNING_KEY = "IS_RUNNING_KEY";
		
		public static final String ANY_CLIENT_CONNECTED_KEY = "ANY_CLIENT_CONNECTED_KEY";
		
		public static final String PREFERENCE_KEY = "PREFERENCE_KEY";
		
		
	}
	
	public static void reset() {
		contextMap.clear();
		
	}
	

}
