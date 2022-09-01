package cn.bbstone.pisces2.ui.views.statusbar;

import org.eclipse.swt.graphics.Image;

import au.com.cybersearch2.controls.ImageFactory;

public enum ConnectionEnum {

	connected("Connected", "icons/statusbar/link16.png"),
	disconnected("Disconnected", "icons/statusbar/brokenLink16.png"); 
    
	private String displayText;
	private String imagePath;
	
	ConnectionEnum(String displayText, String imagePath) {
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
