package org.example.steps;

import io.cucumber.java.ru.Когда;
import org.springframework.beans.factory.annotation.Autowired;
import ru.ibsqa.chameleon.steps.AbstractSteps;


public class CustomDebugStorySteps extends AbstractSteps {

    @Autowired
    private CustomDebugSteps customDebugSteps; // здесь подключаем бин с тестовыми шагами

    @Когда("^debug \"([^\"]*)\"")
    public void stepDebug(String param) {
        flow(() ->
                customDebugSteps.stepDebug(param)
        );
    }
}
