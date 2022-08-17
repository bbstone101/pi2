package cn.bbstone.pisces2.ui.views.bak;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.bbstone.pisces2.model.ConfigService;

@Component
public class Consumer {
	private static Logger log = LoggerFactory.getLogger(Consumer.class);
	
	@Reference
	ConfigService configService;
	
	@Activate
    public void activate() {
//        System.out.println("Activate called");
        log.info("Activate called");
//        System.out.println("Loading Config " + configService.load());
        
    }
	
}
