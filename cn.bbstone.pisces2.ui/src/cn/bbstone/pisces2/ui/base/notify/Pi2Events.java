package cn.bbstone.pisces2.ui.base.notify;

public class Pi2Events {

	// ==================================== status bar ============
	/** Server/Client Status: online, offline, loading */
	public static final String PRESENCE = "statusbar/presence";

	/** server-client connected or not: connected, disconnected */
	public static final String CONNECTION = "statusbar/connection";

	/** User message update */
	public static final String OPERATION = "statusbar/operation";

	/** Messaging secure/unsecure */
	public static final String SECURITY = "statusbar/security";
	
	// ==================================== command ============
	/** startup, stop, config, exit */
	
	public static final String SERVER_STARTUP_SAVEPOINT = "command/server/startup/savepoint";
	public static final String SERVER_STARTUP_FILELIST = "command/server/startup/filelist";
	public static final String SERVER_STARTUP_CONNINFO = "command/server/startup/conninfo";
	public static final String SERVER_STARTUP_HANDLER = "command/server/startup/handler";
	
	public static final String CLIENT_BIZ_META_CREATED_SAVEPOINT = "command/client/biz/meta/created/notifySP";
	public static final String CLIENT_BIZ_META_CREATED_FILELIST = "command/client/biz/meta/created/notifyFL";
	
	
//	public static final String SHUTDOWN = "command/shutdown";
//	public static final String CONFIG = "command/config";
//	public static final String EXIT = "command/exit";
	
	
}
