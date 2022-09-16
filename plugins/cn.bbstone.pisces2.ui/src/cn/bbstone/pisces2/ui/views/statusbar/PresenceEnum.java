package cn.bbstone.pisces2.ui.views.statusbar;

import org.eclipse.swt.graphics.Image;

import au.com.cybersearch2.controls.ImageFactory;

/**
 * server/client status
 * 
 * 
 * @author bbstone
 *
 */
public enum PresenceEnum {
	
	online("Online", "icons/statusbar/online.gif"), 
    loading("Loading", "icons/statusbar/loading16.png"),
    offline("Offline", "icons/statusbar/offline.gif"); 
    
	private String displayText;
	private String imagePath;
	
	PresenceEnum(String displayText, String imagePath) {
		this.displayText = displayText;
		this.imagePath = imagePath;
	}
	
	public String getDisplayText() {
		return this.displayText;
	}

	public Image getMappedImage(ImageFactory imageFactory) {
		return imageFactory.getImage(imagePath);
	}
	
	
}
