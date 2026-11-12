package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class Projetor {

    public void desenhar(GL2 gl) {
        gl.glPushMatrix();

        // 1. Haste de Suporte ao teto (Tubo metálico cinza)
        gl.glColor3f(0.30f, 0.32f, 0.35f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(-0.06f, 2.4f, -4.06f);
            gl.glVertex3f( 0.06f, 2.4f, -4.06f);
            gl.glVertex3f( 0.06f, 3.0f, -4.06f);
            gl.glVertex3f(-0.06f, 3.0f, -4.06f);

            gl.glVertex3f(-0.06f, 2.4f, -3.94f);
            gl.glVertex3f( 0.06f, 2.4f, -3.94f);
            gl.glVertex3f( 0.06f, 3.0f, -3.94f);
            gl.glVertex3f(-0.06f, 3.0f, -3.94f);
        gl.glEnd();

        // 2. Corpo do Projetor (Aumentado para maior visibilidade)
        float x1 = -0.55f, x2 = 0.55f;
        float y1 = 2.00f, y2 = 2.40f;
        float z1 = -4.50f, z2 = -3.50f;

        gl.glColor3f(0.92f, 0.93f, 0.95f);
        gl.glBegin(GL2.GL_QUADS);
            // Face inferior
            gl.glVertex3f(x1, y1, z1);
            gl.glVertex3f(x2, y1, z1);
            gl.glVertex3f(x2, y1, z2);
            gl.glVertex3f(x1, y1, z2);

            // Face superior
            gl.glVertex3f(x1, y2, z1);
            gl.glVertex3f(x2, y2, z1);
            gl.glVertex3f(x2, y2, z2);
            gl.glVertex3f(x1, y2, z2);

            // Face frontal (apontando para a lousa Z = -10)
            gl.glVertex3f(x1, y1, z1);
            gl.glVertex3f(x2, y1, z1);
            gl.glVertex3f(x2, y2, z1);
            gl.glVertex3f(x1, y2, z1);

            // Traseira
            gl.glVertex3f(x1, y1, z2);
            gl.glVertex3f(x2, y1, z2);
            gl.glVertex3f(x2, y2, z2);
            gl.glVertex3f(x1, y2, z2);

            // Lado Esquerdo
            gl.glVertex3f(x1, y1, z1);
            gl.glVertex3f(x1, y1, z2);
            gl.glVertex3f(x1, y2, z2);
            gl.glVertex3f(x1, y2, z1);

            // Lado Direito
            gl.glVertex3f(x2, y1, z1);
            gl.glVertex3f(x2, y1, z2);
            gl.glVertex3f(x2, y2, z2);
            gl.glVertex3f(x2, y2, z1);
        gl.glEnd();

        // 3. Lente do Projetor
        gl.glColor3f(0.10f, 0.15f, 0.25f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(0.15f, 2.08f, z1 - 0.01f);
            gl.glVertex3f(0.40f, 2.08f, z1 - 0.01f);
            gl.glVertex3f(0.40f, 2.32f, z1 - 0.01f);
            gl.glVertex3f(0.15f, 2.32f, z1 - 0.01f);
        gl.glEnd();

        // 4. Grade / Gaiola de Proteção Metálica ao redor do Projetor
        float gx1 = -0.68f, gx2 = 0.68f;
        float gy1 = 1.88f, gy2 = 2.52f;
        float gz1 = -4.65f, gz2 = -3.35f;

        gl.glColor3f(0.25f, 0.25f, 0.28f); // Metal escuro
        gl.glLineWidth(2.5f);
        gl.glBegin(GL2.GL_LINES);
            // 12 Arestas principais da caixa da grade
            // Base inferior
            gl.glVertex3f(gx1, gy1, gz1); gl.glVertex3f(gx2, gy1, gz1);
            gl.glVertex3f(gx2, gy1, gz1); gl.glVertex3f(gx2, gy1, gz2);
            gl.glVertex3f(gx2, gy1, gz2); gl.glVertex3f(gx1, gy1, gz2);
            gl.glVertex3f(gx1, gy1, gz2); gl.glVertex3f(gx1, gy1, gz1);

            // Topo superior
            gl.glVertex3f(gx1, gy2, gz1); gl.glVertex3f(gx2, gy2, gz1);
            gl.glVertex3f(gx2, gy2, gz1); gl.glVertex3f(gx2, gy2, gz2);
            gl.glVertex3f(gx2, gy2, gz2); gl.glVertex3f(gx1, gy2, gz2);
            gl.glVertex3f(gx1, gy2, gz2); gl.glVertex3f(gx1, gy2, gz1);

            // Hastes verticais nos 4 cantos
            gl.glVertex3f(gx1, gy1, gz1); gl.glVertex3f(gx1, gy2, gz1);
            gl.glVertex3f(gx2, gy1, gz1); gl.glVertex3f(gx2, gy2, gz1);
            gl.glVertex3f(gx2, gy1, gz2); gl.glVertex3f(gx2, gy2, gz2);
            gl.glVertex3f(gx1, gy1, gz2); gl.glVertex3f(gx1, gy2, gz2);

            // Barras intermediárias da grade (gaiola de proteção)
            for (float x = gx1 + 0.34f; x < gx2; x += 0.34f) {
                // Barras no fundo e na frente
                gl.glVertex3f(x, gy1, gz1); gl.glVertex3f(x, gy2, gz1);
                gl.glVertex3f(x, gy1, gz2); gl.glVertex3f(x, gy2, gz2);
                // Barras na base
                gl.glVertex3f(x, gy1, gz1); gl.glVertex3f(x, gy1, gz2);
            }
            for (float z = gz1 + 0.43f; z < gz2; z += 0.43f) {
                // Barras nas laterais esquerda e direita
                gl.glVertex3f(gx1, gy1, z); gl.glVertex3f(gx1, gy2, z);
                gl.glVertex3f(gx2, gy1, z); gl.glVertex3f(gx2, gy2, z);
            }
        gl.glEnd();

        gl.glPopMatrix();
    }
}
