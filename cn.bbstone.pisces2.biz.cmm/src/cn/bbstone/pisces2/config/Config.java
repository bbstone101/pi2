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

public interface Config {

	public ConfigModel load(String serverOrClient, ClassLoader classLoader);
	public ConfigModel getModel();
	public void store(ConfigModel config);

}
