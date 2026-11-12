package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class ArCondicionado {

    public void desenhar(GL2 gl) {
        gl.glPushMatrix();

        // Posicionado no centro superior da parede esquerda (X = -6.0f, Z centrado em -4.0f)
        float xBack = -5.98f, xFront = -5.55f;
        float y1 = 1.7f, y2 = 2.3f;
        float z1 = -5.2f, z2 = -2.8f;

        // 1. Corpo Branco do Split (Caixa)
        gl.glColor3f(0.95f, 0.95f, 0.97f);
        gl.glBegin(GL2.GL_QUADS);
            // Frente (voltada para o interior da sala, aponta para +X)
            gl.glNormal3f(1.0f, 0.0f, 0.0f);
            gl.glVertex3f(xFront, y1, z1);
            gl.glVertex3f(xFront, y1, z2);
            gl.glVertex3f(xFront, y2, z2);
            gl.glVertex3f(xFront, y2, z1);

            // Base inferior
            gl.glNormal3f(0.0f, -1.0f, 0.0f);
            gl.glVertex3f(xBack, y1, z1);
            gl.glVertex3f(xFront, y1, z1);
            gl.glVertex3f(xFront, y1, z2);
            gl.glVertex3f(xBack, y1, z2);

            // Topo
            gl.glNormal3f(0.0f, 1.0f, 0.0f);
            gl.glVertex3f(xBack, y2, z1);
            gl.glVertex3f(xFront, y2, z1);
            gl.glVertex3f(xFront, y2, z2);
            gl.glVertex3f(xBack, y2, z2);

            // Lado Esquerdo (Fundo Z1)
            gl.glNormal3f(0.0f, 0.0f, -1.0f);
            gl.glVertex3f(xBack, y1, z1);
            gl.glVertex3f(xFront, y1, z1);
            gl.glVertex3f(xFront, y2, z1);
            gl.glVertex3f(xBack, y2, z1);

            // Lado Direito (Frente Z2)
            gl.glNormal3f(0.0f, 0.0f, 1.0f);
            gl.glVertex3f(xBack, y1, z2);
            gl.glVertex3f(xFront, y1, z2);
            gl.glVertex3f(xFront, y2, z2);
            gl.glVertex3f(xBack, y2, z2);
        gl.glEnd();

        // 2. Grelha/Aleta de saída de ar na base frontal
        gl.glColor3f(0.70f, 0.72f, 0.75f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(1.0f, 0.0f, 0.0f);
            gl.glVertex3f(xFront + 0.01f, y1 + 0.05f, z1 + 0.2f);
            gl.glVertex3f(xFront + 0.01f, y1 + 0.05f, z2 - 0.2f);
            gl.glVertex3f(xFront + 0.01f, y1 + 0.15f, z2 - 0.2f);
            gl.glVertex3f(xFront + 0.01f, y1 + 0.15f, z1 + 0.2f);
        gl.glEnd();

        // 3. Display digital (ponto de luz verde)
        gl.glColor3f(0.2f, 0.8f, 0.4f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(1.0f, 0.0f, 0.0f);
            gl.glVertex3f(xFront + 0.01f, y1 + 0.25f, z2 - 0.5f);
            gl.glVertex3f(xFront + 0.01f, y1 + 0.25f, z2 - 0.3f);
            gl.glVertex3f(xFront + 0.01f, y1 + 0.35f, z2 - 0.3f);
            gl.glVertex3f(xFront + 0.01f, y1 + 0.35f, z2 - 0.5f);
        gl.glEnd();

        gl.glPopMatrix();
    }
}
