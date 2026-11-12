package com.projeto.saladeaula.objetos;

import com.jogamp.opengl.GL2;

public class Paredes {

    public void desenhar(GL2 gl) {
        gl.glPushMatrix();

        // --- PAREDE FRONTAL (Fundo da sala onde fica a lousa) ---
        // Parte superior: Tom azul claro / acinzentado
        gl.glColor3f(0.90f, 0.92f, 0.94f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(0.0f, 0.0f, 1.0f);
            gl.glVertex3f(-6.0f, -2.0f, -10.0f);
            gl.glVertex3f( 6.0f, -2.0f, -10.0f);
            gl.glVertex3f( 6.0f,  3.0f, -10.0f);
            gl.glVertex3f(-6.0f,  3.0f, -10.0f);
        gl.glEnd();

        // Rodapé / Pintura inferior
        gl.glColor3f(0.75f, 0.82f, 0.88f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(0.0f, 0.0f, 1.0f);
            gl.glVertex3f(-6.0f, -2.0f, -9.99f);
            gl.glVertex3f( 6.0f, -2.0f, -9.99f);
            gl.glVertex3f( 6.0f, -0.5f, -9.99f);
            gl.glVertex3f(-6.0f, -0.5f, -9.99f);
        gl.glEnd();

        // --- PAREDE TRASEIRA (Quarta parede - Fecha a sala no fundo) ---
        gl.glColor3f(0.90f, 0.92f, 0.94f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(0.0f, 0.0f, -1.0f);
            gl.glVertex3f( 6.0f, -2.0f, 2.0f);
            gl.glVertex3f(-6.0f, -2.0f, 2.0f);
            gl.glVertex3f(-6.0f,  3.0f, 2.0f);
            gl.glVertex3f( 6.0f,  3.0f, 2.0f);
        gl.glEnd();

        // Rodapé / Pintura inferior traseira
        gl.glColor3f(0.75f, 0.82f, 0.88f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(0.0f, 0.0f, -1.0f);
            gl.glVertex3f( 6.0f, -2.0f, 1.99f);
            gl.glVertex3f(-6.0f, -2.0f, 1.99f);
            gl.glVertex3f(-6.0f, -0.5f, 1.99f);
            gl.glVertex3f( 6.0f, -0.5f, 1.99f);
        gl.glEnd();

        // --- PAREDE ESQUERDA ---
        gl.glColor3f(0.88f, 0.90f, 0.92f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(1.0f, 0.0f, 0.0f);
            gl.glVertex3f(-6.0f, -2.0f,   2.0f);
            gl.glVertex3f(-6.0f, -2.0f, -10.0f);
            gl.glVertex3f(-6.0f,  3.0f, -10.0f);
            gl.glVertex3f(-6.0f,  3.0f,   2.0f);
        gl.glEnd();

        // Faixa inferior esquerda
        gl.glColor3f(0.75f, 0.82f, 0.88f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(1.0f, 0.0f, 0.0f);
            gl.glVertex3f(-5.99f, -2.0f,   2.0f);
            gl.glVertex3f(-5.99f, -2.0f, -10.0f);
            gl.glVertex3f(-5.99f, -0.5f, -10.0f);
            gl.glVertex3f(-5.99f, -0.5f,   2.0f);
        gl.glEnd();

        // --- PAREDE DIREITA ---
        gl.glColor3f(0.88f, 0.90f, 0.92f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(-1.0f, 0.0f, 0.0f);
            gl.glVertex3f(6.0f, -2.0f, -10.0f);
            gl.glVertex3f(6.0f, -2.0f,   2.0f);
            gl.glVertex3f(6.0f,  3.0f,   2.0f);
            gl.glVertex3f(6.0f,  3.0f, -10.0f);
        gl.glEnd();

        // Faixa inferior direita
        gl.glColor3f(0.75f, 0.82f, 0.88f);
        gl.glBegin(GL2.GL_QUADS);
            gl.glNormal3f(-1.0f, 0.0f, 0.0f);
            gl.glVertex3f(5.99f, -2.0f, -10.0f);
            gl.glVertex3f(5.99f, -2.0f,   2.0f);
            gl.glVertex3f(5.99f, -0.5f,   2.0f);
            gl.glVertex3f(5.99f, -0.5f, -10.0f);
        gl.glEnd();

        gl.glPopMatrix();
    }
}
