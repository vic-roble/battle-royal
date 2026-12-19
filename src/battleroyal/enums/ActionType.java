package battleroyal.enums;

public enum ActionType {
    SKIP(0), 
    NORMALATK(1), 
    SKILL(2), 
    ULT(5); 

    private final int stmCost;

    ActionType(int stmCost) {
        this.stmCost = stmCost;
    }

    public int getStmCost() {
        return stmCost;
    }
}
