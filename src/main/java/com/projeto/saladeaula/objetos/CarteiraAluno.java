package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class CarteiraAluno {

    /**
     * Desenha uma carteira universitária individual (Cadeira com prancheta acoplada
     * e porta-livros inferior, baseada na imagem de referência ref-carteira.jpg)
     * nas coordenadas (posX, posZ).
     */
    public void desenhar(GL2 gl, float posX, float posZ) {
        gl.glPushMatrix();
        gl.glTranslatef(posX, 0.0f, posZ);

        // --- 1. ESTRUTURA TUBULAR METÁLICA (Preto Fosco) ---
        gl.glColor3f(0.15f, 0.15f, 0.15f);
        gl.glLineWidth(2.5f);
        gl.glBegin(GL2.GL_LINES);
            // Pés dianteiro esquerdo e direito
            gl.glVertex3f(-0.28f, -2.0f, -0.22f);
            gl.glVertex3f(-0.28f, -1.45f, -0.22f);

            gl.glVertex3f( 0.28f, -2.0f, -0.22f);
            gl.glVertex3f( 0.28f, -1.45f, -0.22f);

            // Pés traseiro esquerdo e direito (continuam até o suporte do encosto)
            gl.glVertex3f(-0.28f, -2.0f, 0.22f);
            gl.glVertex3f(-0.28f, -0.70f, 0.22f);

            gl.glVertex3f( 0.28f, -2.0f, 0.22f);
            gl.glVertex3f( 0.28f, -0.70f, 0.22f);

            // Haste de suporte vertical da prancheta no lado direito
            gl.glVertex3f( 0.28f, -1.45f, -0.20f);
            gl.glVertex3f( 0.28f, -1.12f, -0.20f);

            gl.glVertex3f( 0.28f, -1.12f, -0.20f);
            gl.glVertex3f( 0.28f, -1.12f,  0.05f);
        gl.glEnd();

        // --- 2. GRADE PORTA-LIVROS (Sob o assento, estilo arame metálico) ---
        gl.glColor3f(0.20f, 0.20f, 0.22f);
        gl.glLineWidth(1.5f);
        gl.glBegin(GL2.GL_LINES);
            // Moldura externa da grade
            gl.glVertex3f(-0.25f, -1.75f, -0.20f); gl.glVertex3f( 0.25f, -1.75f, -0.20f);
            gl.glVertex3f(-0.25f, -1.75f,  0.20f); gl.glVertex3f( 0.25f, -1.75f,  0.20f);
            gl.glVertex3f(-0.25f, -1.75f, -0.20f); gl.glVertex3f(-0.25f, -1.75f,  0.20f);
            gl.glVertex3f( 0.25f, -1.75f, -0.20f); gl.glVertex3f( 0.25f, -1.75f,  0.20f);

            // Varetas transversais da grade
            for (float x = -0.18f; x <= 0.18f; x += 0.09f) {
                gl.glVertex3f(x, -1.75f, -0.20f);
                gl.glVertex3f(x, -1.75f,  0.20f);
            }
        gl.glEnd();

        // --- 3. ASSENTO ESTOFADO (Preto Arredondado) ---
        gl.glColor3f(0.18f, 0.18f, 0.20f);
        gl.glBegin(GL2.GL_QUADS);
            // Superfície superior do estofado
            gl.glVertex3f(-0.30f, -1.45f, -0.26f);
            gl.glVertex3f( 0.30f, -1.45f, -0.26f);
            gl.glVertex3f( 0.30f, -1.45f,  0.26f);
            gl.glVertex3f(-0.30f, -1.45f,  0.26f);

            // Borda inferior do estofado (espessura)
            gl.glVertex3f(-0.30f, -1.50f,  0.26f);
            gl.glVertex3f( 0.30f, -1.50f,  0.26f);
            gl.glVertex3f( 0.30f, -1.45f,  0.26f);
            gl.glVertex3f(-0.30f, -1.45f,  0.26f);
        gl.glEnd();

        // --- 4. ENCOSTO ESTOFADO (Preto Ovalado) ---
        gl.glColor3f(0.18f, 0.18f, 0.20f);
        gl.glBegin(GL2.GL_QUADS);
            // Face frontal do encosto
            gl.glVertex3f(-0.26f, -1.25f, 0.21f);
            gl.glVertex3f( 0.26f, -1.25f, 0.21f);
            gl.glVertex3f( 0.26f, -0.65f, 0.21f);
            gl.glVertex3f(-0.26f, -0.65f, 0.21f);

            // Face traseira
            gl.glVertex3f(-0.26f, -1.25f, 0.25f);
            gl.glVertex3f( 0.26f, -1.25f, 0.25f);
            gl.glVertex3f( 0.26f, -0.65f, 0.25f);
            gl.glVertex3f(-0.26f, -0.65f, 0.25f);
        gl.glEnd();

        // --- 5. PRANCHETA DE MADEIRA / MESA DA CARTEIRA (Acoplada à direita) ---
        // Altura alinhada com a mesa do professor (Y = -1.10f)
        float yPrancheta = -1.10f;
        gl.glColor3f(0.85f, 0.70f, 0.50f); // Madeira clara
        gl.glBegin(GL2.GL_QUADS);
            // Superfície de escrita principal (formato prancheta universitária)
            gl.glVertex3f(-0.05f, yPrancheta, -0.36f);
            gl.glVertex3f( 0.45f, yPrancheta, -0.36f);
            gl.glVertex3f( 0.45f, yPrancheta,  0.15f);
            gl.glVertex3f( 0.15f, yPrancheta,  0.15f);

            // Borda frontal exposta
            gl.glVertex3f(-0.05f, yPrancheta - 0.02f, -0.36f);
            gl.glVertex3f( 0.45f, yPrancheta - 0.02f, -0.36f);
            gl.glVertex3f( 0.45f, yPrancheta,        -0.36f);
            gl.glVertex3f(-0.05f, yPrancheta,        -0.36f);

            // Borda lateral direita
            gl.glVertex3f(0.45f, yPrancheta - 0.02f, -0.36f);
            gl.glVertex3f(0.45f, yPrancheta - 0.02f,  0.15f);
            gl.glVertex3f(0.45f, yPrancheta,         0.15f);
            gl.glVertex3f(0.45f, yPrancheta,        -0.36f);
        gl.glEnd();

        gl.glPopMatrix();
    }
}
