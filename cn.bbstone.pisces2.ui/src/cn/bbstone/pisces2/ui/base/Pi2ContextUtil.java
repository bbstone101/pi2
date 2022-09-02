package cn.bbstone.pisces2.ui.base;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Pi2ContextUtil {
	
	private static Map<String, Object> contextMap = new ConcurrentHashMap<>();
	
	
	public static String getRunAs() {
//		if (contextMap.get(CtxKey.RUN_AS_KEY))
		return String.valueOf(contextMap.get(CtxKey.RUN_AS_KEY));
	}
	
	public static void setRunAs(String runAs) {
		contextMap.put(CtxKey.RUN_AS_KEY, runAs);
	}
	
	public static RunMode getRunMode() {
		return (RunMode)contextMap.get(CtxKey.RUN_MODE_KEY);
	}
	
	public static void setRunMode(RunMode runMode) {
		contextMap.put(CtxKey.RUN_MODE_KEY, runMode);
	}
	
	
	
	public static final class CtxKey {
		public static final String RUN_AS_KEY = "RUN_AS_KEY";
		public static final String RUN_MODE_KEY = "RUN_MODE_KEY";
		
		
		
	}
	
	

}
