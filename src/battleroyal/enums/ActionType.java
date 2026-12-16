package battleroyal.enums;

public enum ActionType {
    SKIP(0), 
    NORMALATK(1), 
    SKILL(1), 
    ULT(2); 

    private final int stmCost;

    ActionType(int stmCost) {
        this.stmCost = stmCost;
    }

    public int getStmCost() {
        return stmCost;
    }
}
