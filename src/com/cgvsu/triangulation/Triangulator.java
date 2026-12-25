package com.cgvsu.triangulation;

import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import com.cgvsu.model.TriangulatedModel;

import java.util.ArrayList;

public class Triangulator {

    public static TriangulatedModel triangulate(Model model) {
        TriangulatedModel result = new TriangulatedModel(model);

        for (Polygon polygon : model.polygons) {
            result.polygons.addAll(triangulatePolygon(polygon));
        }

        return result;
    }

    public static ArrayList<Polygon> triangulatePolygon(Polygon polygon) {
        ArrayList<Polygon> triangles = new ArrayList<>();

        int count = polygon.getVertexIndices().size();

        if (count < 3) {
            throw new IllegalArgumentException(
                    "Polygon must have at least three vertices"
            );
        }

        validateIndices(polygon.getTextureVertexIndices(), count);
        validateIndices(polygon.getNormalIndices(), count);

        for (int i = 1; i < count - 1; i++) {
            Polygon triangle = new Polygon();

            triangle.setVertexIndices(
                    selectIndices(polygon.getVertexIndices(), i)
            );

            if (!polygon.getTextureVertexIndices().isEmpty()) {
                triangle.setTextureVertexIndices(
                        selectIndices(polygon.getTextureVertexIndices(), i)
                );
            }

            if (!polygon.getNormalIndices().isEmpty()) {
                triangle.setNormalIndices(
                        selectIndices(polygon.getNormalIndices(), i)
                );
            }

            triangles.add(triangle);
        }

        return triangles;
    }

    private static ArrayList<Integer> selectIndices(
            ArrayList<Integer> indices, int i
    ) {
        ArrayList<Integer> result = new ArrayList<>();

        result.add(indices.get(0));
        result.add(indices.get(i));
        result.add(indices.get(i + 1));

        return result;
    }

    private static void validateIndices(
            ArrayList<Integer> indices, int count
    ) {
        if (!indices.isEmpty() && indices.size() != count) {
            throw new IllegalArgumentException(
                    "Invalid number of polygon indices"
            );
        }
    }
}
