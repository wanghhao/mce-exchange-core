# mce-exchange-core

## How to run tests

### Run all tests

```bash
mvn clean test
```

### Run a specific test class

Use the `-Dtest` option to specify the test class to run.

For example, to run `RunCukesDirectLatencyTests`:

```bash
mvn clean test -Dtest=RunCukesDirectLatencyTests
```

To run `RunCukesDirectThroughputTests`:

```bash
mvn clean test -Dtest=RunCukesDirectThroughputTests
```

To run `SimpleEventsProcessorTest`:

```bash
mvn clean test -Dtest=SimpleEventsProcessorTest
