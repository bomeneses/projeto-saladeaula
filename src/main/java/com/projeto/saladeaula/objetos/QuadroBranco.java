package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class QuadroBranco {

    public void desenhar(GL2 gl) {
        gl.glPushMatrix();

        // 1. Moldura de Alumínio (Cinza metálico)
        gl.glColor3f(0.55f, 0.58f, 0.62f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(0.0f, 0.0f, 1.0f);
            gl.glVertex3f(-4.1f, -0.4f, -9.98f);
            gl.glVertex3f( 4.1f, -0.4f, -9.98f);
            gl.glVertex3f( 4.1f,  1.9f, -9.98f);
            gl.glVertex3f(-4.1f,  1.9f, -9.98f);
        gl.glEnd();

        // 2. Painel do Quadro Branco
        gl.glColor3f(0.96f, 0.97f, 0.98f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(0.0f, 0.0f, 1.0f);
            gl.glVertex3f(-4.0f, -0.3f, -9.97f);
            gl.glVertex3f( 4.0f, -0.3f, -9.97f);
            gl.glVertex3f( 4.0f,  1.8f, -9.97f);
            gl.glVertex3f(-4.0f,  1.8f, -9.97f);
        gl.glEnd();

        // 3. Calha / Suporte para Marcadores (na base do quadro)
        gl.glColor3f(0.40f, 0.42f, 0.45f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(0.0f, 1.0f, 0.0f);
            gl.glVertex3f(-4.0f, -0.3f, -9.97f);
            gl.glVertex3f( 4.0f, -0.3f, -9.97f);
            gl.glVertex3f( 4.0f, -0.3f, -9.85f);
            gl.glVertex3f(-4.0f, -0.3f, -9.85f);
        gl.glEnd();

        // 4. Apagador (pequeno paralelepípedo na calha)
        gl.glColor3f(0.15f, 0.15f, 0.20f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(1.0f, -0.28f, -9.94f);
            gl.glVertex3f(1.4f, -0.28f, -9.94f);
            gl.glVertex3f(1.4f, -0.22f, -9.94f);
            gl.glVertex3f(1.0f, -0.22f, -9.94f);
        gl.glEnd();

        gl.glPopMatrix();
    }
}
