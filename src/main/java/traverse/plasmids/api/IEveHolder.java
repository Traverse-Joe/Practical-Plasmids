package traverse.plasmids.api;

public interface IEveHolder {

	long getStoredPower();

	long getCapacity();

	long givePower(long power, boolean simulated);

	long takePower(long power, boolean simulated);
}
