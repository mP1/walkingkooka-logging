/*
 * Copyright 2026 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.logging;

import walkingkooka.text.HasText;

public enum LoggingLevel implements HasLoggingLevel,
    HasText {

    DEBUG(1),

    INFO(2),

    WARN(3),

    ERROR(4),

    NONE(5);

    LoggingLevel(final int value) {
        this.value = value;
    }

    /**
     * Returns true if the given {@link LoggingLevel} is enabled.
     */
    public boolean isEnabled(final LoggingLevel level) {
        return this.value <= level.value;
    }

    private final int value;

    // HasLoggingLevel..................................................................................................

    @Override
    public LoggingLevel loggingLevel() {
        return this;
    }

    // HasText..........................................................................................................

    @Override
    public String text() {
        return this.name();
    }
}
