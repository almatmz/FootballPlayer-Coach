class StrikerTeamFactory implements TeamFactory {
    @Override
    public Player createPlayer() {
        return new Striker();
    }

    @Override
    public Coach createCoach() {
        return new StrikerCoach();
    }
}