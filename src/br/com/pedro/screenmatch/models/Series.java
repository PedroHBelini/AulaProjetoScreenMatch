package br.com.pedro.screenmatch.models;

public class Series extends Title {
    private int seasons;
    private boolean active;
    private int episodesBySeason;
    private int minutesByEpisode;

    //Setter and Getters
    public int getSeasons() {
        return seasons;
    }

    public void setSeasons(int seasons) {
        this.seasons = seasons;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getEpisodesBySeason() {
        return episodesBySeason;
    }

    public void setEpisodesBySeason(int episodesBySeason) {
        this.episodesBySeason = episodesBySeason;
    }

    public int getMinutesByEpisode() {
        return minutesByEpisode;
    }

    public void setMinutesByEpisode(int minutesByEpisode) {
        this.minutesByEpisode = minutesByEpisode;
    }

    @Override
    public int getLenghtInMinutes() {
        return seasons * episodesBySeason * minutesByEpisode;
    }
}
