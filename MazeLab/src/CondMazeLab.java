public class CondMazeLab extends Maze {
    public static void main(String[] args) {

        CondMazeLab myMaze = new CondMazeLab();

    }

    public void step() {
        if (!puss.isFacingWall()) {
            puss.forward();
        } else if (puss.isFacingWall()) {
            puss.right();
            if (puss.isFacingWall()) {
                puss.left();
            }
        }
        if (puss.isFacingGully()) {
            puss.takeOffBoots();
            puss.jump();
        }
        if (puss.isFacingMud() && !puss.isInBoots()) {
            puss.putOnBoots();
        }
        if (puss.isFacingDog() && !puss.isTipToeing()) {
            puss.takeOffBoots();
            puss.startTipToe();
        }
        if (puss.isTipToeing() && !puss.isFacingDog()) {
            puss.stopTipToe();
        }
    }

    public CondMazeLab() {
        super(true);
    }
}