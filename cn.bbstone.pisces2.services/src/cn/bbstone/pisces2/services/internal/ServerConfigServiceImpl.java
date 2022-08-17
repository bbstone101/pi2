package cn.bbstone.pisces2.services.internal;

import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.bbstone.pisces2.model.Config;
import cn.bbstone.pisces2.model.ConfigService;


@Component
public class ServerConfigServiceImpl implements ConfigService {
	
	private Logger log = LoggerFactory.getLogger(getClass());
	

	@Override
	public Config load() {
		log.info("[TODO] implement load data to Config Object from ~/.fli_server/fli.idx");
		Config config = new Config();
		
		// TODO not load properties like following, just load from Activator.start() method
		config.setPort(cn.bbstone.pisces2.config.Config.port());
		config.setHost(cn.bbstone.pisces2.config.Config.host());
		config.setFilter(cn.bbstone.pisces2.config.Config.fliFilter());
		config.setRootPath(cn.bbstone.pisces2.config.Config.serverDir());
		
		return config;
	}

	@Override
	public void store(Config config) {
		log.info("[TODO] implement store data to ~/.fli_server/fli.idx from Config Object");
		// TODO save config data to file
		
	}
	
	
	
	

}
