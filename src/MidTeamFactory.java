class MidTeamFactory implements TeamFactory {
    @Override
    public Player createPlayer() {
        return new Midfielder();
    }

    @Override
    public Coach createCoach() {
        return new MidfielderCoach();
    }
}