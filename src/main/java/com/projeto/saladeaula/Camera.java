package com.projeto.saladeaula;

import com.jogamp.opengl.GL2;
import com.jogamp.newt.event.KeyEvent;

/**
 * Gerencia a posição e a rotação da câmera/observador no espaço 3D,
 * aplicando limites físicos (trava de colisão) contra paredes, teto e chão.
 */
public class Camera {

    // Coordenadas da câmera no espaço 3D
    private float posX = 0.0f;
    private float posY = 0.0f;
    private float posZ = -5.0f;
    private float rotX = 0.0f;
    private float rotY = 0.0f;

    // Estados das teclas (pressionada/solta)
    private boolean keyW = false;
    private boolean keyS = false;
    private boolean keyA = false;
    private boolean keyD = false;
    private boolean keyQ = false;
    private boolean keyE = false;
    private boolean keyUp = false;
    private boolean keyDown = false;
    private boolean keyLeft = false;
    private boolean keyRight = false;

    // Velocidades de movimento e rotação
    private final float speed = 0.05f;
    private final float rotSpeed = 2.0f;

    /**
     * Atualiza a posição e rotação da câmera com base nas teclas pressionadas,
     * aplicando limites físicos para impedir travessia das paredes, teto e chão.
     */
    public void processarEntrada() {
        if (keyW) posZ += speed; // Avançar em direção ao quadro
        if (keyS) posZ -= speed; // Recuar em direção ao fundo
        if (keyA) posX -= speed; // Mover para esquerda
        if (keyD) posX += speed; // Mover para direita
        if (keyQ) posY += speed; // Baixar visão (aproximar do chão)
        if (keyE) posY -= speed; // Elevar visão (aproximar do teto)

        if (keyLeft)  rotY -= rotSpeed; // Girar visão para esquerda
        if (keyRight) rotY += rotSpeed; // Girar visão para direita
        if (keyUp)    rotX -= rotSpeed; // Olhar para cima
        if (keyDown)  rotX += rotSpeed; // Olhar para baixo

        // --- TRAVA DE FRONTEIRA / COLISÃO COM O CÔMODO (Sólidos) ---
        // Limita o movimento horizontal (Paredes Esquerda e Direita X = -6 a 6)
        posX = Math.max(-5.0f, Math.min(5.0f, posX));

        // Limita o movimento vertical (Chão Y = -2.0 e Teto Y = 3.0)
        posY = Math.max(-2.2f, Math.min(1.2f, posY));

        // Limita a profundidade (Parede Frontal Z = -10.0 e Parede Traseira Z = 2.0)
        posZ = Math.max(-1.2f, Math.min(9.0f, posZ));
    }

    /**
     * Aplica as transformações geométricas da câmera na matriz do OpenGL.
     */
    public void aplicarTransformacao(GL2 gl) {
        gl.glTranslatef(posX, posY, posZ);
        gl.glRotatef(rotX, 1.0f, 0.0f, 0.0f);
        gl.glRotatef(rotY, 0.0f, 1.0f, 0.0f);
    }

    /**
     * Atualiza o estado da tecla usando a sintaxe de rule switch.
     */
    public void atualizarTecla(int keyCode, boolean pressionada) {
        switch (keyCode) {
            case KeyEvent.VK_W     -> keyW = pressionada;
            case KeyEvent.VK_S     -> keyS = pressionada;
            case KeyEvent.VK_A     -> keyA = pressionada;
            case KeyEvent.VK_D     -> keyD = pressionada;
            case KeyEvent.VK_Q     -> keyQ = pressionada;
            case KeyEvent.VK_E     -> keyE = pressionada;
            case KeyEvent.VK_UP    -> keyUp = pressionada;
            case KeyEvent.VK_DOWN  -> keyDown = pressionada;
            case KeyEvent.VK_LEFT  -> keyLeft = pressionada;
            case KeyEvent.VK_RIGHT -> keyRight = pressionada;
            default -> {}
        }
    }

    // Getters para consulta de posição e orientação
    public float getPosX() { return posX; }
    public float getPosY() { return posY; }
    public float getPosZ() { return posZ; }
    public float getRotX() { return rotX; }
    public float getRotY() { return rotY; }
}
