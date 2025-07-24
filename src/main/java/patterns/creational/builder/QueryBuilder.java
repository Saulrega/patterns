package patterns.creational.builder;


import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//! Tarea: crear un QueryBuilder para construir consultas SQL
/**
 * Debe de tener los siguientes métodos:
 * - constructor(table: string)
 * - select(fields: string[]): QueryBuilder -- si no se pasa ningún campo, se seleccionan todos con el (*)
 * - where(condition: string): QueryBuilder - opcional
 * - orderBy(field: string, order: string): QueryBuilder - opcional
 * - limit(limit: number): QueryBuilder - opcional
 * - execute(): string - retorna la consulta SQL
 *
 */

//! Solución
public class QueryBuilder {
    private String table = "";
    private String[] fields = {};
    private String[] conditions = {};
    private String[] orderFields = {};
    private int limitCount = 0;

    public QueryBuilder(String table) {
        this.table = table;
    }

    public QueryBuilder select(String... fields) {
        this.fields = fields;
        return this;
    }

    public QueryBuilder where(String condition) {
        this.conditions = Arrays.copyOf(this.conditions, this.conditions.length + 1);
        this.conditions[this.conditions.length - 1] = condition;
        return this;
    }

    public QueryBuilder orderBy(String field, Directions direction) {
        this.orderFields = Arrays.copyOf(this.orderFields, this.orderFields.length + 2);
        this.orderFields[this.orderFields.length - 2] = field;
        this.orderFields[this.orderFields.length - 1] = direction.toString();
        return this;
    }

    public QueryBuilder limit(int count) {
        this.limitCount = count;
        return this;
    }

    public String execute() {
        String query = "Select ";
        query += fields.length != 0 ? Arrays.stream(fields).collect(Collectors.joining(", ")) : "*";
        query+= " from " + table + " ";
        query+= conditions.length != 0 ? Arrays.stream(conditions).collect(Collectors.joining( " AND ")) : "";
        query+= orderFields.length != 0 ?
                " order by " + IntStream.range(0, orderFields.length)
                                .mapToObj(i -> {
                                    String field = orderFields[i];
                                    if ((i >= 1) && (i % 2 == 0)) {
                                        return ", " + field;
                                    }
                                    return field;
                                })
                                .collect(Collectors.joining(" "))
                : "";
        query+= limitCount != 0 ? " limit " + limitCount : "";
        return query + ";";

    }
    public enum Directions {
        ASC,
        DESC
    }
}
