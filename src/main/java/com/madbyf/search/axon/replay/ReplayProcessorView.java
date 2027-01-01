package com.madbyf.search.axon.replay;

/** Status of one Axon event processor for replay control. */
public record ReplayProcessorView(
        String name, boolean replayable, boolean replaying, boolean caughtUp, boolean errorState, int segments) {}
