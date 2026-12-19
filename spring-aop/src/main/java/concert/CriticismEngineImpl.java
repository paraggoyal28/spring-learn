package concert;

import java.util.concurrent.ThreadLocalRandom;

public class CriticismEngineImpl implements CriticismEngine {
	private String[] criticismPool;


	public CriticismEngineImpl() {}

	@Override
	public String getCriticism() {
		if (criticismPool == null || criticismPool.length == 0) {
			return "No criticism available.";
		}
		int index = ThreadLocalRandom.current().nextInt(criticismPool.length);
		return criticismPool[index];
	}


	public void setCriticismPool(String[] criticismPool) {
		this.criticismPool = criticismPool;
	}
}


