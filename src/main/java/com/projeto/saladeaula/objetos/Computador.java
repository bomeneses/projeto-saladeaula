package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class Computador {

    public void desenhar(GL2 gl) {
        gl.glPushMatrix();

        // 1. Gabinete / Torre do PC (Lado esquerdo da mesa do professor)
        float pcX1 = -5.25f, pcX2 = -4.95f;
        float pcY1 = -1.09f, pcY2 = -0.59f;
        float pcZ1 = -8.30f, pcZ2 = -7.40f;

        gl.glColor3f(0.15f, 0.15f, 0.18f); // Preto metálico
        gl.glBegin(GL2.GL_QUADS);
            // Traseira do PC (virada para os alunos / +Z)
            gl.glVertex3f(pcX1, pcY1, pcZ2); gl.glVertex3f(pcX2, pcY1, pcZ2);
            gl.glVertex3f(pcX2, pcY2, pcZ2); gl.glVertex3f(pcX1, pcY2, pcZ2);
            // Frente do PC (virada para o professor / -Z)
            gl.glVertex3f(pcX1, pcY1, pcZ1); gl.glVertex3f(pcX2, pcY1, pcZ1);
            gl.glVertex3f(pcX2, pcY2, pcZ1); gl.glVertex3f(pcX1, pcY2, pcZ1);
            // Topo
            gl.glVertex3f(pcX1, pcY2, pcZ1); gl.glVertex3f(pcX2, pcY2, pcZ1);
            gl.glVertex3f(pcX2, pcY2, pcZ2); gl.glVertex3f(pcX1, pcY2, pcZ2);
            // Laterais
            gl.glVertex3f(pcX1, pcY1, pcZ1); gl.glVertex3f(pcX1, pcY1, pcZ2);
            gl.glVertex3f(pcX1, pcY2, pcZ2); gl.glVertex3f(pcX1, pcY2, pcZ1);

            gl.glVertex3f(pcX2, pcY1, pcZ1); gl.glVertex3f(pcX2, pcY1, pcZ2);
            gl.glVertex3f(pcX2, pcY2, pcZ2); gl.glVertex3f(pcX2, pcY2, pcZ1);
        gl.glEnd();

        // Botão Power do PC (Frente do gabinete virado para o professor)
        gl.glColor3f(0.2f, 0.6f, 1.0f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(-5.13f, -0.66f, pcZ1 - 0.01f);
            gl.glVertex3f(-5.07f, -0.66f, pcZ1 - 0.01f);
            gl.glVertex3f(-5.07f, -0.61f, pcZ1 - 0.01f);
            gl.glVertex3f(-5.13f, -0.61f, pcZ1 - 0.01f);
        gl.glEnd();

        // 2. Monitor Widescreen (Centro da mesa do professor)
        // Suporte e base do monitor na mesa
        gl.glColor3f(0.25f, 0.25f, 0.28f);
        gl.glBegin(GL2.GL_QUADS);
            // Base na mesa
            gl.glVertex3f(-4.35f, -1.09f, -7.70f);
            gl.glVertex3f(-4.05f, -1.09f, -7.70f);
            gl.glVertex3f(-4.05f, -1.09f, -7.45f);
            gl.glVertex3f(-4.35f, -1.09f, -7.45f);

            // Haste vertical do monitor
            gl.glVertex3f(-4.25f, -1.09f, -7.60f);
            gl.glVertex3f(-4.15f, -1.09f, -7.60f);
            gl.glVertex3f(-4.15f, -0.80f, -7.60f);
            gl.glVertex3f(-4.25f, -0.80f, -7.60f);
        gl.glEnd();

        // Moldura da Tela do Monitor
        float mX1 = -4.70f, mX2 = -3.70f;
        float mY1 = -0.80f, mY2 = -0.25f;
        float mZ  = -7.60f;

        gl.glColor3f(0.12f, 0.12f, 0.14f);
        gl.glBegin(GL2.GL_QUADS);
            // Costas do monitor (viradas para a sala de aula / +Z)
            gl.glVertex3f(mX1, mY1, mZ + 0.04f);
            gl.glVertex3f(mX2, mY1, mZ + 0.04f);
            gl.glVertex3f(mX2, mY2, mZ + 0.04f);
            gl.glVertex3f(mX1, mY2, mZ + 0.04f);

            // Frente / Moldura (virada para o professor / -Z)
            gl.glVertex3f(mX1, mY1, mZ);
            gl.glVertex3f(mX2, mY1, mZ);
            gl.glVertex3f(mX2, mY2, mZ);
            gl.glVertex3f(mX1, mY2, mZ);
        gl.glEnd();

        // Display/Tela acesa virada de frente para o professor (-Z)
        gl.glColor3f(0.18f, 0.45f, 0.70f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(mX1 + 0.04f, mY1 + 0.04f, mZ - 0.01f);
            gl.glVertex3f(mX2 - 0.04f, mY1 + 0.04f, mZ - 0.01f);
            gl.glVertex3f(mX2 - 0.04f, mY2 - 0.04f, mZ - 0.01f);
            gl.glVertex3f(mX1 + 0.04f, mY2 - 0.04f, mZ - 0.01f);
        gl.glEnd();

        // 3. Teclado (Posicionado na frente do monitor, do lado do professor)
        gl.glColor3f(0.22f, 0.22f, 0.25f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(-4.60f, -1.08f, -8.15f);
            gl.glVertex3f(-3.80f, -1.08f, -8.15f);
            gl.glVertex3f(-3.80f, -1.08f, -7.85f);
            gl.glVertex3f(-4.60f, -1.08f, -7.85f);
        gl.glEnd();

        // Linhas de teclas simuladas no teclado
        gl.glColor3f(0.45f, 0.45f, 0.50f);
        gl.glLineWidth(1.0f);
        gl.glBegin(GL2.GL_LINES);
            for (float z = -8.10f; z <= -7.90f; z += 0.08f) {
                gl.glVertex3f(-4.57f, -1.07f, z);
                gl.glVertex3f(-3.83f, -1.07f, z);
            }
        gl.glEnd();

        // 4. Mouse (Ao lado do teclado, na frente do professor)
        gl.glColor3f(0.20f, 0.20f, 0.23f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(-3.63f, -1.08f, -8.10f);
            gl.glVertex3f(-3.49f, -1.08f, -8.10f);
            gl.glVertex3f(-3.49f, -1.08f, -7.90f);
            gl.glVertex3f(-3.63f, -1.08f, -7.90f);

            // Elevação do corpo do mouse
            gl.glVertex3f(-3.61f, -1.05f, -8.06f);
            gl.glVertex3f(-3.51f, -1.05f, -8.06f);
            gl.glVertex3f(-3.51f, -1.05f, -7.94f);
            gl.glVertex3f(-3.61f, -1.05f, -7.94f);
        gl.glEnd();

        gl.glPopMatrix();
    }
}
