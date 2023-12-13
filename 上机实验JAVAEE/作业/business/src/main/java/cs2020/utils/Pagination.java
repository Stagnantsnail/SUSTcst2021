package cs2020.utils;

import cs.entity.Department;

import java.util.List;

public class Pagination {
    private int total;
    private List<Department> rows;

    public Pagination(int total, List<Department> rows) {
        this.total = total;
        this.rows = rows;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"total\":" + total + ",");
        sb.append("\"rows\":[");
        for (int i = 0; i < rows.size(); i++) {
            sb.append(rows.get(i));
            if (i != rows.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("]}");
        return sb.toString();
    }
}
