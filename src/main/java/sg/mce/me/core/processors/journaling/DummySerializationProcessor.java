package sg.mce.me.core.processors.journaling;

import net.openhft.chronicle.bytes.BytesIn;
import net.openhft.chronicle.bytes.WriteBytesMarshallable;
import sg.mce.me.core.common.cmd.OrderCommand;
import sg.mce.me.core.common.config.InitialStateConfiguration;
import sg.mce.me.core.facade.ExchangeApi;

import java.util.NavigableMap;
import java.util.function.Function;

public class DummySerializationProcessor implements ISerializationProcessor {

    public static final DummySerializationProcessor INSTANCE = new DummySerializationProcessor();

    @Override
    public boolean storeData(long snapshotId, long seq, long timestampNs, SerializedModuleType type, int instanceId, WriteBytesMarshallable obj) {
        throw new UnsupportedOperationException();
    }

    @Override
    public <T> T loadData(long snapshotId, SerializedModuleType type, int instanceId, Function<BytesIn, T> initFunc) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void writeToJournal(OrderCommand cmd, long dSeq, boolean eob) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void enableJournaling(long afterSeq, ExchangeApi api) {
        throw new UnsupportedOperationException();
    }

    @Override
    public NavigableMap<Long, SnapshotDescriptor> findAllSnapshotPoints() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void replayJournalStep(long snapshotId, long seqFrom, long seqTo, ExchangeApi exchangeApi) {
        throw new UnsupportedOperationException();
    }

    @Override
    public long replayJournalFull(InitialStateConfiguration initialStateConfiguration, ExchangeApi exchangeApi) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void replayJournalFullAndThenEnableJouraling(InitialStateConfiguration initialStateConfiguration, ExchangeApi exchangeApi) {
        // do nothing
    }

    @Override
    public boolean checkSnapshotExists(long snapshotId, SerializedModuleType type, int instanceId) {
        return false;
    }
}
