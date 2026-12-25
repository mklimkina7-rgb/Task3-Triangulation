package com.cgvsu.model;
import java.util.ArrayList;

public class TriangulatedModel extends Model {

    public TriangulatedModel(Model model) {
        vertices = new ArrayList<>(model.vertices);
        textureVertices = new ArrayList<>(model.textureVertices);
        normals = new ArrayList<>(model.normals);
        polygons = new ArrayList<>();
    }
}
