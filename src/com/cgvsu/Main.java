package com.cgvsu;

import com.cgvsu.model.Model;
import com.cgvsu.model.TriangulatedModel;
import com.cgvsu.objreader.ObjReader;
import com.cgvsu.triangulation.Triangulator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws IOException {

        Path fileName = Path.of(
                "head_before.obj"
        );
        String fileContent = Files.readString(fileName);

        System.out.println("Loading model ...");
        Model model = ObjReader.read(fileContent);

        System.out.println("\nOriginal model:");
        printModelInfo(model);

        TriangulatedModel triangulatedModel =
                Triangulator.triangulate(model);

        System.out.println("\nTriangulated model:");
        printModelInfo(triangulatedModel);

        boolean allTriangles = triangulatedModel.polygons
                .stream()
                .allMatch(polygon ->
                        polygon.getVertexIndices().size() == 3);

        System.out.println("\nAll polygons are triangles: "
                + allTriangles);
    }

    private static void printModelInfo(Model model) {
        System.out.println("Vertices: " + model.vertices.size());
        System.out.println("Texture vertices: "
                + model.textureVertices.size());
        System.out.println("Normals: " + model.normals.size());
        System.out.println("Polygons: " + model.polygons.size());
    }
}
