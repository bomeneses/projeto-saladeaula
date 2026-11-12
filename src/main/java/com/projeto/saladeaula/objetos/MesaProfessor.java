package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class MesaProfessor {

    public void desenhar(GL2 gl) {
        gl.glPushMatrix();

        // Posicionada no canto esquerdo frontal da sala (à esquerda do quadro branco)
        float x1 = -5.4f, x2 = -3.0f;
        float z1 = -8.5f, z2 = -7.1f;
        float yTampo = -1.1f; // Altura do tampo da mesa (alinhada proporcionalmente)

        // Tampo de Madeira Clara
        gl.glColor3f(0.75f, 0.55f, 0.35f);
        gl.glBegin(GL2.GL_QUADS);
            // Superfície superior
            gl.glVertex3f(x1, yTampo, z1);
            gl.glVertex3f(x2, yTampo, z1);
            gl.glVertex3f(x2, yTampo, z2);
            gl.glVertex3f(x1, yTampo, z2);

            // Borda frontal
            gl.glVertex3f(x1, yTampo - 0.08f, z2);
            gl.glVertex3f(x2, yTampo - 0.08f, z2);
            gl.glVertex3f(x2, yTampo, z2);
            gl.glVertex3f(x1, yTampo, z2);
        gl.glEnd();

        // Painel Frontal Modéstia (Madeira escurecida)
        gl.glColor3f(0.50f, 0.35f, 0.20f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(x1 + 0.1f, -1.95f, z2 - 0.05f);
            gl.glVertex3f(x2 - 0.1f, -1.95f, z2 - 0.05f);
            gl.glVertex3f(x2 - 0.1f, yTampo - 0.08f, z2 - 0.05f);
            gl.glVertex3f(x1 + 0.1f, yTampo - 0.08f, z2 - 0.05f);
        gl.glEnd();

        // Pés metálicos
        gl.glColor3f(0.2f, 0.2f, 0.25f);
        gl.glLineWidth(3.0f);
        gl.glBegin(GL2.GL_LINES);
            gl.glVertex3f(x1 + 0.1f, -2.0f, z1 + 0.1f);
            gl.glVertex3f(x1 + 0.1f, yTampo, z1 + 0.1f);

            gl.glVertex3f(x2 - 0.1f, -2.0f, z1 + 0.1f);
            gl.glVertex3f(x2 - 0.1f, yTampo, z1 + 0.1f);

            gl.glVertex3f(x1 + 0.1f, -2.0f, z2 - 0.1f);
            gl.glVertex3f(x1 + 0.1f, yTampo, z2 - 0.1f);

            gl.glVertex3f(x2 - 0.1f, -2.0f, z2 - 0.1f);
            gl.glVertex3f(x2 - 0.1f, yTampo, z2 - 0.1f);
        gl.glEnd();

        gl.glPopMatrix();
    }
}
