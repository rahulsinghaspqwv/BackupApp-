public class Cell {
    private final int row, col;
    private CellType CellType;
    // private Cell(){
    //     // empty constructor
    // }
    public Cell(int row, int col){
        this.row=row;
        this.col=col;
    }
    //CellType
    public CellType getCellType(){return CellType;}
    public void setCellType(CellType cellType){this.CellType=cellType;}
    //Row
    public int getRow(){return row;}
    //Col
    public int getCol(){return col;}

}
