package model;

import java.io.Serializable;

public abstract class Masu implements Serializable{
	String imgPath;
	int value;
	boolean click;
	
	public Masu() {
		this.click=false;
	}
	public int getValue() {
		return value;
	}
	public String getImgPath() {
		if (isClick()) {
			return imgPath;			
		}
		return "img/NomalMasu.png";
	}
	public boolean isClick() {
		return click;
	}
	public void setClick(boolean click) {
		this.click = click;
	}
}