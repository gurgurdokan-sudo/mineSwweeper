package model;

public class OpenLogic {
	//マップと座標が送られてくるとそのマスが爆弾なら9を、それ以外の場合は周囲の爆弾の数と同じ数字を返す

	public static void execuse(Masu[][] map, Integer tate, Integer yoko) {
		if (map[tate][yoko].getValue()<1) {
			judge(map, tate, yoko);
		}else if (map[tate][yoko].getValue()>0) {
			map[tate][yoko].setClick(true);
		}
	}
	public static void judge(Masu[][] map, Integer tate, Integer yoko) {

		map[tate][yoko].setClick(true);
		/*
		 * if(map[tate][yoko].getValue()==0){
		 * 周囲８マスをみてvalueが１～８の時falseをtrueにするメソッド
		 * }
		 */
		if (tate != 0 && yoko != 0) {
			if (map[tate - 1][yoko - 1].getValue() == 0 && map[tate - 1][yoko - 1].isClick() == false) {//7
				judge(map, tate - 1, yoko - 1);
				//↑中身が０なら空く
			} else if (map[tate - 1][yoko - 1].getValue() < 9) {
				map[tate - 1][yoko - 1].setClick(true);
			}
		}

		if (tate != 0) {
			if (map[tate - 1][yoko].getValue() == 0 && map[tate - 1][yoko].isClick() == false) {//8
				judge(map, tate - 1, yoko);
			} else if (map[tate - 1][yoko].getValue() < 9) {
				map[tate - 1][yoko].setClick(true);
			}
		}

		if (yoko != map[0].length - 1 && tate != 0) {
			if (map[tate - 1][yoko + 1].getValue() == 0 && map[tate - 1][yoko + 1].isClick() == false) {//9
				judge(map, tate - 1, yoko - 1);
			} else if (map[tate - 1][yoko + 1].getValue() < 9) {
				map[tate - 1][yoko + 1].setClick(true);
			}
		}
		if (yoko != map[0].length - 1) {
			if (map[tate][yoko + 1].getValue() == 0 && map[tate][yoko + 1].isClick() == false) {//6
				judge(map, tate, yoko + 1);
			} else if (map[tate][yoko + 1].getValue() < 9) {
				map[tate][yoko + 1].setClick(true);
			}
		}
		if (yoko != 0) {
			if (map[tate][yoko - 1].getValue() == 0 && map[tate][yoko - 1].isClick() == false) {//4
				judge(map, tate, yoko - 1);
			} else if (map[tate][yoko - 1].getValue() < 9) {
				map[tate][yoko - 1].setClick(true);
			}
		}

		if (yoko != 0 && tate != map.length - 1) {
			if (map[tate + 1][yoko - 1].getValue() == 0 && map[tate + 1][yoko - 1].isClick() == false) {//1
				judge(map, tate + 1, yoko - 1);
			} else if (map[tate + 1][yoko - 1].getValue() < 9) {
				map[tate + 1][yoko - 1].setClick(true);
			}
		}

		if (tate != map.length - 1) {
			if (map[tate + 1][yoko].getValue() == 0 && map[tate + 1][yoko].isClick() == false) {//2
				judge(map, tate + 1, yoko);
			} else if (map[tate + 1][yoko].getValue() < 9) {
				map[tate + 1][yoko].setClick(true);
			}
		}

		if (yoko != map[0].length - 1 && tate != map.length - 1) {
			if (map[tate + 1][yoko + 1].getValue() == 0 && map[tate + 1][yoko + 1].isClick() == false) {//3
				judge(map, tate + 1, yoko + 1);
			} else if (map[tate + 1][yoko + 1].getValue() < 9) {
				map[tate + 1][yoko + 1].setClick(true);
			}
		}

	}
	/*１～８をtrueにするメソッド
	 * public static void open(Masu[][] map,int tate,int yoko){
	 * 	if (tate != 0 && yoko != 0) {
		if (map[tate - 1][yoko - 1].getValue()>=1&&map[tate - 1][yoko - 1].getValue<=8) {//7
		map[tate - 1][yoko - 1].isClick=true;
		} else {
		
		}
	}
	//ここから下は未変更
	if (tate != 0) {
		if (map[tate - 1][yoko].getValue()==0&&map[tate - 1][yoko].isClick()==false) {//8
			judge(map,tate - 1,yoko);
		} else {
			
		}
	}
	
	if (yoko != map[0].length - 1 && tate != 0) {
		if (map[tate - 1][yoko + 1].getValue()==0&&map[tate - 1][yoko + 1].isClick()==false) {//9
			judge(map,tate - 1,yoko - 1);
		} else {
			
		}
	}
	if (yoko != map[0].length - 1) {
		if (map[tate][yoko + 1].getValue()==0&&map[tate][yoko + 1].isClick()==false) {//6
			judge(map,tate,yoko + 1);
		} else {
			
		}
	}
	if (yoko != 0) {
		if (map[tate][yoko - 1].getValue()==0&&map[tate][yoko - 1].isClick()==false) {//4
			judge(map,tate,yoko-1);
		} else {
			
		}
	}
	
	if (yoko != 0 && tate != map.length - 1) {
		if (map[tate + 1][yoko - 1].getValue()==0&&map[tate + 1][yoko - 1].isClick()==false) {//1
			judge(map,tate+1,yoko-1);
		} else {
			
		}
	}
	
	if (tate != map.length - 1) {
		if (map[tate + 1][yoko].getValue()==0&&map[tate + 1][yoko].isClick()==false) {//2
			judge(map,tate+1,yoko);
		} else {
			
		}
	}
	
	if (yoko != map[0].length - 1 && tate != map.length - 1) {
		if (map[tate + 1][yoko + 1].getValue()==0&&map[tate + 1][yoko + 1].isClick()==false) {//3
			judge(map,tate+1,yoko+1);
		} else {
			
		}
	}
	
	 */
}
