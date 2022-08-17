package cn.bbstone.pisces2.config;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.net.URI;
import java.net.URISyntaxException;

import org.apache.commons.configuration2.PropertiesConfiguration;
import org.apache.commons.configuration2.sync.ReadWriteSynchronizer;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.bbstone.pisces2.comm.Const;
import cn.bbstone.pisces2.util.BFileUtil;

public class Config {
	private static Logger log = LoggerFactory.getLogger(Config.class);
	
	private static String configFile = "config.properties";
//	private static String defaultConfigFile = "config.default.properties";
	private static PropertiesConfiguration configs = new PropertiesConfiguration();

	private static File getConfigFile(String configFile) {
		URI uri = null;
		try {
			uri = Thread.currentThread().getContextClassLoader().getResource(configFile).toURI();
			return new File(uri);
		} catch (URISyntaxException e) {
			log.error("load config.properties error", e);
		}
		return null;
	}
	static {
		try {
			URI uri = Config.class.getClassLoader().getResource(configFile).toURI();
			configs.read(new FileReader(new File(uri)));
//			configs.read(new FileReader(getConfigFile(configFile)));
			configs.setSynchronizer(new ReadWriteSynchronizer());
		} catch (Exception ex) {
			log.error("parse config.properties error XXX", ex);
		}
	}

	public static PropertiesConfiguration configs() {
		return configs;
	}

	public static final String SSL_ENABLED_KEY = "ssl.enabled";

	public static final String SERVER_PORT_KEY = "server.port";
	public static final String SERVER_HOST_KEY = "server.host";

	public static final String SERVER_DIR_KEY = "server.dir";
	public static final String CLIENT_DIR_KEY = "client.dir";

	public static final String SERVER_FLI_DIR_KEY = "fli.server.dir";
	public static final String CLIENT_FLI_DIR_KEY = "fli.client.dir";

	public static final String FLI_FILTER_KEY = "fli.filter";
	public static final String CLIENT_CONN_NUM_KEY = "client.core.conn.num";
	public static final String CLIENT_RECV_BUFFER_KEY = "client.core.recv.buffer";

//	public static final String FLI_CACHE_SIZE = "fli.cache.size";

	public static final String FILE_TEMP_POSTFIX_KEY = "file.temp.postfix";

	public static final String SERVER_SSL_ROOT_FILE_KEY = "server.ssl.root_file";
	public static final String SERVER_SSL_KEY_FILE_KEY = "server.ssl.key_file";
	public static final String SERVER_SSL_CERT_CHAIN_FILE_KEY = "server.ssl.cert_chain_file";

	public static final String CLIENT_SSL_ROOT_FILE_KEY = "client.ssl.root_file";
	public static final String CLIENT_SSL_KEY_FILE_KEY = "client.ssl.key_file";
	public static final String CLIENT_SSL_CERT_CHAIN_FILE_KEY = "client.ssl.cert_chain_file";

	public static final String CLIENT_FILE_OVERWRITE = "client.file.overwrite";

	public static final String ENABLED = "Enabled";
	public static final String DISABLED = "Disabled";

	public static final String TRUE = "true";
	public static final String FALSE = "false";

	private static final String EMPTY_STR = "";
	/** ssl enabled */
	public static boolean sslEnabled() {return configs.getBoolean(SSL_ENABLED_KEY, false);}
	public static int port() {return configs.getInt(SERVER_PORT_KEY, 8899);}
	public static String host() {return configs.getString(SERVER_HOST_KEY, "0.0.0.0");}

	public static String serverDir() {return configs.getString(SERVER_DIR_KEY);}
	public static String clientDir() {return configs.getString(CLIENT_DIR_KEY);}

	public static String serverFliDir() {return configs.getString(SERVER_FLI_DIR_KEY);}
	public static String clientFliDir() {return configs.getString(CLIENT_FLI_DIR_KEY);}

	public static String fliFilter() {return configs.getString(FLI_FILTER_KEY);}

//	public static int fliCacheSize() { return configs.getInt(FLI_CACHE_SIZE); }

	public static int connNum() { return configs.getInt(CLIENT_CONN_NUM_KEY, 10); }

	public static String recvBufferSize() {
		return configs.getString(CLIENT_RECV_BUFFER_KEY, "32M");
	}

	/**
	 * only support M/m or K/k, e.g. 32M/32m, 32K/32k
	 *
	 * @return - value with unit B(Byte), because buffer store bytes.
	 */
	public static int recvBufferSizeInt() {
		try {
			String configBufferSize = recvBufferSize();
			String bufferSizeNum = configBufferSize.substring(0, configBufferSize.length() - 1);
			if (configBufferSize.endsWith("M") || configBufferSize.endsWith("m")) {
				return Integer.valueOf(bufferSizeNum) * 1024 * 1024;
			} else if (configBufferSize.endsWith("K") || configBufferSize.endsWith("k")) {
				return Integer.valueOf(bufferSizeNum) * 1024;
			}
		} catch (Exception e) {
			log.warn(String.format("get client receive buffer size error, will used default value(%d MB).", Const.DEFAULT_CLIENT_RECV_BUFFER_SIZE / (1024*1024)), e);
		}
		return Const.DEFAULT_CLIENT_RECV_BUFFER_SIZE;
	}

	public static String tempFilePostfix() {return configs.getString(FILE_TEMP_POSTFIX_KEY);}

	public static boolean isClientFileOverwrite() {
		return configs.getBoolean(CLIENT_FILE_OVERWRITE);
	}

	public static File serverSSLRootFile() {return readClasspathFile(configs.getString(SERVER_SSL_ROOT_FILE_KEY, EMPTY_STR));}
	public static File serverSSLKeyFile() {return readClasspathFile(configs.getString(SERVER_SSL_KEY_FILE_KEY, EMPTY_STR));}
	public static File serverSSLCertChainFile() {return readClasspathFile(configs.getString(SERVER_SSL_CERT_CHAIN_FILE_KEY, EMPTY_STR));}

	public static File clientSSLRootFile() {return readClasspathFile(configs.getString(CLIENT_SSL_ROOT_FILE_KEY, EMPTY_STR));}
	public static File clientSSLKeyFile() {return readClasspathFile(configs.getString(CLIENT_SSL_KEY_FILE_KEY, EMPTY_STR));}
	public static File clientSSLCertChainFile() {return readClasspathFile(configs.getString(CLIENT_SSL_CERT_CHAIN_FILE_KEY, EMPTY_STR));}

	private static final String CLASSPATH_PREFIX = "classpath:";
	private static File readClasspathFile(String path) {
		File file = null;
		if (StringUtils.isNotBlank(path) && path.startsWith(CLASSPATH_PREFIX)) {
			String classpath = path.substring(CLASSPATH_PREFIX.length());
			classpath = BFileUtil.convertToLocalePath(classpath);
			log.debug("path: {}, classpath: {}", path, classpath);
			URI uri = null;
			try {
				uri = Thread.currentThread().getContextClassLoader().getResource(classpath).toURI();
				log.debug("uri: {}", uri.toString());
			} catch (URISyntaxException e) {
				log.error("read classpath file error.", e);
			}
			file = new File(uri);
		}
		return file;
	}



	/**
	 * only update property in the cache, not save to file
	 * @param key
	 * @param value
	 */
	public static void setProperty(String key, Object value) {
		configs.setProperty(key, value);
	}

	/**
	 * update properties cache and save the update to disk(file)
	 * @param key
	 * @param value
	 */
	public static void setPropertyAndSave(String key, Object value) {
		setProperty(key, value);
		saveUpdate();
	}

	/**
	 * batch save the update to file(disk)
	 */
	public static void saveUpdate() {
		try {
			configs.getLayout().save(configs, new FileWriter(getConfigFile(configFile)));
		} catch (Exception e) {
			log.error("save config file update error", e);
		}
	}


	public static String test() { return configs.getString("test.a");}

//	public static void main(String[] args) {
//		System.out.println(test());
//		setProperty("test.a", "YY12Y");
//		setProperty("test.b", 113222);
//		saveUpdate();
//		System.out.println(test());
//	}

}
