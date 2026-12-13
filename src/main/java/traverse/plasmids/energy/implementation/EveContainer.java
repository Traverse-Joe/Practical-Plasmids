package traverse.plasmids.energy.implementation;

import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.ValueIOSerializable;
import traverse.plasmids.api.IEveHolder;

public class EveContainer implements IEveHolder, ValueIOSerializable {

	private long stored;

	private long capacity;

	private long inputRate;

	private long outputRate;

	public EveContainer() {
		this(5000, 50, 50);
	}

	private EveContainer(long capacity, long input, long output) {
		this.capacity = capacity;
		this.inputRate = input;
		this.outputRate = output;
	}

	public static EveContainer create(long capacity, long input, long output) {
		return new EveContainer(capacity, input, output);
	}

	@Override
	public long getStoredPower() {

		return this.stored;
	}

	@Override
	public long givePower(long eve, boolean simulated) {

		final long acceptedEve = Math.min(this.getCapacity() - this.stored, Math.min(this.getInputRate(), eve));

		if (!simulated) this.stored += acceptedEve;

		return acceptedEve;
	}

	@Override
	public long takePower(long eve, boolean simulated) {

		final long removedPower = Math.min(this.stored, Math.min(this.getOutputRate(), eve));

		if (!simulated) this.stored -= removedPower;

		return removedPower;
	}

	@Override
	public long getCapacity() {

		return this.capacity;
	}

	@Override
	public void serialize(ValueOutput output) {

		output.putLong("EvePower", this.stored);
		output.putLong("EveInput", this.inputRate);
		output.putLong("EveOutput", this.outputRate);
	}

	@Override
	public void deserialize(ValueInput input) {

		this.stored = input.getLongOr("EvePower", 0L);

		this.inputRate = input.getLongOr("EveInput", this.inputRate);

		this.outputRate = input.getLongOr("EveOutput", this.outputRate);

		if (this.stored > this.getCapacity()) this.stored = this.getCapacity();
	}

	public EveContainer setCapacity(long capacity) {

		this.capacity = capacity;

		if (this.stored > capacity) this.stored = capacity;

		return this;
	}

	public long getInputRate() {

		return this.inputRate;
	}

	public EveContainer setInputRate(long rate) {

		this.inputRate = rate;
		return this;
	}

	public long getOutputRate() {

		return this.outputRate;
	}

	public EveContainer setOutputRate(long rate) {
		this.outputRate = rate;
		return this;
	}

	public EveContainer setTransferRate(long rate) {

		this.setInputRate(rate);
		this.setOutputRate(rate);
		return this;
	}
}
