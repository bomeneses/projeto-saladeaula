package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class CadeiraProfessor {

    public void desenhar(GL2 gl) {
        gl.glPushMatrix();

        // Posicionada atrás da mesa do professor no canto esquerdo (X = -4.2, Z = -9.0)
        float xCenter = -4.2f;
        float zCenter = -9.0f;

        // 1. Assento (Estofado Escuro)
        gl.glColor3f(0.20f, 0.22f, 0.25f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(xCenter - 0.4f, -1.35f, zCenter - 0.4f);
            gl.glVertex3f(xCenter + 0.4f, -1.35f, zCenter - 0.4f);
            gl.glVertex3f(xCenter + 0.4f, -1.35f, zCenter + 0.4f);
            gl.glVertex3f(xCenter - 0.4f, -1.35f, zCenter + 0.4f);
        gl.glEnd();

        // 2. Encosto da Cadeira
        gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(xCenter - 0.4f, -1.25f, zCenter - 0.38f);
            gl.glVertex3f(xCenter + 0.4f, -1.25f, zCenter - 0.38f);
            gl.glVertex3f(xCenter + 0.4f, -0.45f, zCenter - 0.38f);
            gl.glVertex3f(xCenter - 0.4f, -0.45f, zCenter - 0.38f);
        gl.glEnd();

        // 3. Base Central e Rodízios (Pés de metal)
        gl.glColor3f(0.15f, 0.15f, 0.18f);
        gl.glLineWidth(3.0f);
        gl.glBegin(GL2.GL_LINES);
            gl.glVertex3f(xCenter, -2.0f, zCenter);
            gl.glVertex3f(xCenter, -1.35f, zCenter);

            gl.glVertex3f(xCenter - 0.4f, -1.95f, zCenter - 0.4f);
            gl.glVertex3f(xCenter + 0.4f, -1.95f, zCenter + 0.4f);

            gl.glVertex3f(xCenter + 0.4f, -1.95f, zCenter - 0.4f);
            gl.glVertex3f(xCenter - 0.4f, -1.95f, zCenter + 0.4f);
        gl.glEnd();

        gl.glPopMatrix();
    }
}
