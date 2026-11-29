package uygulama;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import zemin.Zemin;

public class Harita {

	private final int genislik;
	private final int yukseklik;

	private final Zemin[][] zeminler;
	private final List<Robot> robotlar;

	public Harita(int genislik, int yukseklik) {

		if (genislik <= 0 || yukseklik <= 0) {
			throw new IllegalArgumentException("Harita boyutlari pozitif olmali");
		}

		this.genislik = genislik;
		this.yukseklik = yukseklik;

		zeminler = new Zemin[yukseklik][genislik];
		robotlar = new ArrayList<>();
	}

	public int getGenislik() {
		return genislik;
	}

	public int getYukseklik() {
		return yukseklik;
	}

	public boolean sinirIcindeMi(int x, int y) {

		return x >= 0 && x < genislik && y >= 0 && y < yukseklik;
	}

	public void zeminEkle(int x, int y, Zemin zemin) {

		if (!sinirIcindeMi(x, y)) {
			throw new IllegalArgumentException("Harita disi koordinat");
		}

		zeminler[y][x] = zemin;
	}

	public Zemin getZemin(int x, int y) {

		if (!sinirIcindeMi(x, y)) {
			throw new IllegalArgumentException("Harita disi koordinat");
		}

		return zeminler[y][x];
	}

	public void robotEkle(Robot robot) {

		if (!sinirIcindeMi(robot.getX(), robot.getY())) {

			throw new IllegalArgumentException("Robot harita disinda");
		}

		if (robotVarMi(robot.getX(), robot.getY())) {

			throw new IllegalArgumentException("Robot baslangic hucresi dolu");
		}

		robotlar.add(robot);
	}

	public List<Robot> getRobotlar() {

		return Collections.unmodifiableList(robotlar);
	}

	public boolean robotVarMi(int x, int y) {

		for (Robot robot : robotlar) {

			if (robot.getDurum() == RobotDurumu.Teslim_Eden) {
				continue;
			}

			if (robot.getX() == x && robot.getY() == y) {
				return true;
			}
		}

		return false;
	}
}
