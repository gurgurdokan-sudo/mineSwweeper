package model;

import java.util.function.Supplier;

public class MasuMakeLogic {

	static final int maxRow = 16;/*２次元配列のmaxの高さ数(縦)*/
	static final int maxColme = 16;/*２次元配列のmaxの列数(横/レコード)*/

	public static Masu[][] makeMasu(int masuX, int masuY) {
		Bomb bomb = new Bomb();//Bombクラスは同じクラスをインスタンス
		Masu[][] masuMaps = new Masu[maxRow][maxColme];
		for (int i = 0; i < masuMaps.length; i++) {
			for (int j = 0; j < masuMaps[i].length; j++) {
				masuMaps[i][j] = new Normal();
			} //初期化　全てNormlクラスにする
		}
		//randomNomberを作成するSupplierを定義
		Supplier<Integer> ran = () -> new java.util.Random().nextInt(16);
		//Bombが40になるまで
		int bombCount = 0;
		while (bombCount < 40) {
			//random縦,random横 位置を判定
			int row = ran.get();
			int colme = ran.get();
			if (row == masuX || row == masuX - 1 || row == masuX + 1) {//自分のマスと周囲8マスにrandomがない事を確認できたら
				if (colme == masuY || colme == masuY - 1 || colme == masuY + 1) {
					continue;//押したボタンの周りがrandomだったらSKIP
				}
			}
			if (!(masuMaps[row][colme] instanceof Bomb)) {//Bombが同じマスに作られない様にする
				masuMaps[row][colme] = bomb;//インスタンスから代入
				bombCount++;//whileで使っているカウントを増やす
			}
		}
		for (int x = 0; x < masuMaps.length; x++) {
			for (int y = 0; y < masuMaps[x].length; y++) {
				if ((masuMaps[x][y] instanceof Bomb)) {
					continue;//自分がBombならskip
				}
				final int[] plusY = { -1/*1の位置*/, 0/*2の位置*/, 1/*3の位置*/, 1/*6の位置*/, 1/*9の位置*/,
						0/*8の位置*/, -1/*7の位置*/, -1/*4の位置*/ }; // 左中右
				final int[] plusX = { 1/*1の位置*/, 1/*2の位置*/, 1/*3の位置*/, 0/*6の位置*/, -1/*9の位置*/,
						-1/*8の位置*/, -1/*7の位置*/, 0/*4の位置*/ }; // 上中下
				//自分と周囲8マスをFinal変数でセットしてfor文で使う

				if (y == 0 && x < masuMaps.length - 1) {//7番目の位置目線
					int lookBomb = 0;//854番目の位置だけを見る
					for (int k = 1; k <= 3; k++) {//236
						int newI = x + plusX[k];
						int newJ = y + plusY[k];
						if (newI >= 0 && newI < maxRow && newJ >= 0 && newJ < maxColme) {
							if ((masuMaps[newI][newJ] instanceof Bomb)) {
								lookBomb++;
							}
						}
					}
					masuMaps[x][y] = makeInstance(lookBomb);
				}
				if (y == 0 && x == masuMaps.length) {//左下1番目の位置目線
					int lookBomb = 0;
					for (int k = 3; k <= 3; k++) {//698
						int newI = x + plusX[k];
						int newJ = y + plusY[k];
						if ((masuMaps[newI][newJ] instanceof Bomb)) {
							lookBomb++;
						}
						masuMaps[x][y] = makeInstance(lookBomb);
					}
				}
				if (y == 0 && x != 0 && x < masuMaps.length - 1) {//真ん中4目線
					int lookBomb = 0;
					for (int k = 1; k <= 5; k++) {//23698
						int newI = x + plusX[k];
						int newJ = y + plusY[k];
						if ((masuMaps[newI][newJ] instanceof Bomb)) {//7番目の位置
							lookBomb++;
						}
						masuMaps[x][y] = makeInstance(lookBomb);
					}
				}
				if (y == 0 && x == masuMaps.length) {//左下1番目の位置目線
					int lookBomb = 0;
					for (int k = 3; k <= 3; k++) {//698
						int newI = x + plusX[k];
						int newJ = y + plusY[k];
						if ((masuMaps[newI][newJ] instanceof Bomb)) {
							lookBomb++;
						}
						masuMaps[x][y] = makeInstance(lookBomb);
					}
				} //左下側おわり
				if (y == masuMaps.length - 1 && x == 0) {//9の位置目線
					int lookBomb = 0;
					for (int k = 0; k < 8; k++) {//412
						if (k < 2 || 7 == k) {
							int newI = x + plusX[k];
							int newJ = y + plusY[k];
							if ((masuMaps[newI][newJ] instanceof Bomb)) {
								lookBomb++;
							}
						}
						masuMaps[x][y] = makeInstance(lookBomb);
					}
				}
				if (y == masuMaps.length - 1 && x != 0 && x == masuMaps.length - 1) {//3目線
					int lookBomb = 0;
					for (int k = 5; k < 8; k++) {//874
						int newI = x + plusX[k];
						int newJ = y + plusY[k];
						if ((masuMaps[newI][newJ] instanceof Bomb)) {
							lookBomb++;
						}
						masuMaps[x][y] = makeInstance(lookBomb);
					}
				}
				if (y == masuMaps.length - 1 && x != 0 && x != masuMaps.length - 1) {//真ん中6目線
					int lookBomb = 0;
					for (int k = 0; k < 8; k++) {//12874
						if (k < 2 || 5 <= k) {
							int newI = x + plusX[k];
							int newJ = y + plusY[k];
							if ((masuMaps[newI][newJ] instanceof Bomb)) {
								lookBomb++;
							}
						}
						masuMaps[x][y] = makeInstance(lookBomb);
					}
				}
				if (x < 1 && y > 0 && y != masuMaps[x].length - 1) {
					int lookBomb = 0;
					for (int k = 0; k < 8; k++) {//12364
						if (k < 4 || 7 <= k) {
							int newI = x + plusX[k];
							int newJ = y + plusY[k];
							if ((masuMaps[newI][newJ] instanceof Bomb)) {
								lookBomb++;
							}
						}
						masuMaps[x][y] = makeInstance(lookBomb);
					}
				}
				if (x == masuMaps.length - 1 && y > 0 && y != masuMaps[x].length - 1) {
					int lookBomb = 0;
					for (int k = 3; k < 8; k++) {//69874
						int newI = x + plusX[k];
						int newJ = y + plusY[k];
						if ((masuMaps[newI][newJ] instanceof Bomb)) {
							lookBomb++;
						}
						masuMaps[x][y] = makeInstance(lookBomb);
					}
				}
				//今まで作ったNormal以外のクラスをスキップ
				if (!(masuMaps[x][y] instanceof Normal)) {
					continue;
				} else if (x != 0 && y != 0 && x != masuMaps.length - 1 && y != masuMaps[x].length - 1) {
					int lookBomb = 0;
					for (int k = 0; k < 8; k++) {
						int newI = x + plusX[k];
						int newJ = y + plusY[k];
						if ((masuMaps[newI][newJ] instanceof Bomb)) {
							lookBomb++;
						}
						masuMaps[x][y] = makeInstance(lookBomb);
					}
				}

			}
		}
		//test用print
		for (int i = 0; i < masuMaps.length; i++) {
			for (int j = 0; j < masuMaps[i].length; j++) {
				System.out.print(masuMaps[i][j].getValue() + " ");
				if (j == masuMaps.length - 1) {
					System.out.print("\n");
				}
			}
		}
		return masuMaps;
	}//method end

	public static Masu makeInstance(int lookBomb) {
		switch (lookBomb) {
		case 1:
			return new Masu1();
		case 2:
			return new Masu2();
		case 3:
			return new Masu3();
		case 4:
			return new Masu4();
		case 5:
			return new Masu5();
		case 6:
			return new Masu6();
		case 7:
			return new Masu7();
		case 8:
			return new Masu8();
		default:
			return new Normal();
		}
	}//method end
}//main end
