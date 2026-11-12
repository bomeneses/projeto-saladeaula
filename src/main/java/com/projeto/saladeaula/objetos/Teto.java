package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class Teto {

    public void desenhar(GL2 gl) {
        gl.glPushMatrix();

        // Cor de teto falso / gesso acinzentado claro
        gl.glColor3f(0.95f, 0.95f, 0.96f);

        // Plano do teto na altura Y = 3.0
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(0.0f, -1.0f, 0.0f); // Apontando para baixo
            gl.glVertex3f(-6.0f, 3.0f,   2.0f);
            gl.glVertex3f( 6.0f, 3.0f,   2.0f);
            gl.glVertex3f( 6.0f, 3.0f, -10.0f);
            gl.glVertex3f(-6.0f, 3.0f, -10.0f);
        gl.glEnd();

        // Placas / grelha do teto falso modular (semelhante à imagem de referência)
        gl.glColor3f(0.80f, 0.80f, 0.82f);
        gl.glLineWidth(1.0f);
        gl.glBegin(GL2.GL_LINES);
            for (float x = -6.0f; x <= 6.0f; x += 2.0f) {
                gl.glVertex3f(x, 2.99f, -10.0f);
                gl.glVertex3f(x, 2.99f,   2.0f);
            }
            for (float z = -10.0f; z <= 2.0f; z += 2.0f) {
                gl.glVertex3f(-6.0f, 2.99f, z);
                gl.glVertex3f( 6.0f, 2.99f, z);
            }
        gl.glEnd();

        // Luminárias retangulares embutidas no teto
        gl.glColor3f(1.0f, 1.0f, 0.90f); // Luz suave
        for (float z = -8.0f; z <= 0.0f; z += 4.0f) {
            // Luminária esquerda
            gl.glBegin(GL2.GL_QUADS);
                gl.glVertex3f(-3.0f, 2.98f, z - 0.8f);
                gl.glVertex3f(-1.0f, 2.98f, z - 0.8f);
                gl.glVertex3f(-1.0f, 2.98f, z + 0.8f);
                gl.glVertex3f(-3.0f, 2.98f, z + 0.8f);
            gl.glEnd();

            // Luminária direita
            gl.glBegin(GL2.GL_QUADS);
                gl.glVertex3f(1.0f, 2.98f, z - 0.8f);
                gl.glVertex3f(3.0f, 2.98f, z - 0.8f);
                gl.glVertex3f(3.0f, 2.98f, z + 0.8f);
                gl.glVertex3f(1.0f, 2.98f, z + 0.8f);
            gl.glEnd();
        }

        gl.glPopMatrix();
    }
}
