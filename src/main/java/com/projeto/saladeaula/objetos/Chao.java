package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class Chao {
    
    // Desenha o piso da sala de aula
    public void desenhar(GL2 gl) {
        gl.glPushMatrix();
        
        // Cor bege/creme clara para o piso (RGB)
        gl.glColor3f(0.85f, 0.82f, 0.75f);

        // Define as dimensões da sala: 
        // Largura (X): -6.0 até 6.0 (total 12.0)
        // Profundidade (Z): -10.0 até 2.0 (total 12.0)
        // Altura (Y): -2.0 (nível do chão)
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(0.0f, 1.0f, 0.0f); // Vetor normal apontando para cima
            gl.glVertex3f(-6.0f, -2.0f, -10.0f);
            gl.glVertex3f( 6.0f, -2.0f, -10.0f);
            gl.glVertex3f( 6.0f, -2.0f,   2.0f);
            gl.glVertex3f(-6.0f, -2.0f,   2.0f);
        gl.glEnd();

        // Linhas de piso/grelha para dar noção de textura e profundidade
        gl.glColor3f(0.70f, 0.67f, 0.60f);
        gl.glLineWidth(1.5f);
        gl.glBegin(GL2.GL_LINES);
            for (float x = -6.0f; x <= 6.0f; x += 2.0f) {
                gl.glVertex3f(x, -1.99f, -10.0f);
                gl.glVertex3f(x, -1.99f,   2.0f);
            }
            for (float z = -10.0f; z <= 2.0f; z += 2.0f) {
                gl.glVertex3f(-6.0f, -1.99f, z);
                gl.glVertex3f( 6.0f, -1.99f, z);
            }
        gl.glEnd();

        gl.glPopMatrix();
    }
}
