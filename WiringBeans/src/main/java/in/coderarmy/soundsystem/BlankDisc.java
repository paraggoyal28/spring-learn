package in.coderarmy.soundsystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BlankDisc implements CompactDisc {
	private String title;
	private String artist;
	//private List<String> tracks;
	private String age;
	private double area;
	private List<String> electronics;
    private List<String> pElectronics;
	private String firstPElectronics;
	private String lastPElectronics;
	private List<String> upperElectronics;

	@Autowired
	public BlankDisc(String title,
					 String artist,
					 String age,
					 List<String> electronics,
					 List<String> pElectronics,
					 String firstPElectronics,
					 String lastPElectronics,
					 List<String> upperElectronics,
					 double area) {
		this.title = title;
		this.artist = artist;
		this.age = age;
		this.electronics = electronics;
		this.area = area;
		this.pElectronics = pElectronics;
		this.firstPElectronics = firstPElectronics;
		this.lastPElectronics = lastPElectronics;
		this.upperElectronics = upperElectronics;
	}


	public void setTitle(String title) {
		this.title = title;
	}

	public void setArtist(String artist) {
		this.artist = artist;
	}


	public void play() {
		System.out.println("Playing: " + title + " by " + artist);
		System.out.println(age);
		System.out.println("All electronics");
		electronics.forEach(electronic -> System.out.print(electronic + " "));
		System.out.println();
		System.out.println("Electronics starting with P");
		pElectronics.forEach(electronic -> System.out.print(electronic + " "));
		System.out.println();
		System.out.println("First Electronic starting with P");
		System.out.println(firstPElectronics);
		System.out.println("Last Electronic starting with P");
		System.out.println(lastPElectronics);
		System.out.println("Electronics upper cased");
		upperElectronics.forEach(electronic -> System.out.print(electronic + " "));
		System.out.println();
		System.out.println("Area: " + area);
	}
}
