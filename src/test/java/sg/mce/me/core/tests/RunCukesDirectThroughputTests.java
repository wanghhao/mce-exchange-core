package sg.mce.me.core.tests;

import io.cucumber.plugin.EventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.TestRunFinished;
import io.cucumber.plugin.event.TestRunStarted;
import lombok.extern.slf4j.Slf4j;
import org.junit.platform.suite.api.*;
import sg.mce.me.core.common.config.PerformanceConfiguration;
import sg.mce.me.core.tests.steps.OrderStepdefs;

import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResources({
                @SelectClasspathResource("sg/mce/me/core/tests/features/basic.feature"),
                @SelectClasspathResource("sg/mce/me/core/tests/features/risk.feature")
})
@ConfigurationParameters({
                @ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber/cucumber.html, sg.mce.me.core.tests.RunCukesDirectThroughputTests$CukeNaiveLifeCycleHandler"),
})
@Slf4j
public class RunCukesDirectThroughputTests {

        public static class CukeNaiveLifeCycleHandler implements EventListener {

                @Override
                public void setEventPublisher(EventPublisher eventPublisher) {
                        eventPublisher.registerHandlerFor(TestRunStarted.class,
                                        event -> OrderStepdefs.testPerformanceConfiguration = PerformanceConfiguration
                                                        .throughputPerformanceBuilder()
                                                        .build());
                        eventPublisher.registerHandlerFor(TestRunFinished.class,
                                        event -> OrderStepdefs.testPerformanceConfiguration = null);
                }
        }
}
