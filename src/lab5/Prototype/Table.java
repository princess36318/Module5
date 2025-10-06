package lab5.Prototype;

public class Table implements IPrototype<Table> {
    private String name;
    private int rows;
    private int columns;

    public Table(String name, int rows, int columns) {
        this.name = name;
        this.rows = rows;
        this.columns = columns;
    }

    public String getName() { return name; }
    public int getRows() { return rows; }
    public int getColumns() { return columns; }

    @Override
    public Table clone() {
        return new Table(this.name, this.rows, this.columns);
    }

    @Override
    public String toString() {
        return "Таблица: " + name + " (" + rows + "x" + columns + ")";
    }
}
