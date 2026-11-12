package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class Porta {

    public void desenhar(GL2 gl) {
        gl.glPushMatrix();

        // Posicionada na parede direita (X = 6.0f), mais próxima da frente da sala (Z entre -8.2f e -6.7f)
        // Mais alta (Y de -2.0f até 1.8f) e menos larga
        float xBatente = 5.98f;
        float xFolha = 5.97f;
        float xVisor = 5.96f;
        float xMacaneta = 5.94f;

        float z1 = -8.2f, z2 = -6.7f; // Largura menor (1.5 unidades)
        float y1 = -2.0f, y2 = 1.8f;   // Altura maior

        // 1. Batente da porta (moldura marrom escura)
        gl.glColor3f(0.35f, 0.22f, 0.12f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(-1.0f, 0.0f, 0.0f);
            gl.glVertex3f(xBatente, y1, z1 - 0.08f);
            gl.glVertex3f(xBatente, y1, z2 + 0.08f);
            gl.glVertex3f(xBatente, y2 + 0.08f, z2 + 0.08f);
            gl.glVertex3f(xBatente, y2 + 0.08f, z1 - 0.08f);
        gl.glEnd();

        // 2. Folha da Porta (Madeira tom intermediário)
        gl.glColor3f(0.55f, 0.35f, 0.20f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(-1.0f, 0.0f, 0.0f);
            gl.glVertex3f(xFolha, y1, z1);
            gl.glVertex3f(xFolha, y1, z2);
            gl.glVertex3f(xFolha, y2, z2);
            gl.glVertex3f(xFolha, y2, z1);
        gl.glEnd();

        // 3. Janelinha de vidro da porta (visor retangular proporcional)
        gl.glColor3f(0.70f, 0.85f, 0.95f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(-1.0f, 0.0f, 0.0f);
            gl.glVertex3f(xVisor, 0.7f, z1 + 0.4f);
            gl.glVertex3f(xVisor, 0.7f, z2 - 0.4f);
            gl.glVertex3f(xVisor, 1.4f, z2 - 0.4f);
            gl.glVertex3f(xVisor, 1.4f, z1 + 0.4f);
        gl.glEnd();

        // 4. Maçaneta metálica
        gl.glColor3f(0.80f, 0.82f, 0.85f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(-1.0f, 0.0f, 0.0f);
            gl.glVertex3f(xMacaneta, -0.2f, z2 - 0.25f);
            gl.glVertex3f(xMacaneta, -0.2f, z2 - 0.10f);
            gl.glVertex3f(xMacaneta, -0.1f, z2 - 0.10f);
            gl.glVertex3f(xMacaneta, -0.1f, z2 - 0.25f);
        gl.glEnd();

        gl.glPopMatrix();
    }
}
