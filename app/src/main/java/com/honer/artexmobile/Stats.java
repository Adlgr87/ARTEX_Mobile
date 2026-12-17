package com.honer.artexmobile;


public final /* data */ class Stats {
    private final int assetsTested;
    private final int assetsTotal;
    private final int done;
    private final int findingsOpen;
    private final int findingsTotal;
    private final int intents;
    private final int intentsDone;
    private final int running;
    private final int tasks;
    private final int tokens;
    private final int waiting;

    public final Stats copy(int tasks, int running, int waiting, int done, int intents, int intentsDone, int findingsOpen, int findingsTotal, int assetsTotal, int assetsTested, int tokens) {
        return new Stats(tasks, running, waiting, done, intents, intentsDone, findingsOpen, findingsTotal, assetsTotal, assetsTested, tokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Stats)) {
            return false;
        }
        Stats stats = (Stats) other;
        return this.tasks == stats.tasks && this.running == stats.running && this.waiting == stats.waiting && this.done == stats.done && this.intents == stats.intents && this.intentsDone == stats.intentsDone && this.findingsOpen == stats.findingsOpen && this.findingsTotal == stats.findingsTotal && this.assetsTotal == stats.assetsTotal && this.assetsTested == stats.assetsTested && this.tokens == stats.tokens;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.tasks) * 31) + Integer.hashCode(this.running)) * 31) + Integer.hashCode(this.waiting)) * 31) + Integer.hashCode(this.done)) * 31) + Integer.hashCode(this.intents)) * 31) + Integer.hashCode(this.intentsDone)) * 31) + Integer.hashCode(this.findingsOpen)) * 31) + Integer.hashCode(this.findingsTotal)) * 31) + Integer.hashCode(this.assetsTotal)) * 31) + Integer.hashCode(this.assetsTested)) * 31) + Integer.hashCode(this.tokens);
    }

    public String toString() {
        return "Stats(tasks=" + this.tasks + ", running=" + this.running + ", waiting=" + this.waiting + ", done=" + this.done + ", intents=" + this.intents + ", intentsDone=" + this.intentsDone + ", findingsOpen=" + this.findingsOpen + ", findingsTotal=" + this.findingsTotal + ", assetsTotal=" + this.assetsTotal + ", assetsTested=" + this.assetsTested + ", tokens=" + this.tokens + ")";
    }

    public Stats(int tasks, int running, int waiting, int done, int intents, int intentsDone, int findingsOpen, int findingsTotal, int assetsTotal, int assetsTested, int tokens) {
        this.tasks = tasks;
        this.running = running;
        this.waiting = waiting;
        this.done = done;
        this.intents = intents;
        this.intentsDone = intentsDone;
        this.findingsOpen = findingsOpen;
        this.findingsTotal = findingsTotal;
        this.assetsTotal = assetsTotal;
        this.assetsTested = assetsTested;
        this.tokens = tokens;
    }

    public final int getDone() {
        return this.done;
    }

    public final int getRunning() {
        return this.running;
    }

    public final int getTasks() {
        return this.tasks;
    }

    public final int getWaiting() {
        return this.waiting;
    }

    public final int getIntents() {
        return this.intents;
    }

    public final int getIntentsDone() {
        return this.intentsDone;
    }

    public final int getFindingsOpen() {
        return this.findingsOpen;
    }

    public final int getFindingsTotal() {
        return this.findingsTotal;
    }

    public final int getAssetsTested() {
        return this.assetsTested;
    }

    public final int getAssetsTotal() {
        return this.assetsTotal;
    }

    public final int getTokens() {
        return this.tokens;
    }
}
